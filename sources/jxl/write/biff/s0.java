package jxl.write.biff;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: LabelRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s0 extends j {
    private String l;
    private z1 m;
    private int n;

    static {
        jxl.common.b.a(s0.class);
    }

    protected s0(int i, int i2, String str) {
        super(jxl.biff.i0.s, i, i2);
        this.l = str;
        if (str == null) {
            this.l = BuildConfig.FLAVOR;
        }
    }

    @Override // jxl.write.biff.j
    void G(jxl.biff.a0 a0Var, z1 z1Var, s2 s2Var) {
        super.G(a0Var, z1Var, s2Var);
        this.m = z1Var;
        int iC = z1Var.c(this.l);
        this.n = iC;
        this.l = this.m.b(iC);
    }

    @Override // jxl.a
    public jxl.d c() {
        return jxl.d.f11927c;
    }

    @Override // jxl.a
    public String j() {
        return this.l;
    }

    @Override // jxl.write.biff.j, jxl.biff.l0
    public byte[] y() {
        byte[] bArrY = super.y();
        byte[] bArr = new byte[bArrY.length + 4];
        System.arraycopy(bArrY, 0, bArr, 0, bArrY.length);
        jxl.biff.d0.a(this.n, bArr, bArrY.length);
        return bArr;
    }
}
