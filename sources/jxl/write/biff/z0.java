package jxl.write.biff;

import java.util.List;

/* JADX INFO: compiled from: MulRKRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class z0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f12187f;
    private int[] g;

    public z0(List list) {
        super(jxl.biff.i0.m);
        this.f12184c = ((jxl.write.e) list.get(0)).s();
        int iU = ((jxl.write.e) list.get(0)).u();
        this.f12185d = iU;
        this.f12186e = (iU + list.size()) - 1;
        this.f12187f = new int[list.size()];
        this.g = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.f12187f[i] = (int) ((jxl.write.e) list.get(i)).H();
            this.g[i] = ((j) list.get(i)).C();
        }
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[(this.f12187f.length * 6) + 6];
        jxl.biff.d0.f(this.f12184c, bArr, 0);
        jxl.biff.d0.f(this.f12185d, bArr, 2);
        int i = 4;
        for (int i2 = 0; i2 < this.f12187f.length; i2++) {
            jxl.biff.d0.f(this.g[i2], bArr, i);
            jxl.biff.d0.a((this.f12187f[i2] << 2) | 2, bArr, i + 2);
            i += 6;
        }
        jxl.biff.d0.f(this.f12186e, bArr, i);
        return bArr;
    }
}
