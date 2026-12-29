package com.google.firebase.database.t;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: compiled from: LogWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f8981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8983c;

    public c(d dVar, String str) {
        this(dVar, str, null);
    }

    private static String d(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private long g() {
        return System.currentTimeMillis();
    }

    private String h(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        if (this.f8983c == null) {
            return str;
        }
        return this.f8983c + " - " + str;
    }

    public void a(String str, Throwable th, Object... objArr) {
        if (f()) {
            String strH = h(str, objArr);
            if (th != null) {
                strH = strH + "\n" + d(th);
            }
            this.f8981a.a(d.a.DEBUG, this.f8982b, strH, g());
        }
    }

    public void b(String str, Object... objArr) {
        a(str, null, objArr);
    }

    public void c(String str, Throwable th) {
        this.f8981a.a(d.a.ERROR, this.f8982b, h(str, new Object[0]) + "\n" + d(th), g());
    }

    public void e(String str) {
        this.f8981a.a(d.a.INFO, this.f8982b, h(str, new Object[0]), g());
    }

    public boolean f() {
        return this.f8981a.b().ordinal() <= d.a.DEBUG.ordinal();
    }

    public void i(String str) {
        j(str, null);
    }

    public void j(String str, Throwable th) {
        String strH = h(str, new Object[0]);
        if (th != null) {
            strH = strH + "\n" + d(th);
        }
        this.f8981a.a(d.a.WARN, this.f8982b, strH, g());
    }

    public c(d dVar, String str, String str2) {
        this.f8981a = dVar;
        this.f8982b = str;
        this.f8983c = str2;
    }
}
