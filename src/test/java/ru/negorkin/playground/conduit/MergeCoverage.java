package ru.negorkin.playground.conduit;

import org.testng.annotations.Test;
import ru.negorkin.uicoverage.core.merge.MergeReports;
import ru.negorkin.uicoverage.core.report.CoverageReport;

import java.nio.file.Path;

/**
 * Not a UI test: the merge step after the forked UI tests (second surefire execution, see pom.xml).
 * Combines every fork's snapshot of this build into target/ui-coverage/report.{json,html}.
 */
public class MergeCoverage {

    @Test
    public void mergeForkSnapshots() {
        CoverageReport report = MergeReports.merge(Path.of("target", "ui-coverage"), System.getProperty("coverage.run-id"));
        System.out.println("[playground] interaction coverage: " + report.getSummary().getInteractionPercent() + "%");
    }
}
