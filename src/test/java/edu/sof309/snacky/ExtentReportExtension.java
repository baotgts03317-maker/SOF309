package edu.sof309.snacky;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ConcurrentHashMap;

public class ExtentReportExtension implements AfterTestExecutionCallback {
    private static final Path REPORT = Path.of("target", "extent-report.html");
    private static final ExtentReports EXTENT = createReport();
    private static final ConcurrentHashMap<String, ExtentTest> TESTS = new ConcurrentHashMap<>();

    private static ExtentReports createReport() {
        try { Files.createDirectories(REPORT.getParent()); }
        catch (Exception e) { throw new IllegalStateException("Cannot create report folder", e); }
        ExtentReports reports = new ExtentReports();
        reports.attachReporter(new ExtentSparkReporter(REPORT.toString()));
        return reports;
    }

    @Override
    public void afterTestExecution(ExtensionContext context) {
        String key = context.getUniqueId();
        ExtentTest test = TESTS.computeIfAbsent(key, ignored -> EXTENT.createTest(context.getDisplayName()));
        context.getExecutionException().ifPresentOrElse(
                error -> test.fail(error),
                () -> test.pass("Passed"));
        EXTENT.flush();
    }
}
