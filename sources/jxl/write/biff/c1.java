package jxl.write.biff;

import java.text.DecimalFormat;
import java.text.NumberFormat;

/* JADX INFO: compiled from: NumberRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c1 extends j {
    private static DecimalFormat n = new DecimalFormat("#.###");
    private double l;
    private NumberFormat m;

    public double H() {
        return this.l;
    }

    @Override // jxl.a
    public jxl.d c() {
        return jxl.d.f11928d;
    }

    @Override // jxl.a
    public String j() {
        if (this.m == null) {
            NumberFormat numberFormatG = ((jxl.biff.n0) p()).G();
            this.m = numberFormatG;
            if (numberFormatG == null) {
                this.m = n;
            }
        }
        return this.m.format(this.l);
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
