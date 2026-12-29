package jxl.write.biff;

/* JADX INFO: compiled from: ExtendedSSTRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class a0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f11992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f11993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11994f;

    public a0(int i) {
        super(jxl.biff.i0.q);
        this.f11994f = 0;
        this.f11991c = i;
        int iB = B();
        this.f11992d = new int[iB];
        this.f11993e = new int[iB];
        this.f11994f = 0;
    }

    public void A(int i, int i2) {
        int[] iArr = this.f11992d;
        int i3 = this.f11994f;
        iArr[i3] = i + i2;
        this.f11993e[i3] = i2;
        this.f11994f = i3 + 1;
    }

    public int B() {
        int iC = C();
        if (iC != 0) {
            return ((this.f11991c + iC) - 1) / iC;
        }
        return 0;
    }

    public int C() {
        return ((this.f11991c + 128) - 1) / 128;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        int iB = B();
        byte[] bArr = new byte[(iB * 8) + 2];
        jxl.biff.d0.f(C(), bArr, 0);
        for (int i = 0; i < iB; i++) {
            int i2 = i * 8;
            jxl.biff.d0.a(this.f11992d[i], bArr, i2 + 2);
            jxl.biff.d0.f(this.f11993e[i], bArr, i2 + 6);
        }
        return bArr;
    }
}
