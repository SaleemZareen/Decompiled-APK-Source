package jxl.write.biff;

/* JADX INFO: compiled from: SelectionRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class x1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f12174f = new a(0);
    public static final a g = new a(1);
    public static final a h = new a(2);
    public static final a i = new a(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f12175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12177e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SelectionRecord.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12178a;

        a(int i) {
            this.f12178a = i;
        }
    }

    public x1(a aVar, int i2, int i3) {
        super(jxl.biff.i0.v0);
        this.f12176d = i2;
        this.f12177e = i3;
        this.f12175c = aVar;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = new byte[15];
        bArr[0] = (byte) this.f12175c.f12178a;
        jxl.biff.d0.f(this.f12177e, bArr, 1);
        jxl.biff.d0.f(this.f12176d, bArr, 3);
        bArr[7] = 1;
        jxl.biff.d0.f(this.f12177e, bArr, 9);
        jxl.biff.d0.f(this.f12177e, bArr, 11);
        int i2 = this.f12176d;
        bArr[13] = (byte) i2;
        bArr[14] = (byte) i2;
        return bArr;
    }
}
