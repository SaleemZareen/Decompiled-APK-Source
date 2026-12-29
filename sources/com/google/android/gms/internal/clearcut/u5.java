package com.google.android.gms.internal.clearcut;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class u5 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static HashMap<String, String> f5507f;
    private static Object k;
    private static boolean l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Uri f5502a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Uri f5503b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f5504c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f5505d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f5506e = new AtomicBoolean();
    private static final HashMap<String, Boolean> g = new HashMap<>();
    private static final HashMap<String, Integer> h = new HashMap<>();
    private static final HashMap<String, Long> i = new HashMap<>();
    private static final HashMap<String, Float> j = new HashMap<>();
    private static String[] m = new String[0];

    public static long a(ContentResolver contentResolver, String str, long j2) {
        Object objI = i(contentResolver);
        long j3 = 0;
        Long lValueOf = (Long) b(i, str, 0L);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        String strC = c(contentResolver, str, null);
        if (strC != null) {
            try {
                long j4 = Long.parseLong(strC);
                lValueOf = Long.valueOf(j4);
                j3 = j4;
            } catch (NumberFormatException unused) {
            }
        }
        g(objI, i, str, lValueOf);
        return j3;
    }

    private static <T> T b(HashMap<String, T> map, String str, T t) {
        synchronized (u5.class) {
            if (!map.containsKey(str)) {
                return null;
            }
            T t2 = map.get(str);
            if (t2 != null) {
                t = t2;
            }
            return t;
        }
    }

    public static String c(ContentResolver contentResolver, String str, String str2) {
        synchronized (u5.class) {
            e(contentResolver);
            Object obj = k;
            if (f5507f.containsKey(str)) {
                String str3 = f5507f.get(str);
                return str3 != null ? str3 : null;
            }
            String[] strArr = m;
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Cursor cursorQuery = contentResolver.query(f5502a, null, null, new String[]{str}, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(1);
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                f(obj, str, string);
                                return string != null ? string : null;
                            }
                        } finally {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    }
                    f(obj, str, null);
                    return null;
                }
                if (str.startsWith(strArr[i2])) {
                    if (!l || f5507f.isEmpty()) {
                        f5507f.putAll(d(contentResolver, m));
                        l = true;
                        if (f5507f.containsKey(str)) {
                            String str4 = f5507f.get(str);
                            return str4 != null ? str4 : null;
                        }
                    }
                    return null;
                }
                i2++;
            }
        }
    }

    private static Map<String, String> d(ContentResolver contentResolver, String... strArr) {
        Cursor cursorQuery = contentResolver.query(f5503b, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (cursorQuery == null) {
            return treeMap;
        }
        while (cursorQuery.moveToNext()) {
            try {
                treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return treeMap;
    }

    private static void e(ContentResolver contentResolver) {
        if (f5507f == null) {
            f5506e.set(false);
            f5507f = new HashMap<>();
            k = new Object();
            l = false;
            contentResolver.registerContentObserver(f5502a, true, new v5(null));
            return;
        }
        if (f5506e.getAndSet(false)) {
            f5507f.clear();
            g.clear();
            h.clear();
            i.clear();
            j.clear();
            k = new Object();
            l = false;
        }
    }

    private static void f(Object obj, String str, String str2) {
        synchronized (u5.class) {
            if (obj == k) {
                f5507f.put(str, str2);
            }
        }
    }

    private static <T> void g(Object obj, HashMap<String, T> map, String str, T t) {
        synchronized (u5.class) {
            if (obj == k) {
                map.put(str, t);
                f5507f.remove(str);
            }
        }
    }

    public static boolean h(ContentResolver contentResolver, String str, boolean z) {
        Object objI = i(contentResolver);
        HashMap<String, Boolean> map = g;
        Boolean bool = (Boolean) b(map, str, Boolean.valueOf(z));
        if (bool != null) {
            return bool.booleanValue();
        }
        String strC = c(contentResolver, str, null);
        if (strC != null && !strC.equals(BuildConfig.FLAVOR)) {
            if (f5504c.matcher(strC).matches()) {
                z = true;
                bool = Boolean.TRUE;
            } else if (f5505d.matcher(strC).matches()) {
                z = false;
                bool = Boolean.FALSE;
            } else {
                Log.w("Gservices", "attempt to read gservices key " + str + " (value \"" + strC + "\") as boolean");
            }
        }
        g(objI, map, str, bool);
        return z;
    }

    private static Object i(ContentResolver contentResolver) {
        Object obj;
        synchronized (u5.class) {
            e(contentResolver);
            obj = k;
        }
        return obj;
    }
}
