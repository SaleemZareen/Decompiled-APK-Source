package jxl.biff.drawing;

import jxl.biff.l0;

/* JADX INFO: compiled from: MsoDrawingRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class y extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f11754d;

    static {
        jxl.common.b.a(y.class);
    }

    public y(byte[] bArr) {
        super(jxl.biff.i0.x0);
        this.f11754d = bArr;
        this.f11753c = false;
    }

    public boolean A() {
        return this.f11753c;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f11754d;
    }
}
