
package com.github.group1.guitarportal380;

import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class PortalStore {
    private PortalStore() {}

    public static final Path PATH = Paths.get(
        System.getProperty("user.home"), "GuitarPortalData", "students.xlsx");

    // Demonstration prices until your group sets actual prices.

public static int priceCents(String title) {
    return switch (title) {

        // Beginner Classes
        case "Guitar Basics" -> 4999;
        case "Common Chords" -> 5999;
        case "Basic Theory" -> 5999;

        // Intermediate Classes
        case "Scales" -> 5999;
        case "Barre Chords" -> 5999;
        case "Intermediate Theory" -> 5999;

        // Advanced Classes
        case "Composition" -> 6999;
        case "Fingerstyle Techniques" -> 6999;
        case "Advanced Theory" -> 6999;

        default -> throw new IllegalArgumentException(
            "Unknown class: " + title);
    };
}


    public record Student(String id, String name, String username,
            String level, String pendingClass, String pendingInstructor,
            String email, String status) {}
    public record Course(String title, String level, String instructor, int cents) {}
    public record StaffStudent(String name, String username,
            String course, String email, String status) {}

    private static final DataFormatter FORMAT = new DataFormatter();
    private static String read(Row r, int column) {
        return r == null || r.getCell(column) == null ? "" :
            FORMAT.formatCellValue(r.getCell(column)).trim();
    }
    private static void write(Row r, int column, String value) {
        Cell c = r.getCell(column);
        if (c == null) c = r.createCell(column);
        c.setCellValue(value == null ? "" : value);
    }
    private static Sheet sheet(Workbook wb, String name, String... headings) {
        Sheet s = wb.getSheet(name);
        if (s == null) s = wb.createSheet(name);
        Row head = s.getRow(0);
        if (head == null) head = s.createRow(0);
        if (!read(head, 0).isEmpty() && !read(head, 0).equals(headings[0])) {
            throw new IllegalStateException("Unexpected first column in " + name);
        }
        for (int i = 0; i < headings.length; i++) {
            if (read(head, i).isEmpty()) write(head, i, headings[i]);
        }
        return s;
    }
    private static Sheet registrations(Workbook wb) {
        // Columns A-F are preserved from the earlier version of the app.
        return sheet(wb, "Registrations", "Registration ID", "Student Name",
            "Username", "Difficulty", "Class", "Instructor", "Email",
            "Status", "Legacy Migrated", "Pending Class", "Pending Instructor");
    }
    private static Sheet enrollments(Workbook wb) {
        return sheet(wb, "Enrollments", "Registration ID", "Class",
            "Difficulty", "Instructor", "Price Cents", "Status");
    }
    private static Sheet staff(Workbook wb) {
        return sheet(wb, "StaffAccounts", "Staff ID", "Name", "Username",
            "Salt", "Password Hash");
    }
    private static Workbook open() throws IOException {
        Files.createDirectories(PATH.getParent());
        if (!Files.isRegularFile(PATH) || Files.size(PATH) == 0) {
            return new XSSFWorkbook();
        }
        try (InputStream in = Files.newInputStream(PATH)) {
            return WorkbookFactory.create(in);
        }
    }
    private static void save(Workbook wb) throws IOException {
        Path tmp = Files.createTempFile(PATH.getParent(), "guitar-", ".xlsx");
        try {
            try (OutputStream out = Files.newOutputStream(tmp)) {
                wb.write(out);
            }
            try {
                Files.move(tmp, PATH, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(tmp, PATH, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(tmp);
        }
    }
    private static Row byId(Sheet s, String id) {
        for (int n = 1; n <= s.getLastRowNum(); n++) {
            Row r = s.getRow(n);
            if (id.equals(read(r, 0))) return r;
        }
        return null;
    }
    private static Row append(Sheet s) {
        return s.createRow(s.getLastRowNum() + 1);
    }
    private static String normal(String value) {
        return value.trim().toLowerCase(Locale.ROOT);
    }
    private static Student student(Row r) {
        return new Student(read(r, 0), read(r, 1), read(r, 2), read(r, 3),
            read(r, 9), read(r, 10), read(r, 6),
            read(r, 7).isEmpty() ? "DRAFT" : read(r, 7));
    }
    private static String hash(char[] password, byte[] salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(password, salt, 180_000, 256);
        try {
            byte[] derived = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(derived);
        } finally {
            spec.clearPassword();
        }
    }

    // Only newly created accounts have their one-time passwords returned.
    public static synchronized Map<String, String> seedStaff() throws Exception {
        Map<String, String> created = new LinkedHashMap<>();
        try (Workbook wb = open()) {
            registrations(wb);
            enrollments(wb);
            Sheet s = staff(wb);
            for (String[] identity : new String[][] {
                    {"Dr. Smith", "dr.smith"},
                    {"Prof. Lee", "prof.lee"},
                    {"Ms. Garcia", "ms.garcia"}}) {
                boolean exists = false;
                for (int i = 1; i <= s.getLastRowNum(); i++) {
                    if (normal(read(s.getRow(i), 2)).equals(identity[1])) {
                        exists = true;
                        break;
                    }
                }
                if (exists) continue;
                
byte[] salt = new byte[16];
SecureRandom rng = new SecureRandom();
rng.nextBytes(salt);

// Simple passwords for the class project
String password = switch (identity[1]) {
    case "dr.smith" -> "Smith123!";
    case "prof.lee" -> "Lee123!";
    case "ms.garcia" -> "Garcia123!";
    default -> throw new IllegalArgumentException(
        "Unknown staff account");
};

                Row r = append(s);
                write(r, 0, UUID.randomUUID().toString());
                write(r, 1, identity[0]);
                write(r, 2, identity[1]);
                write(r, 3, Base64.getEncoder().encodeToString(salt));
                write(r, 4, hash(password.toCharArray(), salt));
                created.put(identity[1], password);
            }
            save(wb);
        }
        return created;
    }

    public static synchronized String authenticateStaff(
            String username, String password) throws Exception {
        try (Workbook wb = open()) {
            Sheet s = staff(wb);
            for (int i = 1; i <= s.getLastRowNum(); i++) {
                Row r = s.getRow(i);
                if (!normal(read(r, 2)).equals(normal(username))) continue;
                byte[] salt = Base64.getDecoder().decode(read(r, 3));
                byte[] stored = Base64.getDecoder().decode(read(r, 4));
                byte[] actual = Base64.getDecoder().decode(
                    hash(password.toCharArray(), salt));
                return MessageDigest.isEqual(stored, actual) ? read(r, 1) : null;
            }
        }
        return null;
    }

    public static synchronized Student loginStudent(
            String name, String username) throws Exception {
        if (name.isBlank() || username.isBlank()) {
            throw new IllegalArgumentException("Name and username are required");
        }
        try (Workbook wb = open()) {
            Sheet s = registrations(wb);
            Sheet e = enrollments(wb);
            Row found = null;
            for (int n = 1; n <= s.getLastRowNum(); n++) {
                Row r = s.getRow(n);
                if (normal(read(r, 2)).equals(normal(username))) found = r;
            }
            if (found == null) {
                found = append(s);
                write(found, 0, UUID.randomUUID().toString());
                write(found, 1, name.trim());
                write(found, 2, username.trim());
                write(found, 7, "DRAFT");
                write(found, 8, "Y");
            } else {
                if (!normal(read(found, 1)).equals(normal(name))) {
                    throw new IllegalArgumentException(
                        "That username is already associated with another name");
                }
                // Import an old single-class registration exactly once.
                if (!"Y".equals(read(found, 8))) {
                    String title = read(found, 4);
                    String instructor = read(found, 5);
                    String level = read(found, 3);
                    if (!title.isBlank() && !instructor.isBlank() &&
                            !level.isBlank() && !contains(e, read(found, 0), title)) {
                        Row row = append(e);
                        write(row, 0, read(found, 0));
                        write(row, 1, title);
                        write(row, 2, level);
                        write(row, 3, instructor);
                        write(row, 4, String.valueOf(priceCents(title)));
                        write(row, 5, "ACTIVE");
                    }
                    write(found, 8, "Y");
                }
            }
            Student result = student(found);
            save(wb);
            return result;
        }
    }
    private static boolean contains(Sheet s, String id, String title) {
        for (int n = 1; n <= s.getLastRowNum(); n++) {
            Row r = s.getRow(n);
            if (id.equals(read(r, 0)) && title.equalsIgnoreCase(read(r, 1))) {
                return true;
            }
        }
        return false;
    }
    public static synchronized void saveProgress(Student st) throws Exception {
        try (Workbook wb = open()) {
            Row r = byId(registrations(wb), st.id());
            if (r == null) throw new IllegalStateException("Student not found");
            write(r, 3, st.level());
            write(r, 9, st.pendingClass());
            write(r, 10, st.pendingInstructor());
            write(r, 6, st.email());
            write(r, 7, st.status());
            save(wb);
        }
    }
    public static synchronized boolean addCourse(String id, String level,
            String title, String teacher) throws Exception {
        try (Workbook wb = open()) {
            Sheet en = enrollments(wb);
            for (int i = 1; i <= en.getLastRowNum(); i++) {
                Row r = en.getRow(i);
                if (!id.equals(read(r, 0)) || !title.equalsIgnoreCase(read(r, 1))) {
                    continue;
                }
                if ("ACTIVE".equals(read(r, 5))) return false;
                write(r, 2, level);
                write(r, 3, teacher);
                write(r, 4, String.valueOf(priceCents(title)));
                write(r, 5, "ACTIVE");
                clearPending(wb, id);
                save(wb);
                return true;
            }
            Row r = append(en);
            write(r, 0, id);
            write(r, 1, title);
            write(r, 2, level);
            write(r, 3, teacher);
            write(r, 4, String.valueOf(priceCents(title)));
            write(r, 5, "ACTIVE");
            clearPending(wb, id);
            save(wb);
            return true;
        }
    }
    private static void clearPending(Workbook wb, String id) {
        Row r = byId(registrations(wb), id);
        if (r == null) throw new IllegalStateException("Student not found");
        write(r, 9, "");
        write(r, 10, "");
        write(r, 7, "DRAFT");
    }
    public static synchronized void removeCourse(String id, String title)
            throws Exception {
        try (Workbook wb = open()) {
            Sheet en = enrollments(wb);
            for (int i = 1; i <= en.getLastRowNum(); i++) {
                Row r = en.getRow(i);
                if (id.equals(read(r, 0)) && title.equals(read(r, 1))
                        && "ACTIVE".equals(read(r, 5))) {
                    write(r, 5, "REMOVED");
                    Row student = byId(registrations(wb), id);
                    if (student != null) write(student, 7, "DRAFT");
                    save(wb);
                    return;
                }
            }
            throw new IllegalArgumentException("Course not found in cart");
        }
    }

public static synchronized List<Course> courses(String id)
        throws Exception {

    List<Course> result = new ArrayList<>();

    try (Workbook wb = open()) {

        Sheet en = enrollments(wb);
        boolean updated = false;

        for (int i = 1; i <= en.getLastRowNum(); i++) {

            Row r = en.getRow(i);

            if (r == null) {
                continue;
            }

            if (id.equals(read(r, 0))
                    && "ACTIVE".equals(read(r, 5))) {

                String title = read(r, 1);

                // Get the correct price based on the class.
                int price = priceCents(title);

                // Update old Excel prices if necessary.
                if (!String.valueOf(price).equals(read(r, 4))) {
                    write(r, 4, String.valueOf(price));
                    updated = true;
                }

                result.add(new Course(
                        title,
                        read(r, 2),
                        read(r, 3),
                        price
                ));
            }
        }

        // Save any updated prices to Excel.
        if (updated) {
            save(wb);
        }
    }

    return result;
}

    public static synchronized List<StaffStudent> studentsForStaff(
            String teacher, String level) throws Exception {
        List<StaffStudent> result = new ArrayList<>();
        try (Workbook wb = open()) {
            Sheet en = enrollments(wb);
            Sheet reg = registrations(wb);
            for (int i = 1; i <= en.getLastRowNum(); i++) {
                Row row = en.getRow(i);
                if (!"ACTIVE".equals(read(row, 5)) ||
                        !teacher.equals(read(row, 3)) || !level.equals(read(row, 2))) {
                    continue;
                }
                Row student = byId(reg, read(row, 0));
                if (student != null) {
                    result.add(new StaffStudent(read(student, 1), read(student, 2),
                        read(row, 1), read(student, 6), read(student, 7)));
                }
            }
        }
        return result;
    }
    public static synchronized void setStatus(String id, String email,
            String status) throws Exception {
        try (Workbook wb = open()) {
            Row r = byId(registrations(wb), id);
            if (r == null) throw new IllegalStateException("Student not found");
            write(r, 6, email);
            write(r, 7, status);
            save(wb);
        }
    }
}