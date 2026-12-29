package com.fasterxml.jackson.core.io;

/* JADX INFO: compiled from: IOContext.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f4256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.fasterxml.jackson.core.a f4257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f4258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.fasterxml.jackson.core.o.a f4259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected byte[] f4260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected byte[] f4261f;
    protected char[] g;
    protected char[] h;
    protected char[] i;

    public c(com.fasterxml.jackson.core.o.a aVar, Object obj, boolean z) {
        this.f4259d = aVar;
        this.f4256a = obj;
        this.f4258c = z;
    }

    private IllegalArgumentException s() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }

    protected final void a(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    protected final void b(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw s();
        }
    }

    protected final void c(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw s();
        }
    }

    public char[] d() {
        a(this.h);
        char[] cArrC = this.f4259d.c(1);
        this.h = cArrC;
        return cArrC;
    }

    public byte[] e() {
        a(this.f4260e);
        byte[] bArrA = this.f4259d.a(0);
        this.f4260e = bArrA;
        return bArrA;
    }

    public char[] f() {
        a(this.g);
        char[] cArrC = this.f4259d.c(0);
        this.g = cArrC;
        return cArrC;
    }

    public char[] g(int i) {
        a(this.g);
        char[] cArrD = this.f4259d.d(0, i);
        this.g = cArrD;
        return cArrD;
    }

    public byte[] h() {
        a(this.f4261f);
        byte[] bArrA = this.f4259d.a(1);
        this.f4261f = bArrA;
        return bArrA;
    }

    public com.fasterxml.jackson.core.o.i i() {
        return new com.fasterxml.jackson.core.o.i(this.f4259d);
    }

    public com.fasterxml.jackson.core.a j() {
        return this.f4257b;
    }

    public Object k() {
        return this.f4256a;
    }

    public boolean l() {
        return this.f4258c;
    }

    public void m(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.h);
            this.h = null;
            this.f4259d.j(1, cArr);
        }
    }

    public void n(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.i);
            this.i = null;
            this.f4259d.j(3, cArr);
        }
    }

    public void o(byte[] bArr) {
        if (bArr != null) {
            b(bArr, this.f4260e);
            this.f4260e = null;
            this.f4259d.i(0, bArr);
        }
    }

    public void p(char[] cArr) {
        if (cArr != null) {
            c(cArr, this.g);
            this.g = null;
            this.f4259d.j(0, cArr);
        }
    }

    public void q(byte[] bArr) {
        if (bArr != null) {
            b(bArr, this.f4261f);
            this.f4261f = null;
            this.f4259d.i(1, bArr);
        }
    }

    public void r(com.fasterxml.jackson.core.a aVar) {
        this.f4257b = aVar;
    }
}
