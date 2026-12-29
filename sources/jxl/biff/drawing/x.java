package jxl.biff.drawing;

import jxl.biff.l0;

/* JADX INFO: compiled from: MsoDrawingGroupRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class x extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11752c;

    x(byte[] bArr) {
        super(jxl.biff.i0.y0);
        this.f11752c = bArr;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f11752c;
    }
}
