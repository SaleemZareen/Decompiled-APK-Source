package jxl.biff.formula;

/* JADX INFO: compiled from: DoubleValue.java */
/* JADX INFO: loaded from: classes2.dex */
class q extends l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static jxl.common.b f11810f = jxl.common.b.a(q.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f11811e;

    public q() {
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[9];
        bArr[0] = g1.j.a();
        jxl.biff.u.a(this.f11811e, bArr, 1);
        return bArr;
    }

    @Override // jxl.biff.formula.l0
    public double j() {
        return this.f11811e;
    }

    public int k(byte[] bArr, int i) {
        this.f11811e = jxl.biff.u.b(bArr, i);
        return 8;
    }

    q(double d2) {
        this.f11811e = d2;
    }

    public q(String str) {
        try {
            this.f11811e = Double.parseDouble(str);
        } catch (NumberFormatException e2) {
            f11810f.f(e2, e2);
            this.f11811e = 0.0d;
        }
    }
}
