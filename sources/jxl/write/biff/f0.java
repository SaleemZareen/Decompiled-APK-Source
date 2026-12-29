package jxl.write.biff;

/* JADX INFO: compiled from: FooterRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class f0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f12048d;

    public f0(String str) {
        super(jxl.biff.i0.O);
        this.f12048d = str;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        String str = this.f12048d;
        if (str == null || str.length() == 0) {
            byte[] bArr = new byte[0];
            this.f12047c = bArr;
            return bArr;
        }
        this.f12047c = new byte[(this.f12048d.length() * 2) + 3];
        jxl.biff.d0.f(this.f12048d.length(), this.f12047c, 0);
        byte[] bArr2 = this.f12047c;
        bArr2[2] = 1;
        jxl.biff.h0.e(this.f12048d, bArr2, 3);
        return this.f12047c;
    }
}
