package jxl.write.biff;

/* JADX INFO: compiled from: SetupRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class y1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f12181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f12182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jxl.k.i f12183f;
    private jxl.k.h g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;

    public y1(jxl.h hVar) {
        super(jxl.biff.i0.R);
        jxl.common.b.a(y1.class);
        this.f12183f = hVar.t();
        this.g = hVar.w();
        this.f12181d = hVar.o();
        this.f12182e = hVar.m();
        this.h = hVar.y().a();
        this.m = hVar.q();
        this.n = hVar.M();
        this.k = hVar.k();
        this.l = hVar.i();
        this.j = hVar.x();
        this.i = hVar.I();
        this.o = hVar.c();
        this.p = true;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[34];
        this.f12180c = bArr;
        jxl.biff.d0.f(this.h, bArr, 0);
        jxl.biff.d0.f(this.i, this.f12180c, 2);
        jxl.biff.d0.f(this.j, this.f12180c, 4);
        jxl.biff.d0.f(this.k, this.f12180c, 6);
        jxl.biff.d0.f(this.l, this.f12180c, 8);
        int i = this.g == jxl.k.h.f11966a ? 1 : 0;
        if (this.f12183f == jxl.k.i.f11967a) {
            i |= 2;
        }
        if (this.j != 0) {
            i |= 128;
        }
        if (!this.p) {
            i |= 4;
        }
        jxl.biff.d0.f(i, this.f12180c, 10);
        jxl.biff.d0.f(this.m, this.f12180c, 12);
        jxl.biff.d0.f(this.n, this.f12180c, 14);
        jxl.biff.u.a(this.f12181d, this.f12180c, 16);
        jxl.biff.u.a(this.f12182e, this.f12180c, 24);
        jxl.biff.d0.f(this.o, this.f12180c, 32);
        return this.f12180c;
    }
}
