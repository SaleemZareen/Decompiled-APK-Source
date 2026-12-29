package com.google.zxing.k.c;

/* JADX INFO: compiled from: QRCode.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.zxing.k.b.b f10004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.zxing.k.b.a f10005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.zxing.k.b.c f10006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10007d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f10008e;

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public b a() {
        return this.f10008e;
    }

    public void c(com.google.zxing.k.b.a aVar) {
        this.f10005b = aVar;
    }

    public void d(int i) {
        this.f10007d = i;
    }

    public void e(b bVar) {
        this.f10008e = bVar;
    }

    public void f(com.google.zxing.k.b.b bVar) {
        this.f10004a = bVar;
    }

    public void g(com.google.zxing.k.b.c cVar) {
        this.f10006c = cVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f10004a);
        sb.append("\n ecLevel: ");
        sb.append(this.f10005b);
        sb.append("\n version: ");
        sb.append(this.f10006c);
        sb.append("\n maskPattern: ");
        sb.append(this.f10007d);
        if (this.f10008e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f10008e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
