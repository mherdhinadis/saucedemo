package utils;

import org.testng.ITestResult;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BugReportWriter {
    private static final String REPORT_DIR = "reports";
    private static final String FILE_PATH = REPORT_DIR + "/bug-report.md";
    private static boolean initialized = false;

    public static synchronized void init() {
        if (initialized) return;
        try {
            new File(REPORT_DIR).mkdirs();
            File f = new File(FILE_PATH);
            if (!f.exists()) {
                try (FileWriter fw = new FileWriter(f, false)) {
                    fw.write("# Bug Report (Auto-generated)\n\n");
                    fw.write("This file is appended automatically when a test fails.\n\n");
                }
            }
            initialized = true;
        } catch (IOException ignored) {
            // If report cannot be created, tests still run; only reporting fails.
        }
    }

    public static synchronized void appendFailure(ITestResult r, String screenshotPath) {
        init();
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        StringBuilder sb = new StringBuilder();
        sb.append("\n---\n");
        sb.append("## FAIL: ").append(r.getName()).append("\n");
        sb.append("- Time: ").append(time).append("\n");
        sb.append("- Test Class: ").append(r.getTestClass().getName()).append("\n");
        sb.append("- Error: ").append(r.getThrowable()).append("\n");
        sb.append("- Screenshot: ").append(screenshotPath).append("\n");

        try (FileWriter fw = new FileWriter(FILE_PATH, true)) {
            fw.write(sb.toString());
        } catch (IOException ignored) {
        }
    }
}
