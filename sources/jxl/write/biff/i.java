package jxl.write.biff;

/* JADX INFO: compiled from: CalcModeRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class i extends jxl.biff.l0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static a f12058d = new a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static a f12059e = new a(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f12060c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CalcModeRecord.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12061a;

        public a(int i) {
            this.f12061a = i;
        }
    }

    public i(a aVar) {
        super(jxl.biff.i0.j0);
        this.f12060c = aVar;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[2];
        jxl.biff.d0.f(this.f12060c.f12061a, bArr, 0);
        return bArr;
    }
}
