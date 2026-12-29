package com.google.zxing.f.b;

/* JADX INFO: compiled from: Token.java */
/* JADX INFO: loaded from: classes.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f9912b = new e(null, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f9913a;

    g(g gVar) {
        this.f9913a = gVar;
    }

    final g a(int i, int i2) {
        return new e(this, i, i2);
    }

    final g b(int i, int i2) {
        return new b(this, i, i2);
    }

    abstract void c(com.google.zxing.g.a aVar, byte[] bArr);

    final g d() {
        return this.f9913a;
    }
}
