package com.google.android.gms.internal.vision;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class a1 implements c1 {
    private a1() {
    }

    @Override // com.google.android.gms.internal.vision.c1
    public final byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    /* synthetic */ a1(w0 w0Var) {
        this();
    }
}
