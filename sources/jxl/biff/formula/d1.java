package jxl.biff.formula;

/* JADX INFO: compiled from: StringValue.java */
/* JADX INFO: loaded from: classes2.dex */
class d1 extends n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f11777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private jxl.j f11778f;

    static {
        jxl.common.b.a(d1.class);
    }

    public d1(jxl.j jVar) {
        this.f11778f = jVar;
    }

    @Override // jxl.biff.formula.r0
    byte[] a() {
        byte[] bArr = new byte[(this.f11777e.length() * 2) + 3];
        bArr[0] = g1.f11787f.a();
        bArr[1] = (byte) this.f11777e.length();
        bArr[2] = 1;
        jxl.biff.h0.e(this.f11777e, bArr, 3);
        return bArr;
    }

    @Override // jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append("\"");
        stringBuffer.append(this.f11777e);
        stringBuffer.append("\"");
    }

    public int j(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        if ((bArr[i + 1] & 1) == 0) {
            this.f11777e = jxl.biff.h0.d(bArr, i2, i + 2, this.f11778f);
        } else {
            this.f11777e = jxl.biff.h0.g(bArr, i2, i + 2);
            i2 *= 2;
        }
        return i2 + 2;
    }

    public d1(String str) {
        this.f11777e = str;
    }
}
