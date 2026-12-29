package jxl.biff.drawing;

import jxl.biff.l0;

/* JADX INFO: compiled from: NoteRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class z extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11758f;

    static {
        jxl.common.b.a(z.class);
    }

    public z(int i, int i2, int i3) {
        super(jxl.biff.i0.k);
        this.f11756d = i2;
        this.f11757e = i;
        this.f11758f = i3;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = this.f11755c;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[12];
        this.f11755c = bArr2;
        jxl.biff.d0.f(this.f11756d, bArr2, 0);
        jxl.biff.d0.f(this.f11757e, this.f11755c, 2);
        jxl.biff.d0.f(this.f11758f, this.f11755c, 6);
        jxl.biff.d0.f(0, this.f11755c, 8);
        return this.f11755c;
    }
}
