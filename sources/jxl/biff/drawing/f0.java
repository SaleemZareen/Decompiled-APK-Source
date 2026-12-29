package jxl.biff.drawing;

/* JADX INFO: compiled from: Sp.java */
/* JADX INFO: loaded from: classes2.dex */
class f0 extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11694f;

    static {
        jxl.common.b.a(f0.class);
    }

    public f0(u uVar) {
        super(uVar);
        this.f11692d = d();
        byte[] bArrA = a();
        this.f11693e = jxl.biff.d0.d(bArrA[0], bArrA[1], bArrA[2], bArrA[3]);
        this.f11694f = jxl.biff.d0.d(bArrA[4], bArrA[5], bArrA[6], bArrA[7]);
    }

    @Override // jxl.biff.drawing.r, jxl.biff.drawing.t
    byte[] b() {
        byte[] bArr = new byte[8];
        this.f11691c = bArr;
        jxl.biff.d0.a(this.f11693e, bArr, 0);
        jxl.biff.d0.a(this.f11694f, this.f11691c, 4);
        return j(this.f11691c);
    }

    public f0(d0 d0Var, int i, int i2) {
        super(v.m);
        l(2);
        int iA = d0Var.a();
        this.f11692d = iA;
        this.f11693e = i;
        this.f11694f = i2;
        k(iA);
    }
}
