package com.google.firebase.database.s.h0;

import com.google.firebase.database.DatabaseException;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Validation.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f8822a = Pattern.compile("[\\[\\]\\.#$]");

    static {
        Pattern.compile("[\\[\\]\\.#\\$\\/\\u0000-\\u001F\\u007F]");
    }

    private static boolean a(String str) {
        return !f8822a.matcher(str).find();
    }

    public static void b(String str) throws DatabaseException {
        if (a(str)) {
            return;
        }
        throw new DatabaseException("Invalid Firebase Database path: " + str + ". Firebase Database paths must not contain '.', '#', '$', '[', or ']'");
    }

    public static void c(String str) throws DatabaseException {
        if (str.startsWith(".info")) {
            b(str.substring(5));
        } else if (str.startsWith("/.info")) {
            b(str.substring(6));
        } else {
            b(str);
        }
    }
}
