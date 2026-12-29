package com.google.firebase.database;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DatabaseError.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<Integer, String> f8562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, Integer> f8563d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8565b;

    static {
        HashMap map = new HashMap();
        f8562c = map;
        map.put(-1, "The transaction needs to be run again with current data");
        map.put(-2, "The server indicated that this operation failed");
        map.put(-3, "This client does not have permission to perform this operation");
        map.put(-4, "The operation had to be aborted due to a network disconnect");
        map.put(-6, "The supplied auth token has expired");
        map.put(-7, "The supplied auth token was invalid");
        map.put(-8, "The transaction had too many retries");
        map.put(-9, "The transaction was overridden by a subsequent set");
        map.put(-10, "The service is unavailable");
        map.put(-11, "User code called from the Firebase Database runloop threw an exception:\n");
        map.put(-24, "The operation could not be performed due to a network error");
        map.put(-25, "The write was canceled by the user.");
        map.put(-999, "An unknown error occurred");
        HashMap map2 = new HashMap();
        f8563d = map2;
        map2.put("datastale", -1);
        map2.put("failure", -2);
        map2.put("permission_denied", -3);
        map2.put("disconnected", -4);
        map2.put("expired_token", -6);
        map2.put("invalid_token", -7);
        map2.put("maxretries", -8);
        map2.put("overriddenbyset", -9);
        map2.put("unavailable", -10);
        map2.put("network_error", -24);
        map2.put("write_canceled", -25);
    }

    private b(int i, String str) {
        this(i, str, null);
    }

    public static b a(int i) {
        Map<Integer, String> map = f8562c;
        if (map.containsKey(Integer.valueOf(i))) {
            return new b(i, map.get(Integer.valueOf(i)), null);
        }
        throw new IllegalArgumentException("Invalid Firebase Database error code: " + i);
    }

    public static b b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return new b(-11, f8562c.get(-11) + stringWriter.toString());
    }

    public static b c(String str) {
        return d(str, null);
    }

    public static b d(String str, String str2) {
        return e(str, str2, null);
    }

    public static b e(String str, String str2, String str3) {
        Integer num = f8563d.get(str.toLowerCase(Locale.US));
        if (num == null) {
            num = -999;
        }
        if (str2 == null) {
            str2 = f8562c.get(num);
        }
        return new b(num.intValue(), str2, str3);
    }

    public int f() {
        return this.f8564a;
    }

    public String toString() {
        return "DatabaseError: " + this.f8565b;
    }

    private b(int i, String str, String str2) {
        this.f8564a = i;
        this.f8565b = str;
    }
}
