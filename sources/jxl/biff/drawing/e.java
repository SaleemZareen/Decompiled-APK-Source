package jxl.biff.drawing;

/* JADX INFO: compiled from: ClientAnchor.java */
/* JADX INFO: loaded from: classes2.dex */
class e extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f11685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f11686f;
    private double g;
    private double h;

    static {
        jxl.common.b.a(e.class);
    }

    public e(u uVar) {
        super(uVar);
        byte[] bArrA = a();
        this.f11684d = jxl.biff.d0.c(bArrA[0], bArrA[1]);
        double dC = jxl.biff.d0.c(bArrA[2], bArrA[3]);
        double dC2 = jxl.biff.d0.c(bArrA[4], bArrA[5]);
        Double.isNaN(dC2);
        Double.isNaN(dC);
        this.f11685e = dC + (dC2 / 1024.0d);
        double dC3 = jxl.biff.d0.c(bArrA[6], bArrA[7]);
        double dC4 = jxl.biff.d0.c(bArrA[8], bArrA[9]);
        Double.isNaN(dC4);
        Double.isNaN(dC3);
        this.f11686f = dC3 + (dC4 / 256.0d);
        double dC5 = jxl.biff.d0.c(bArrA[10], bArrA[11]);
        double dC6 = jxl.biff.d0.c(bArrA[12], bArrA[13]);
        Double.isNaN(dC6);
        Double.isNaN(dC5);
        this.g = dC5 + (dC6 / 1024.0d);
        double dC7 = jxl.biff.d0.c(bArrA[14], bArrA[15]);
        double dC8 = jxl.biff.d0.c(bArrA[16], bArrA[17]);
        Double.isNaN(dC8);
        Double.isNaN(dC7);
        this.h = dC7 + (dC8 / 256.0d);
    }

    @Override // jxl.biff.drawing.r, jxl.biff.drawing.t
    byte[] b() {
        byte[] bArr = new byte[18];
        this.f11683c = bArr;
        jxl.biff.d0.f(this.f11684d, bArr, 0);
        jxl.biff.d0.f((int) this.f11685e, this.f11683c, 2);
        double d2 = this.f11685e;
        double d3 = (int) d2;
        Double.isNaN(d3);
        jxl.biff.d0.f((int) ((d2 - d3) * 1024.0d), this.f11683c, 4);
        jxl.biff.d0.f((int) this.f11686f, this.f11683c, 6);
        double d4 = this.f11686f;
        double d5 = (int) d4;
        Double.isNaN(d5);
        jxl.biff.d0.f((int) ((d4 - d5) * 256.0d), this.f11683c, 8);
        jxl.biff.d0.f((int) this.g, this.f11683c, 10);
        double d6 = this.g;
        double d7 = (int) d6;
        Double.isNaN(d7);
        jxl.biff.d0.f((int) ((d6 - d7) * 1024.0d), this.f11683c, 12);
        jxl.biff.d0.f((int) this.h, this.f11683c, 14);
        double d8 = this.h;
        double d9 = (int) d8;
        Double.isNaN(d9);
        jxl.biff.d0.f((int) ((d8 - d9) * 256.0d), this.f11683c, 16);
        return j(this.f11683c);
    }

    public e(double d2, double d3, double d4, double d5, int i) {
        super(v.o);
        this.f11685e = d2;
        this.f11686f = d3;
        this.g = d4;
        this.h = d5;
        this.f11684d = i;
    }
}
