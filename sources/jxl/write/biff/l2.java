package jxl.write.biff;

/* JADX INFO: compiled from: Weird1Record.java */
/* JADX INFO: loaded from: classes2.dex */
class l2 extends jxl.biff.l0 {
    public l2() {
        super(jxl.biff.i0.G0);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[6];
        bArr[2] = 55;
        return bArr;
    }
}
