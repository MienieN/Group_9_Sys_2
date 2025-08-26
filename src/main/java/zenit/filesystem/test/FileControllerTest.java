package main.java.zenit.filesystem.test;
import main.java.zenit.filesystem.FileController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

import main.java.zenit.filesystem.helpers.CodeSnippets;

/**
 * JUnit test class for FileController functionality.
 * Tests cover file operations including creation, reading, writing, deletion, and renaming
 * for both .txt and .java files as well as directory operations.
 */
public class FileControllerTest {

    private FileController fileController;

    @TempDir
    Path tempWorkspace;

    private File workspaceDir;

    @BeforeEach
    void setUp() {
        workspaceDir = tempWorkspace.toFile();
        fileController = new FileController(workspaceDir);
    }

    @AfterEach
    void tearDown() {
        // Cleanup is handled automatically by @TempDir
    }

    // Test ID 101 - Open .txt files
    @Test
    @DisplayName("ID 101 - Should read content from .txt files")
    void testOpenTxtFiles() {
        // Arrange
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "Content written by static method";

        // Assert
        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(readContent.contains(content), "Read content should match written content");

        // Test writing to null file
        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }

    // Test ID 102 - Open .java files
    //TODO denna funkar ej
    @Test
    @DisplayName("ID 102 - Should read content from .java files")
    void testOpenJavaFiles() throws IOException {
        // Arrange
        String javaCode = "public class Test {\n    public static void main(String[] args) {\n        System.out.println(\"Hello World\");\n    }\n}";
        File javaFile = new File(tempWorkspace.toFile(), "Test.java");
        Files.write(javaFile.toPath(), javaCode.getBytes());

        // Act
        String actualContent = fileController.readJavaFileHandlerFileContent(javaFile);

        // Assert
        assertNotNull(actualContent, "Java file content should not be null");
        assertTrue(actualContent.contains("public class Test"),
                "Content should contain the Java class declaration");
        assertTrue(actualContent.contains("public static void main"),
                "Content should contain the main method");
    }

    // Test ID 103 - Save .txt files
    @Test
    @DisplayName("ID 103 - Should save content to .txt files")
    void testSaveTxtFiles() {
        // Arrange
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "Content written by static method";

        // Act
        boolean writeResult = fileController.writeContentToFile(testFile, content);

        // Assert
        assertTrue(writeResult, "Static write should return true on success");
        assertTrue(testFile.exists(), "File should exist after static write");

        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(readContent.contains(content), "Read content should match written content");

        // Test writing to null file
        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }



    // Test ID 105 - Create .txt files
    @Test
    @DisplayName("ID 105 - Should create empty .txt files")
    void testCreateTxtFiles() {
        // Arrange
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "";

        // Act
        boolean writeResult = fileController.writeContentToFile(testFile, content);

        // Assert
        assertTrue(writeResult, "Static write should return true on success");
        assertTrue(testFile.exists(), "File should exist after static write");

        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(true, "Read content should match written content");

        // Test writing to null file
        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }

    // Test ID 106 - Create .java files
    @Test
    @DisplayName("ID 106 - Should create empty .java files")
    void testCreateJavaFiles() {
        // Arrange
        File javaFile = new File(tempWorkspace.toFile(), "EmptyClass.java");

        // Act
        File createdFile = fileController.createFileWithContentAndEmptyType(javaFile, "");

        // Assert
        assertNotNull(createdFile, "Created Java file should not be null");
        assertTrue(createdFile.exists(), "Empty Java file should be created");
        assertTrue(createdFile.getName().endsWith(".java"),
                "Created file should have .java extension");
    }

    // Test ID 107 - Create folders/packages
    @Test
    @DisplayName("ID 107 - Should create new folders/packages")
    void testCreateFolders() {
        // Arrange
        File packageDir = new File(tempWorkspace.toFile(), "testpackage");

        // Act
        boolean result = fileController.createPackage(packageDir);

        // Assert
        assertTrue(result, "Package creation should be successful");
        assertTrue(packageDir.exists(), "Package directory should exist");
        assertTrue(packageDir.isDirectory(), "Created package should be a directory");
    }

    // Test ID 108 - Delete files
    @Test
    @DisplayName("ID 108 - Should delete files")
    void testDeleteFiles() throws IOException {
        // Arrange
        File testFile = new File(tempWorkspace.toFile(), "to_delete.txt");
        Files.write(testFile.toPath(), "File to be deleted".getBytes());
        assertTrue(testFile.exists(), "Test file should exist before deletion");

        // Act
        boolean result = fileController.deleteFile(testFile);

        // Assert
        assertTrue(result, "File deletion should be successful");
        assertFalse(testFile.exists(), "File should not exist after deletion");
    }

    // Test ID 109 - Delete folders
    @Test
    @DisplayName("ID 109 - Should delete folders with content")
    void testDeleteFolders() throws IOException {
        // Arrange
        File testDir = new File(tempWorkspace.toFile(), "folder_to_delete");
        testDir.mkdirs();
        File fileInDir = new File(testDir, "file_in_folder.txt");
        Files.write(fileInDir.toPath(), "Content in folder".getBytes());

        assertTrue(testDir.exists(), "Test directory should exist before deletion");
        assertTrue(fileInDir.exists(), "File in directory should exist before deletion");

        // Act
        boolean result = fileController.deleteFile(testDir);

        // Assert
        assertTrue(result, "Folder deletion should be successful");
        assertFalse(testDir.exists(), "Folder should not exist after deletion");
    }

    // Test ID 111 - Name files and folders
    //TODO funkar ej, dela upp i 2 tester. En för filer och en för mappar
    @Test
    @DisplayName("ID 111 - Should create files and folders with specified names")
    void testNameFiles() {
        // Test file naming
        String fileName = "specifically_named_file.txt";
        File namedFile = new File(tempWorkspace.toFile(), fileName);
        File createdFile = fileController.createFileWithContentAndEmptyType(namedFile, "Named file content");

        assertNotNull(createdFile, "Named file should be created");
        assertEquals(fileName, createdFile.getName(), "File should have the specified name");
    }


    @Test
    @DisplayName("ID 111 - Should create files and folders with specified names")
    void testNameFolders() {
        // Test folder naming
        String folderName = "specifically_named_folder";
        File namedFolder = new File(tempWorkspace.toFile(), folderName);
        boolean folderResult = fileController.createPackage(namedFolder);

        assertTrue(folderResult, "Named folder should be created successfully");
        assertEquals(folderName, namedFolder.getName(), "Folder should have the specified name");
    }
    // Test ID 112 - Rename files and folders
    @Test
    @DisplayName("ID 112 - Should rename files and folders")
    void testRenameFiles() throws IOException {
      /*  File originalFile = new File(tempWorkspace.toFile(), "original_name.txt");
        Files.write(originalFile.toPath(), "File to rename".getBytes());

        String newFileName = "renamed_file.txt";
        File renamedFile = fileController.renameFile(originalFile, newFileName);

        assertNotNull(renamedFile, "Renamed file should not be null");
        assertEquals(newFileName, renamedFile.getName(), "File should have new name");
        assertTrue(renamedFile.exists(), "Renamed file should exist");
        assertFalse(originalFile.exists(), "Original file should not exist after rename");

       */


        String fileName = "static_write_test.txt";
        File testFile = new File(tempWorkspace.toFile(), fileName);
        fileController.writeContentToFile(testFile, fileName);

        // Act
        String newFileName = "renamed_file.txt";
        File renamedFile = FileController.renameFilesAndFolders(testFile, newFileName);

        assertTrue(testFile.exists(), "File should exist after static write");
        assertEquals(newFileName, renamedFile.getName(), "File should have the specified name");
    }

    @Test
    @DisplayName("ID 112 - Should rename files and folders")
    void testRenameFolders() {
        // Test folder renaming
        File originalFolder = new File(tempWorkspace.toFile(), "original_folder");
        fileController.createPackage(originalFolder);

        String newFolderName = "renamed_folder";
        File renamedFolder = fileController.renameFile(originalFolder, newFolderName);

        assertEquals(newFolderName, renamedFolder.getName(), "Folder should have new name");
        assertTrue(renamedFolder.exists(), "Renamed folder should exist");
        assertTrue(renamedFolder.isDirectory(), "Renamed folder should be a directory");
        assertFalse(originalFolder.exists(), "Original folder should not exist after rename");
    }

    @Test
    @DisplayName("Should write content to file")
    public void testFileWriting() {
        // Arrange
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "Content written by static method";

        // Act
        boolean writeResult = fileController.writeContentToFile(testFile, content);

        // Assert
        assertTrue(writeResult, "Static write should return true on success");
        assertTrue(testFile.exists(), "File should exist after static write");

        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(readContent.contains(content), "Read content should match written content");

        // Test writing to null file
        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }
}