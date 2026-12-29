package com.google.android.gms.common.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f5045b = new h("LibraryVersion", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m f5046c = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f5047a = new ConcurrentHashMap();

    protected m() {
    }

    public static m a() {
        return f5046c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Deprecated
    public String b(String str) throws Throwable {
        ?? r4;
        String property;
        p.h(str, "Please provide a valid libraryName");
        if (this.f5047a.containsKey(str)) {
            return (String) this.f5047a.get(str);
        }
        Properties properties = new Properties();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        InputStream inputStream = null;
        try {
            try {
                InputStream resourceAsStream = m.class.getResourceAsStream(String.format("/%s.properties", str));
                try {
                    if (resourceAsStream != null) {
                        properties.load(resourceAsStream);
                        property = properties.getProperty("version", null);
                        f5045b.e("LibraryVersion", str + " version is " + property);
                    } else {
                        f5045b.f("LibraryVersion", "Failed to get app version for libraryName: " + str);
                    }
                    if (resourceAsStream != null) {
                        r3 = property;
                        com.google.android.gms.common.util.l.b(resourceAsStream);
                    }
                } catch (IOException e2) {
                    e = e2;
                    r4 = r3;
                    inputStream = resourceAsStream;
                    f5045b.c("LibraryVersion", "Failed to get app version for libraryName: " + str, e);
                    if (inputStream != null) {
                        com.google.android.gms.common.util.l.b(inputStream);
                    }
                    r3 = r4;
                } catch (Throwable th) {
                    th = th;
                    r3 = resourceAsStream;
                    if (r3 != 0) {
                        com.google.android.gms.common.util.l.b(r3);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            r4 = 0;
        }
        if (r3 == 0) {
            f5045b.b("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            r3 = "UNKNOWN";
        }
        this.f5047a.put(str, r3);
        return r3;
    }
}
