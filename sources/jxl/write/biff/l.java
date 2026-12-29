package jxl.write.biff;

/* JADX INFO: compiled from: CodepageRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class l extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12085c;

    public l() {
        super(jxl.biff.i0.F);
        this.f12085c = new byte[]{-28, 4};
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12085c;
    }
}
