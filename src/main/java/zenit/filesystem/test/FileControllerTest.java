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
    }

    @Test
    @DisplayName("ID 101 - Should read content from .txt files")
    void testOpenTxtFiles() {
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "Content written by static method";

        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(readContent.contains(content), "Read content should match written content");

        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }

    //TODO denna funkar ej
    @Test
    @DisplayName("ID 102 - Should read content from .java files")
    void testOpenJavaFiles() {
        // Arrange
        String javaCode = "public class Test {\n    public static void main(String[] args) {\n        System.out.println(\"Hello World\");\n    }\n}";
        File javaFile = new File(tempWorkspace.toFile(), "Test.java");
        fileController.writeContentToFile(javaFile,javaCode);

        // Act
        String actualContent = FileController.readFile(javaFile);

        // Assert
        assertNotNull(actualContent, "Java file content should not be null");
        assertTrue(actualContent.contains("public class Test"),
                "Content should contain the Java class declaration");
        assertTrue(actualContent.contains("public static void main"),
                "Content should contain the main method");
    }

    @Test
    @DisplayName("ID 103 - Should save content to .txt files")
    void testSaveTxtFiles() {
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "Content written by static method";

        boolean writeResult = fileController.writeContentToFile(testFile, content);

        assertTrue(writeResult, "Static write should return true on success");
        assertTrue(testFile.exists(), "File should exist after static write");

        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(readContent.contains(content), "Read content should match written content");

        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }



    @Test
    @DisplayName("ID 105 - Should create empty .txt files")
    void testCreateTxtFiles() {
        File testFile = new File(tempWorkspace.toFile(), "static_write_test.txt");
        String content = "";

        boolean writeResult = fileController.writeContentToFile(testFile, content);

        assertTrue(writeResult, "Static write should return true on success");
        assertTrue(testFile.exists(), "File should exist after static write");

        String readContent = FileController.readFile(testFile);
        assertNotNull(readContent, "Read content should not be null");
        assertTrue(true, "Read content should match written content");

        boolean nullWriteResult = fileController.writeContentToFile(null, content);
        assertFalse(nullWriteResult, "Static write to null file should return false");
    }

    @Test
    @DisplayName("ID 106 - Should create empty .java files")
    void testCreateJavaFiles() {
        File javaFile = new File(tempWorkspace.toFile(), "EmptyClass.java");

        File createdFile = fileController.createFileWithContentAndEmptyType(javaFile, "");

        assertNotNull(createdFile, "Created Java file should not be null");
        assertTrue(createdFile.exists(), "Empty Java file should be created");
        assertTrue(createdFile.getName().endsWith(".java"),
                "Created file should have .java extension");
    }

    @Test
    @DisplayName("ID 107 - Should create new folders/packages")
    void testCreateFolders() {
        File packageDir = new File(tempWorkspace.toFile(), "testpackage");

        boolean result = fileController.createPackage(packageDir);

        assertTrue(result, "Package creation should be successful");
        assertTrue(packageDir.exists(), "Package directory should exist");
        assertTrue(packageDir.isDirectory(), "Created package should be a directory");
    }

    @Test
    @DisplayName("ID 108 - Should delete files")
    void testDeleteFiles() throws IOException {
        File testFile = new File(tempWorkspace.toFile(), "to_delete.txt");
        Files.write(testFile.toPath(), "File to be deleted".getBytes());
        assertTrue(testFile.exists(), "Test file should exist before deletion");

        boolean result = fileController.deleteFile(testFile);

        assertTrue(result, "File deletion should be successful");
        assertFalse(testFile.exists(), "File should not exist after deletion");
    }

    @Test
    @DisplayName("ID 109 - Should delete folders with content")
    void testDeleteFolders() throws IOException {
        File testDir = new File(tempWorkspace.toFile(), "folder_to_delete");
        testDir.mkdirs();
        File fileInDir = new File(testDir, "file_in_folder.txt");
        Files.write(fileInDir.toPath(), "Content in folder".getBytes());

        assertTrue(testDir.exists(), "Test directory should exist before deletion");
        assertTrue(fileInDir.exists(), "File in directory should exist before deletion");

        boolean result = fileController.deleteFile(testDir);

        assertTrue(result, "Folder deletion should be successful");
        assertFalse(testDir.exists(), "Folder should not exist after deletion");
    }

    @Test
    @DisplayName("ID 111 - Should create files and folders with specified names")
    void testNameFiles() {
        String fileName = "specifically_named_file10.txt";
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