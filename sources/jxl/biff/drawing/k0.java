package jxl.biff.drawing;

import jxl.biff.l0;

/* JADX INFO: compiled from: TextObjectRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11715d;

    static {
        jxl.common.b.a(k0.class);
    }

    k0(String str) {
        super(jxl.biff.i0.l);
        this.f11715d = str.length();
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = this.f11714c;
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[18];
        this.f11714c = bArr2;
        jxl.biff.d0.f(530, bArr2, 0);
        jxl.biff.d0.f(this.f11715d, this.f11714c, 10);
        jxl.biff.d0.f(16, this.f11714c, 12);
        return this.f11714c;
    }
}
