package jxl.biff.formula;

/* JADX INFO: compiled from: SharedFormulaCellReference.java */
/* JADX INFO: loaded from: classes2.dex */
class y0 extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11836f;
    private int g;
    private int h;
    private jxl.a i;

    static {
        jxl.common.b.a(y0.class);
    }

    public y0(jxl.a aVar) {
        this.i = aVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[5];
        bArr[0] = g1.f11784c.a();
        jxl.biff.d0.f(this.h, bArr, 1);
        int i = this.g;
        if (this.f11835e) {
            i |= 16384;
        }
        if (this.f11836f) {
            i |= 32768;
        }
        jxl.biff.d0.f(i, bArr, 3);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.c(this.g, this.h, stringBuffer);
    }

    public int j(byte[] bArr, int i) {
        jxl.a aVar;
        jxl.a aVar2;
        this.h = jxl.biff.d0.e(bArr[i], bArr[i + 1]);
        int iC = jxl.biff.d0.c(bArr[i + 2], bArr[i + 3]);
        this.g = (byte) (iC & 255);
        boolean z = (iC & 16384) != 0;
        this.f11835e = z;
        this.f11836f = (iC & 32768) != 0;
        if (z && (aVar2 = this.i) != null) {
            this.g = aVar2.u() + this.g;
        }
        if (!this.f11836f || (aVar = this.i) == null) {
            return 4;
        }
        this.h = aVar.s() + this.h;
        return 4;
    }
}
