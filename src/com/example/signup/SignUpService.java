package com.example.signup;

import java.util.*;
import java.util.regex.Pattern;

public class SignUpService {
    // In-memory 'DB'
    private final Set<String> usernames = new HashSet<>();
    private final Set<String> emails = new HashSet<>();

    private static final Pattern USERNAME_RE = Pattern.compile("^[A-Za-z_][A-Za-z0-9_]{2,19}$");
    private static final Pattern EMAIL_RE = Pattern.compile("^[^\s@]+@[^\s@]+\.[^\s@]+$"); // đơn giản
    private static final List<String> RESERVED = Arrays.asList("admin","root","system");

    public ValidationResult register(SignUpRequest req) {
        List<String> errs = new ArrayList<>();

        // username
        if (!USERNAME_RE.matcher(req.username).matches()) {
            errs.add("Username 3-20 ký tự, chữ/số/_, không bắt đầu bằng số.");
        } else if (RESERVED.contains(req.username.toLowerCase())) {
            errs.add("Username bị cấm (admin/root/system).");
        } else if (usernames.contains(req.username)) {
            errs.add("Username đã tồn tại.");
        }

        // email
        if (!EMAIL_RE.matcher(req.email).matches()) {
            errs.add("Email không hợp lệ.");
        } else if (req.email.length() > 254) {
            errs.add("Email quá dài (<=254).");
        } else if (emails.contains(req.email)) {
            errs.add("Email đã tồn tại.");
        }

        // password
        String pw = req.password;
        if (pw == null || pw.length() < 8) {
            errs.add("Mật khẩu tối thiểu 8 ký tự.");
        } else {
            if (!pw.matches(".*[A-Z].*")) errs.add("Mật khẩu cần có chữ hoa.");
            if (!pw.matches(".*[a-z].*")) errs.add("Mật khẩu cần có chữ thường.");
            if (!pw.matches(".*[0-9].*")) errs.add("Mật khẩu cần có chữ số.");
            if (pw.contains(" ")) errs.add("Mật khẩu không chứa khoảng trắng.");
        }

        // confirm
        if (!Objects.equals(req.password, req.confirmPassword)) {
            errs.add("Xác nhận mật khẩu không khớp.");
        }

        // age
        if (req.age < 13) {
            errs.add("Tuổi tối thiểu 13.");
        }

        if (!errs.isEmpty()) {
            return ValidationResult.fail(errs);
        }

        // persist
        usernames.add(req.username);
        emails.add(req.email);
        return ValidationResult.ok();
    }
}
