package com.jeevlife.MultithreadingFileProcessor;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.jeevlife.MultithreadingFileProcessor.task.FileProcessorTask;
import com.jeevlife.MultithreadingFileProcessor.util.LoggerUtil;

public class Main {

	private static final String INPUT_DIR = "input";

	public static void main(String[] args) {

		System.out.println("===== Multithreading File Processing System =====");

		File inputDirectory = new File(INPUT_DIR);

		if (!inputDirectory.exists()) {

			System.out.println("Input directory not found.");

			return;
		}

		File[] files = inputDirectory.listFiles(file -> file.isFile() && file.getName().endsWith(".txt"));

		if (files == null || files.length == 0) {

			System.out.println("No text files found.");

			return;
		}

		ExecutorService executor = Executors.newFixedThreadPool(5);

		try {

			for (File file : files) {

				executor.submit(new FileProcessorTask(file));
			}

		} finally {

			executor.shutdown();

			try {

				if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {

					executor.shutdownNow();
				}

			} catch (InterruptedException e) {

				executor.shutdownNow();

				LoggerUtil.logError(e.getMessage());

				Thread.currentThread().interrupt();
			}
		}

		System.out.println("All files processed successfully.");
	}

	
}