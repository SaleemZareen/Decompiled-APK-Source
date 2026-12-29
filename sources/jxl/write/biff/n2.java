package jxl.write.biff;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Window2Record.java */
/* JADX INFO: loaded from: classes2.dex */
class n2 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12111c;

    public n2(jxl.h hVar) {
        super(jxl.biff.i0.b0);
        int i = (hVar.J() ? 2 : 0) | 4 | 0;
        int i2 = (hVar.h() ? i | 16 : i) | 32 | 128;
        i2 = (hVar.p() == 0 && hVar.L() == 0) ? i2 : i2 | 8 | 256;
        i2 = hVar.R() ? i2 | 1536 : i2;
        i2 = hVar.v() ? i2 | RecyclerView.l.FLAG_MOVED : i2;
        byte[] bArr = new byte[18];
        this.f12111c = bArr;
        jxl.biff.d0.f(i2, bArr, 0);
        jxl.biff.d0.f(64, this.f12111c, 6);
        jxl.biff.d0.f(hVar.u(), this.f12111c, 10);
        jxl.biff.d0.f(hVar.s(), this.f12111c, 12);
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12111c;
    }
}
