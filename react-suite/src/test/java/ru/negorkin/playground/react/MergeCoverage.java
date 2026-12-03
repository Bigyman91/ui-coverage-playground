package ru.negorkin.playground.react;

import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import ru.negorkin.uicoverage.core.merge.MergeReports;
import ru.negorkin.uicoverage.core.report.CoverageReport;

/**
 * Not a UI test: the merge step after the forked UI tests (second surefire execution, see pom.xml).
 * Combines every fork's snapshot of this build into target/ui-coverage/report.{json,html}.
 */
public class MergeCoverage {

    @Test
    public void mergeForkSnapshots() {
        CoverageReport report = MergeReports.merge(Path.of("target", "ui-coverage"), System.getProperty("coverage.run-id"));
        System.out.println("[react-suite] interaction coverage: " + report.getSummary().getInteractionPercent() + "%");
    }
}
