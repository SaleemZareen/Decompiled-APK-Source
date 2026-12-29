package org.apache.http.j0;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: VersionInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f12801e;

    protected j(String str, String str2, String str3, String str4, String str5) {
        a.i(str, "Package identifier");
        this.f12797a = str;
        this.f12798b = str2 == null ? "UNAVAILABLE" : str2;
        this.f12799c = str3 == null ? "UNAVAILABLE" : str3;
        this.f12800d = str4 == null ? "UNAVAILABLE" : str4;
        this.f12801e = str5 == null ? "UNAVAILABLE" : str5;
    }

    protected static j a(String str, Map<?, ?> map, ClassLoader classLoader) {
        String str2;
        String str3;
        String str4;
        a.i(str, "Package identifier");
        if (map != null) {
            String str5 = (String) map.get("info.module");
            if (str5 != null && str5.length() < 1) {
                str5 = null;
            }
            String str6 = (String) map.get("info.release");
            if (str6 != null && (str6.length() < 1 || str6.equals("${pom.version}"))) {
                str6 = null;
            }
            String str7 = (String) map.get("info.timestamp");
            str4 = (str7 == null || (str7.length() >= 1 && !str7.equals("${mvn.timestamp}"))) ? str7 : null;
            str2 = str5;
            str3 = str6;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        return new j(str, str2, str3, str4, classLoader != null ? classLoader.toString() : null);
    }

    public static String c(String str, String str2, Class<?> cls) {
        j jVarD = d(str2, cls.getClassLoader());
        return String.format("%s/%s (Java/%s)", str, jVarD != null ? jVarD.b() : "UNAVAILABLE", System.getProperty("java.version"));
    }

    public static j d(String str, ClassLoader classLoader) {
        Properties properties;
        a.i(str, "Package identifier");
        if (classLoader == null) {
            classLoader = Thread.currentThread().getContextClassLoader();
        }
        try {
            InputStream resourceAsStream = classLoader.getResourceAsStream(str.replace('.', '/') + "/version.properties");
            if (resourceAsStream != null) {
                try {
                    properties = new Properties();
                    properties.load(resourceAsStream);
                    try {
                        resourceAsStream.close();
                    } catch (IOException unused) {
                    }
                } catch (Throwable th) {
                    resourceAsStream.close();
                    throw th;
                }
            } else {
                properties = null;
            }
        } catch (IOException unused2) {
            properties = null;
        }
        if (properties != null) {
            return a(str, properties, classLoader);
        }
        return null;
    }

    public final String b() {
        return this.f12799c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.f12797a.length() + 20 + this.f12798b.length() + this.f12799c.length() + this.f12800d.length() + this.f12801e.length());
        sb.append("VersionInfo(");
        sb.append(this.f12797a);
        sb.append(':');
        sb.append(this.f12798b);
        if (!"UNAVAILABLE".equals(this.f12799c)) {
            sb.append(':');
            sb.append(this.f12799c);
        }
        if (!"UNAVAILABLE".equals(this.f12800d)) {
            sb.append(':');
            sb.append(this.f12800d);
        }
        sb.append(')');
        if (!"UNAVAILABLE".equals(this.f12801e)) {
            sb.append('@');
            sb.append(this.f12801e);
        }
        return sb.toString();
    }
}
