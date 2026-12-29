package jxl.write.biff;

/* JADX INFO: compiled from: CountryRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class o extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12113d;

    public o(jxl.biff.n nVar, jxl.biff.n nVar2) {
        super(jxl.biff.i0.I);
        this.f12112c = nVar.c();
        this.f12113d = nVar2.c();
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[4];
        jxl.biff.d0.f(this.f12112c, bArr, 0);
        jxl.biff.d0.f(this.f12113d, bArr, 2);
        return bArr;
    }
}
