package com.jeevlife.MultithreadingFileProcessor.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.locks.ReentrantLock;

public class LoggerUtil {

	private static final String LOG_FILE = "logs/application.log";

	private static final ReentrantLock lock = new ReentrantLock();

	private LoggerUtil() {
	}

	public static void logInfo(String message) {

		writeLog("INFO", message);
	}

	public static void logError(String message) {

		writeLog("ERROR", message);
	}

	private static void writeLog(String level, String message) {

		lock.lock();

		try {

			File logDir = new File("logs");

			if (!logDir.exists()) {
				logDir.mkdirs();
			}

			try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {

				String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

				writer.write("[" + timestamp + "] " + level + " : " + message);

				writer.newLine();
			}

		} catch (IOException e) {

			System.err.println("Logging Error : " + e.getMessage());

		} finally {

			lock.unlock();
		}
	}
}