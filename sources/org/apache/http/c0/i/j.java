package org.apache.http.c0.i;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: MultipartEntityBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char[] f12462f = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12463a = "form-data";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f12464b = e.STRICT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12465c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Charset f12466d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<b> f12467e = null;

    /* JADX INFO: compiled from: MultipartEntityBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f12468a;

        static {
            int[] iArr = new int[e.values().length];
            f12468a = iArr;
            try {
                iArr[e.BROWSER_COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12468a[e.RFC6532.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    j() {
    }

    public static j g() {
        return new j();
    }

    private String h() {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        int iNextInt = random.nextInt(11) + 30;
        for (int i = 0; i < iNextInt; i++) {
            char[] cArr = f12462f;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    private String i(String str, Charset charset) {
        StringBuilder sb = new StringBuilder();
        sb.append("multipart/form-data; boundary=");
        sb.append(str);
        if (charset != null) {
            sb.append("; charset=");
            sb.append(charset.name());
        }
        return sb.toString();
    }

    public j a(String str, org.apache.http.c0.i.l.b bVar) {
        org.apache.http.j0.a.i(str, "Name");
        org.apache.http.j0.a.i(bVar, "Content body");
        b(new b(str, bVar));
        return this;
    }

    j b(b bVar) {
        if (bVar == null) {
            return this;
        }
        if (this.f12467e == null) {
            this.f12467e = new ArrayList();
        }
        this.f12467e.add(bVar);
        return this;
    }

    public j c(String str, String str2) {
        d(str, str2, org.apache.http.c0.f.A);
        return this;
    }

    public j d(String str, String str2, org.apache.http.c0.f fVar) {
        a(str, new org.apache.http.c0.i.l.e(str2, fVar));
        return this;
    }

    public org.apache.http.j e() {
        return f();
    }

    k f() {
        org.apache.http.c0.i.a dVar;
        String str = this.f12463a;
        if (str == null) {
            str = "form-data";
        }
        Charset charset = this.f12466d;
        String strH = this.f12465c;
        if (strH == null) {
            strH = h();
        }
        List arrayList = this.f12467e != null ? new ArrayList(this.f12467e) : Collections.emptyList();
        e eVar = this.f12464b;
        if (eVar == null) {
            eVar = e.STRICT;
        }
        int i = a.f12468a[eVar.ordinal()];
        if (i != 1) {
            dVar = i != 2 ? new g(str, charset, strH, arrayList) : new f(str, charset, strH, arrayList);
        } else {
            dVar = new d(str, charset, strH, arrayList);
        }
        return new k(dVar, i(strH, charset), dVar.f());
    }

    public j j(Charset charset) {
        this.f12466d = charset;
        return this;
    }

    public j k(e eVar) {
        this.f12464b = eVar;
        return this;
    }
}
