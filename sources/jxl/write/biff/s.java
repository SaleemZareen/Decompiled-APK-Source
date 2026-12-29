package jxl.write.biff;

import java.util.Date;

/* JADX INFO: compiled from: DateRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s extends j {
    static final jxl.write.i n;
    private double l;
    private Date m;

    static {
        jxl.common.b.a(s.class);
        n = new jxl.write.i(jxl.write.c.f12192b);
    }

    @Override // jxl.a
    public jxl.d c() {
        return jxl.d.f11930f;
    }

    @Override // jxl.a
    public String j() {
        return this.m.toString();
    }

    @Override // jxl.write.biff.j, jxl.biff.l0
    public byte[] y() {
        byte[] bArrY = super.y();
        byte[] bArr = new byte[bArrY.length + 8];
        System.arraycopy(bArrY, 0, bArr, 0, bArrY.length);
        jxl.biff.u.a(this.l, bArr, bArrY.length);
        return bArr;
    }
}
