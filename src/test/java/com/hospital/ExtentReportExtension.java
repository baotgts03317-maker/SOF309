package com.hospital;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ExtentReportExtension implements BeforeAllCallback, AfterAllCallback, TestWatcher {
    private static final Path REPORT = Path.of("target", "extent-report", "index.html");
    private static final Map<String, ExtentTest> TESTS = new ConcurrentHashMap<>();
    private static ExtentReports extent;

    @Override
    public synchronized void beforeAll(ExtensionContext context) throws Exception {
        if (extent == null) {
            Files.createDirectories(REPORT.getParent());
            extent = new ExtentReports();
            extent.attachReporter(new ExtentSparkReporter(REPORT.toString()));
            extent.setSystemInfo("Dự án", "Quản lý bệnh viện");
            extent.setSystemInfo("Bộ kiểm thử", "JUnit 5 / Selenium");
        }
    }

    @Override
    public synchronized void testSuccessful(ExtensionContext context) {
        test(context).pass("Thành công");
    }

    @Override
    public synchronized void testFailed(ExtensionContext context, Throwable cause) {
        test(context).fail(cause);
    }

    @Override
    public synchronized void testAborted(ExtensionContext context, Throwable cause) {
        test(context).skip(cause);
    }

    private ExtentTest test(ExtensionContext context) {
        return TESTS.computeIfAbsent(context.getUniqueId(), key -> extent.createTest(
                context.getRequiredTestClass().getSimpleName() + " / " + context.getDisplayName()));
    }

    @Override
    public synchronized void afterAll(ExtensionContext context) {
        if (extent != null) extent.flush();
    }
}
