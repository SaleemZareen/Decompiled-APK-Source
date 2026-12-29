package jxl.biff.formula;

/* JADX INFO: compiled from: CellReference.java */
/* JADX INFO: loaded from: classes2.dex */
class j extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11799f;
    private int g;
    private int h;
    private jxl.a i;

    static {
        jxl.common.b.a(j.class);
    }

    public j(jxl.a aVar) {
        this.i = aVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[5];
        bArr[0] = !i() ? g1.f11784c.a() : g1.f11784c.b();
        jxl.biff.d0.f(this.h, bArr, 1);
        int i = this.g;
        if (this.f11799f) {
            i |= 32768;
        }
        if (this.f11798e) {
            i |= 16384;
        }
        jxl.biff.d0.f(i, bArr, 3);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.e(this.g, !this.f11798e, this.h, !this.f11799f, stringBuffer);
    }

    public int j(byte[] bArr, int i) {
        this.h = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        int iC = jxl.biff.d0.c(bArr[i + 2], bArr[i + 3]);
        this.g = iC & 255;
        this.f11798e = (iC & 16384) != 0;
        this.f11799f = (iC & 32768) != 0;
        return 4;
    }

    public j() {
    }

    public j(String str) {
        this.g = jxl.biff.i.f(str);
        this.h = jxl.biff.i.i(str);
        this.f11798e = jxl.biff.i.j(str);
        this.f11799f = jxl.biff.i.k(str);
    }
}
