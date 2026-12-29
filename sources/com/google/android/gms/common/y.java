package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class y extends w {
    private static final WeakReference h = new WeakReference(null);
    private WeakReference g;

    y(byte[] bArr) {
        super(bArr);
        this.g = h;
    }

    @Override // com.google.android.gms.common.w
    final byte[] A2() {
        byte[] bArrB2;
        synchronized (this) {
            bArrB2 = (byte[]) this.g.get();
            if (bArrB2 == null) {
                bArrB2 = B2();
                this.g = new WeakReference(bArrB2);
            }
        }
        return bArrB2;
    }

    protected abstract byte[] B2();
}
