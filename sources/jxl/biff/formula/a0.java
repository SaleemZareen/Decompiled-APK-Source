package jxl.biff.formula;

/* JADX INFO: compiled from: IntegerValue.java */
/* JADX INFO: loaded from: classes2.dex */
class a0 extends l0 {
    private static jxl.common.b g = jxl.common.b.a(a0.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f11769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11770f;

    public a0() {
        this.f11770f = false;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = {g1.i.a(), 0, 0};
        jxl.biff.d0.f((int) this.f11769e, bArr, 1);
        return bArr;
    }

    @Override // jxl.biff.formula.l0
    public double j() {
        return this.f11769e;
    }

    boolean k() {
        return this.f11770f;
    }

    public int l(byte[] bArr, int i) {
        this.f11769e = jxl.biff.d0.c(bArr[i], bArr[i + 1]);
        return 2;
    }

    public a0(String str) {
        try {
            this.f11769e = Integer.parseInt(str);
        } catch (NumberFormatException e2) {
            g.f(e2, e2);
            this.f11769e = 0.0d;
        }
        double d2 = this.f11769e;
        this.f11770f = d2 != ((double) ((short) ((int) d2)));
    }
}
