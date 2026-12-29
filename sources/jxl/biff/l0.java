package jxl.biff;

/* JADX INFO: compiled from: WritableRecordData.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l0 extends f0 implements h {
    static {
        jxl.common.b.a(l0.class);
    }

    protected l0(i0 i0Var) {
        super(i0Var);
    }

    private byte[] z(byte[] bArr) {
        int length = ((bArr.length - 8224) / 8224) + 1;
        byte[] bArr2 = new byte[bArr.length + (length * 4)];
        System.arraycopy(bArr, 0, bArr2, 0, 8224);
        int i = 8224;
        int i2 = 8224;
        for (int i3 = 0; i3 < length; i3++) {
            int iMin = Math.min(bArr.length - i, 8224);
            d0.f(i0.r.f11859a, bArr2, i2);
            d0.f(iMin, bArr2, i2 + 2);
            System.arraycopy(bArr, i, bArr2, i2 + 4, iMin);
            i += iMin;
            i2 += iMin + 4;
        }
        return bArr2;
    }

    @Override // jxl.biff.h
    public final byte[] b() {
        byte[] bArrY = y();
        int length = bArrY.length;
        if (bArrY.length > 8224) {
            bArrY = z(bArrY);
            length = 8224;
        }
        byte[] bArr = new byte[bArrY.length + 4];
        System.arraycopy(bArrY, 0, bArr, 4, bArrY.length);
        d0.f(w(), bArr, 0);
        d0.f(length, bArr, 2);
        return bArr;
    }

    protected abstract byte[] y();
}
