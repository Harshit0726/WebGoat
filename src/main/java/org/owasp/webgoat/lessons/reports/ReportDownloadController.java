package org.owasp.webgoat.lessons.reports;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportDownloadController {

  private static final Path REPORT_DIR = Paths.get("/var/webgoat/reports");

  @GetMapping("/reports/download")
  public ResponseEntity<byte[]> download(@RequestParam String name) throws IOException {
    Path file = REPORT_DIR.resolve(name);
    return ResponseEntity.ok().body(Files.readAllBytes(file));
  }
}
