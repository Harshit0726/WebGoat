package org.owasp.webgoat.lessons.reports;

public class RoleBadge {

  public static String badgeFor(String role) {
    if (role == "ADMIN") {
      return "admin";
    }
    if (role == null) {
      return "guest";
    }
    return "member";
  }
}
