package jxl.write.biff;

/* JADX INFO: compiled from: HeaderRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class j0 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f12075d;

    public j0(String str) {
        super(jxl.biff.i0.N);
        this.f12075d = str;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        String str = this.f12075d;
        if (str == null || str.length() == 0) {
            byte[] bArr = new byte[0];
            this.f12074c = bArr;
            return bArr;
        }
        this.f12074c = new byte[(this.f12075d.length() * 2) + 3];
        jxl.biff.d0.f(this.f12075d.length(), this.f12074c, 0);
        byte[] bArr2 = this.f12074c;
        bArr2[2] = 1;
        jxl.biff.h0.e(this.f12075d, bArr2, 3);
        return this.f12074c;
    }
}
