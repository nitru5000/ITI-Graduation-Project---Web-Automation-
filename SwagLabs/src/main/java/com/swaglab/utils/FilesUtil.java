package com.swaglab.utils;

import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/**
 * Utility class for common file operations such as:
 * - Getting the latest file in a directory
 * - Deleting files or directories
 * - Cleaning a directory
 * - Renaming files
 * - Creating directories
 *
 * This class is designed with static methods only and a private constructor
 * to prevent instantiation.
 */
public class FilesUtil {

    /**
     * Private constructor to prevent instantiation of utility class.
     */
    private FilesUtil() {
        super();
    }

    /**
     * Get the most recently modified file from a folder.
     *
     * @param folderPath The absolute path of the folder to search in.
     * @return The latest File object based on lastModified timestamp, or null if folder is empty or invalid.
     */
    public static File getLatestFile(String folderPath) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles();

        // Check if folder is empty or invalid
        if (files == null || files.length == 0) {
            LogsUtil.warn("No files found in directory: " + folderPath);
            return null;
        }

        // Assume the first file is the latest, then iterate to find the newest
        File latestFile = files[0];
        for (File file : files) {
            if (file.lastModified() > latestFile.lastModified()) {
                latestFile = file;
            }
        }

        return latestFile;
    }

    /**
     * Recursively delete all files in a directory.
     *
     * @param dirPath The directory whose contents should be deleted.
     *                Subdirectories will also be deleted recursively.
     */
    public static void deleteFiles(File dirPath) {
        if (dirPath == null || !dirPath.exists()) {
            LogsUtil.warn("Directory does not exist: " + dirPath);
            return;
        }

        File[] filesList = dirPath.listFiles();
        if (filesList == null) {
            LogsUtil.warn("Failed to list files in: " + dirPath);
            return;
        }

        for (File file : filesList) {
            if (file.isDirectory()) {
                // Recursive call for subdirectory
                deleteFiles(file);
            } else {
                try {
                    Files.delete(file.toPath());
                } catch (IOException e) {
                    LogsUtil.error("Failed to delete file: " + file);
                }
            }
        }
    }

    /**
     * Clean a directory quietly.
     *
     * This method uses Apache Commons IO's deleteQuietly to delete a file/directory.
     * It will not throw exceptions if deletion fails.
     *
     * @param file The file or directory to delete.
     */
    public static void cleanDirectory(File file) {
        try {
            FileUtils.deleteQuietly(file);
        } catch (Exception exception) {
            LogsUtil.error(exception.getMessage());
        }
    }

    /**
     * Rename a file by copying it to a new name and deleting the old file.
     *
     * @param oldName The original file to rename.
     * @param newName The new file name (as a File object). The parent directory is retained.
     */
    public static void renameFile(File oldName, File newName) {
        try {
            // Get parent directory path
            File targetDir = oldName.getParentFile().getAbsoluteFile();
            String targetPath = targetDir + File.separator + newName;

            // Copy the file to new name
            FileUtils.copyFile(oldName, new File(targetPath));

            // Delete original file
            FileUtils.deleteQuietly(oldName);

            LogsUtil.info("Target File Path: \"" + oldName.getPath() + "\", file was renamed to \"" + newName.getName() + "\".");
        } catch (Exception e) {
            LogsUtil.error("Failed to rename file: " + e.getMessage());
        }
    }

    /**
     * Create a directory if it does not already exist.
     *
     * @param path File object representing the directory to create.
     *             If parent directories are missing, they will also be created.
     */
    public static void createDirectory(File path) {
        if (!path.exists()) {
            try {
                Files.createDirectories(path.toPath());
                LogsUtil.info("Directory created: " + path);
            } catch (IOException e) {
                LogsUtil.error("Failed to create directory: " + e.getMessage());
            }
        } else {
            LogsUtil.info("Directory already exists: " + path);
        }
    }
}
