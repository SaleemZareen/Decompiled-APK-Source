package jxl.biff.drawing;

/* JADX INFO: compiled from: EscherRecordData.java */
/* JADX INFO: loaded from: classes2.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11745f;
    private boolean g;
    private v h;
    private w i;

    static {
        jxl.common.b.a(u.class);
    }

    public u(w wVar, int i) {
        this.i = wVar;
        this.f11740a = i;
        byte[] data = wVar.getData();
        this.f11745f = data.length;
        int i2 = this.f11740a;
        int iC = jxl.biff.d0.c(data[i2], data[i2 + 1]);
        this.f11741b = (65520 & iC) >> 4;
        this.f11742c = iC & 15;
        int i3 = this.f11740a;
        this.f11743d = jxl.biff.d0.c(data[i3 + 2], data[i3 + 3]);
        int i4 = this.f11740a;
        this.f11744e = jxl.biff.d0.d(data[i4 + 4], data[i4 + 5], data[i4 + 6], data[i4 + 7]);
        if (this.f11742c == 15) {
            this.g = true;
        } else {
            this.g = false;
        }
    }

    byte[] a() {
        byte[] bArr = new byte[this.f11744e];
        System.arraycopy(this.i.getData(), this.f11740a + 8, bArr, 0, this.f11744e);
        return bArr;
    }

    w b() {
        return this.i;
    }

    int c() {
        return this.f11741b;
    }

    public int d() {
        return this.f11744e;
    }

    int e() {
        return this.f11740a;
    }

    int f() {
        return this.f11745f;
    }

    v g() {
        if (this.h == null) {
            this.h = v.a(this.f11743d);
        }
        return this.h;
    }

    public boolean h() {
        return this.g;
    }

    void i(boolean z) {
        this.g = z;
    }

    byte[] j(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 8];
        System.arraycopy(bArr, 0, bArr2, 8, bArr.length);
        if (this.g) {
            this.f11742c = 15;
        }
        jxl.biff.d0.f((this.f11741b << 4) | this.f11742c, bArr2, 0);
        jxl.biff.d0.f(this.f11743d, bArr2, 2);
        jxl.biff.d0.a(bArr.length, bArr2, 4);
        return bArr2;
    }

    void k(int i) {
        this.f11741b = i;
    }

    void l(int i) {
        this.f11742c = i;
    }

    public u(v vVar) {
        this.h = vVar;
        this.f11743d = vVar.b();
    }
}
