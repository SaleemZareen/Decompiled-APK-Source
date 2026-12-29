package com.google.zxing.h.b;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: EncoderContext.java */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f9922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.zxing.b f9923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.zxing.b f9924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StringBuilder f9925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f9926f;
    private int g;
    private k h;
    private int i;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c2 = (char) (bytes[i] & 255);
            if (c2 == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c2);
        }
        this.f9921a = sb.toString();
        this.f9922b = l.FORCE_NONE;
        this.f9925e = new StringBuilder(str.length());
        this.g = -1;
    }

    private int h() {
        return this.f9921a.length() - this.i;
    }

    public int a() {
        return this.f9925e.length();
    }

    public StringBuilder b() {
        return this.f9925e;
    }

    public char c() {
        return this.f9921a.charAt(this.f9926f);
    }

    public String d() {
        return this.f9921a;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return h() - this.f9926f;
    }

    public k g() {
        return this.h;
    }

    public boolean i() {
        return this.f9926f < h();
    }

    public void j() {
        this.g = -1;
    }

    public void k() {
        this.h = null;
    }

    public void l(com.google.zxing.b bVar, com.google.zxing.b bVar2) {
        this.f9923c = bVar;
        this.f9924d = bVar2;
    }

    public void m(int i) {
        this.i = i;
    }

    public void n(l lVar) {
        this.f9922b = lVar;
    }

    public void o(int i) {
        this.g = i;
    }

    public void p() {
        q(a());
    }

    public void q(int i) {
        k kVar = this.h;
        if (kVar == null || i > kVar.a()) {
            this.h = k.l(i, this.f9922b, this.f9923c, this.f9924d, true);
        }
    }

    public void r(char c2) {
        this.f9925e.append(c2);
    }

    public void s(String str) {
        this.f9925e.append(str);
    }
}
