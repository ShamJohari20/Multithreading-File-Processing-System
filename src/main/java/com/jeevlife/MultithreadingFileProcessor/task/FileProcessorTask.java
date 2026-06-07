package com.jeevlife.MultithreadingFileProcessor.task;

import java.io.File;

import com.jeevlife.MultithreadingFileProcessor.model.FileStatistics;
import com.jeevlife.MultithreadingFileProcessor.service.FileProcessingService;

public class FileProcessorTask implements Runnable {

	private final File file;
	private final FileProcessingService service;

	public FileProcessorTask(File file) {

		this.file = file;
		this.service = new FileProcessingService();
	}

	@Override
	public void run() {

		FileStatistics statistics = service.processFile(file);

		if (statistics != null) {

			System.out.println(statistics);

			System.out.println("--------------------------------");
		}
	}
}