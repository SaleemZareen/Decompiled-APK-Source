package jxl.biff.drawing;

import java.util.ArrayList;

/* JADX INFO: compiled from: Dgg.java */
/* JADX INFO: loaded from: classes2.dex */
class l extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f11719f;

    /* JADX INFO: compiled from: Dgg.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11721b;

        a(int i, int i2) {
            this.f11720a = i;
            this.f11721b = i2;
        }
    }

    static {
        jxl.common.b.a(l.class);
    }

    public l(u uVar) {
        super(uVar);
        this.f11719f = new ArrayList();
        byte[] bArrA = a();
        jxl.biff.d0.d(bArrA[0], bArrA[1], bArrA[2], bArrA[3]);
        this.f11717d = jxl.biff.d0.d(bArrA[4], bArrA[5], bArrA[6], bArrA[7]);
        this.f11718e = jxl.biff.d0.d(bArrA[8], bArrA[9], bArrA[10], bArrA[11]);
        jxl.biff.d0.d(bArrA[12], bArrA[13], bArrA[14], bArrA[15]);
        int i = 16;
        for (int i2 = 0; i2 < this.f11717d; i2++) {
            this.f11719f.add(new a(jxl.biff.d0.c(bArrA[i], bArrA[i + 1]), jxl.biff.d0.c(bArrA[i + 2], bArrA[i + 3])));
            i += 4;
        }
    }

    @Override // jxl.biff.drawing.r, jxl.biff.drawing.t
    byte[] b() {
        int size = this.f11719f.size();
        this.f11717d = size;
        int i = 16;
        byte[] bArr = new byte[(size * 4) + 16];
        this.f11716c = bArr;
        jxl.biff.d0.a(this.f11718e + 1024, bArr, 0);
        jxl.biff.d0.a(this.f11717d, this.f11716c, 4);
        jxl.biff.d0.a(this.f11718e, this.f11716c, 8);
        jxl.biff.d0.a(1, this.f11716c, 12);
        for (int i2 = 0; i2 < this.f11717d; i2++) {
            a aVar = (a) this.f11719f.get(i2);
            jxl.biff.d0.f(aVar.f11720a, this.f11716c, i);
            jxl.biff.d0.f(aVar.f11721b, this.f11716c, i + 2);
            i += 4;
        }
        return j(this.f11716c);
    }

    void m(int i, int i2) {
        this.f11719f.add(new a(i, i2));
    }

    a n(int i) {
        return (a) this.f11719f.get(i);
    }

    public l(int i, int i2) {
        super(v.i);
        this.f11718e = i;
        this.f11719f = new ArrayList();
    }
}
