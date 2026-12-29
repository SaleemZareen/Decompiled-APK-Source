package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class v2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static HashMap<String, String> f6480f;
    private static Object k;
    private static boolean l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f6475a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f6476b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f6477c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f6478d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f6479e = new AtomicBoolean();
    static final HashMap<String, Boolean> g = new HashMap<>();
    static final HashMap<String, Integer> h = new HashMap<>();
    static final HashMap<String, Long> i = new HashMap<>();
    static final HashMap<String, Float> j = new HashMap<>();
    static final String[] m = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (v2.class) {
            String str3 = null;
            if (f6480f == null) {
                f6479e.set(false);
                f6480f = new HashMap<>();
                k = new Object();
                l = false;
                contentResolver.registerContentObserver(f6475a, true, new u2(null));
            } else if (f6479e.getAndSet(false)) {
                f6480f.clear();
                g.clear();
                h.clear();
                i.clear();
                j.clear();
                k = new Object();
                l = false;
            }
            Object obj = k;
            if (f6480f.containsKey(str)) {
                String str4 = f6480f.get(str);
                if (str4 != null) {
                    str3 = str4;
                }
                return str3;
            }
            int length = m.length;
            Cursor cursorQuery = contentResolver.query(f6475a, null, null, new String[]{str}, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    c(obj, str, null);
                    return null;
                }
                String string = cursorQuery.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                c(obj, str, string);
                return string != null ? string : null;
            } finally {
                cursorQuery.close();
            }
        }
    }

    private static void c(Object obj, String str, String str2) {
        synchronized (v2.class) {
            if (obj == k) {
                f6480f.put(str, str2);
            }
        }
    }
}
