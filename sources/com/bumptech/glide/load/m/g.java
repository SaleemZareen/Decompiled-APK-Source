package com.bumptech.glide.load.m;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: GlideUrl.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements com.bumptech.glide.load.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f3389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final URL f3390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private URL f3393f;
    private volatile byte[] g;
    private int h;

    public g(URL url) {
        this(url, h.f3394a);
    }

    private byte[] d() {
        if (this.g == null) {
            this.g = c().getBytes(com.bumptech.glide.load.f.f3347a);
        }
        return this.g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f3392e)) {
            String string = this.f3391d;
            if (TextUtils.isEmpty(string)) {
                URL url = this.f3390c;
                com.bumptech.glide.r.j.d(url);
                string = url.toString();
            }
            this.f3392e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f3392e;
    }

    private URL g() throws MalformedURLException {
        if (this.f3393f == null) {
            this.f3393f = new URL(f());
        }
        return this.f3393f;
    }

    @Override // com.bumptech.glide.load.f
    public void b(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f3391d;
        if (str != null) {
            return str;
        }
        URL url = this.f3390c;
        com.bumptech.glide.r.j.d(url);
        return url.toString();
    }

    public Map<String, String> e() {
        return this.f3389b.a();
    }

    @Override // com.bumptech.glide.load.f
    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return c().equals(gVar.c()) && this.f3389b.equals(gVar.f3389b);
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    @Override // com.bumptech.glide.load.f
    public int hashCode() {
        if (this.h == 0) {
            int iHashCode = c().hashCode();
            this.h = iHashCode;
            this.h = (iHashCode * 31) + this.f3389b.hashCode();
        }
        return this.h;
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.f3394a);
    }

    public g(URL url, h hVar) {
        com.bumptech.glide.r.j.d(url);
        this.f3390c = url;
        this.f3391d = null;
        com.bumptech.glide.r.j.d(hVar);
        this.f3389b = hVar;
    }

    public g(String str, h hVar) {
        this.f3390c = null;
        com.bumptech.glide.r.j.b(str);
        this.f3391d = str;
        com.bumptech.glide.r.j.d(hVar);
        this.f3389b = hVar;
    }
}
