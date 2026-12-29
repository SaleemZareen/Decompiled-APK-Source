package com.google.android.gms.internal.clearcut;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class c0 implements e0 {
    private c0() {
    }

    /* synthetic */ c0(b0 b0Var) {
        this();
    }

    @Override // com.google.android.gms.internal.clearcut.e0
    public final byte[] a(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
