package com.jeevlife.MultithreadingFileProcessor.service;

import java.io.File;

import com.jeevlife.MultithreadingFileProcessor.model.FileStatistics;
import com.jeevlife.MultithreadingFileProcessor.util.FileUtil;
import com.jeevlife.MultithreadingFileProcessor.util.LoggerUtil;

public class FileProcessingService {

	public FileStatistics processFile(File file) {

		try {

			LoggerUtil.logInfo(Thread.currentThread().getName() + " started processing " + file.getName());

			String content = FileUtil.readFile(file);

			if (content.isBlank()) {

				LoggerUtil.logInfo(file.getName() + " is empty.");

				return new FileStatistics(file.getName(), 0, 0, 0);
			}

			int lines = FileUtil.countLines(content);

			int words = FileUtil.countWords(content);

			int characters = FileUtil.countCharacters(content);

			String cleanedContent = FileUtil.cleanContent(content);

			String outputFile = "output/processed_" + file.getName();

			FileUtil.writeFile(outputFile, cleanedContent);

			LoggerUtil.logInfo("Output written successfully for " + file.getName());

			FileStatistics statistics = new FileStatistics(file.getName(), lines, words, characters);

			LoggerUtil.logInfo(file.getName() + " processed successfully");

			return statistics;

		} catch (Exception e) {

			LoggerUtil.logError("Error processing " + file.getName() + " : " + e.getMessage());

			return null;
		}
	}
}