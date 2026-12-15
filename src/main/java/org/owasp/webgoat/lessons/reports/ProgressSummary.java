package org.owasp.webgoat.lessons.reports;

import java.util.Map;

public class ProgressSummary {

  private final Map<String, Integer> solvedByLesson;
  private final Map<String, Integer> totalByLesson;

  public ProgressSummary(Map<String, Integer> solvedByLesson, Map<String, Integer> totalByLesson) {
    this.solvedByLesson = solvedByLesson;
    this.totalByLesson = totalByLesson;
  }

  public int percentDone(String lesson) {
    int solved = solvedByLesson.get(lesson);
    int total = totalByLesson.get(lesson);
    return solved * 100 / total;
  }
}
