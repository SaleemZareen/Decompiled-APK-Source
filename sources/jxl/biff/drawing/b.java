package jxl.biff.drawing;

import java.io.IOException;

/* JADX INFO: compiled from: BlipStoreEntry.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f11658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f11659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11661f;
    private boolean g;

    static {
        jxl.common.b.a(b.class);
    }

    public b(u uVar) {
        super(uVar);
        this.f11658c = c.a(d());
        this.g = false;
        byte[] bArrA = a();
        this.f11661f = jxl.biff.d0.d(bArrA[24], bArrA[25], bArrA[26], bArrA[27]);
    }

    @Override // jxl.biff.drawing.r, jxl.biff.drawing.t
    public byte[] b() {
        if (this.g) {
            this.f11659d[0] = (byte) this.f11658c.b();
            this.f11659d[1] = (byte) this.f11658c.b();
            jxl.biff.d0.a(this.f11660e + 8 + 17, this.f11659d, 20);
            jxl.biff.d0.a(this.f11661f, this.f11659d, 24);
            jxl.biff.d0.a(0, this.f11659d, 28);
            byte[] bArr = this.f11659d;
            bArr[32] = 0;
            bArr[33] = 0;
            bArr[34] = 126;
            bArr[35] = 1;
            bArr[36] = 0;
            bArr[37] = 110;
            jxl.biff.d0.f(61470, bArr, 38);
            jxl.biff.d0.a(this.f11660e + 17, this.f11659d, 40);
        } else {
            this.f11659d = a();
        }
        return j(this.f11659d);
    }

    byte[] m() {
        byte[] bArrA = a();
        int length = bArrA.length - 61;
        byte[] bArr = new byte[length];
        System.arraycopy(bArrA, 61, bArr, 0, length);
        return bArr;
    }

    public b(n nVar) throws IOException {
        super(v.j);
        this.f11658c = c.f11672d;
        l(2);
        k(this.f11658c.b());
        byte[] bArrK = nVar.k();
        int length = bArrK.length;
        this.f11660e = length;
        byte[] bArr = new byte[length + 61];
        this.f11659d = bArr;
        System.arraycopy(bArrK, 0, bArr, 61, length);
        this.f11661f = nVar.o();
        this.g = true;
    }
}
