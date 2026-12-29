package jxl.write.biff;

/* JADX INFO: compiled from: BoundsheetRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f12046f;

    public f(String str) {
        super(jxl.biff.i0.f11857e);
        this.f12045e = str;
        this.f12043c = false;
        this.f12044d = false;
    }

    void A() {
        this.f12044d = true;
    }

    void B() {
        this.f12043c = true;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[(this.f12045e.length() * 2) + 8];
        this.f12046f = bArr;
        if (this.f12044d) {
            bArr[5] = 2;
        } else {
            bArr[5] = 0;
        }
        if (this.f12043c) {
            bArr[4] = 1;
            bArr[5] = 0;
        }
        bArr[6] = (byte) this.f12045e.length();
        byte[] bArr2 = this.f12046f;
        bArr2[7] = 1;
        jxl.biff.h0.e(this.f12045e, bArr2, 8);
        return this.f12046f;
    }
}
