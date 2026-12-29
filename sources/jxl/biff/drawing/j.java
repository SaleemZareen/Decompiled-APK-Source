package jxl.biff.drawing;

/* JADX INFO: compiled from: Dg.java */
/* JADX INFO: loaded from: classes2.dex */
class j extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11712f;

    public j(u uVar) {
        super(uVar);
        this.f11710d = d();
        byte[] bArrA = a();
        this.f11711e = jxl.biff.d0.d(bArrA[0], bArrA[1], bArrA[2], bArrA[3]);
        this.f11712f = jxl.biff.d0.d(bArrA[4], bArrA[5], bArrA[6], bArrA[7]);
    }

    @Override // jxl.biff.drawing.r, jxl.biff.drawing.t
    byte[] b() {
        byte[] bArr = new byte[8];
        this.f11709c = bArr;
        jxl.biff.d0.a(this.f11711e, bArr, 0);
        jxl.biff.d0.a(this.f11712f, this.f11709c, 4);
        return j(this.f11709c);
    }

    public j(int i) {
        super(v.k);
        this.f11710d = 1;
        int i2 = i + 1;
        this.f11711e = i2;
        this.f11712f = i2 + 1024 + 1;
        k(1);
    }
}
