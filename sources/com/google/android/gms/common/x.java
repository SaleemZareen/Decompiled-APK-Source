package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class x extends w {
    private final byte[] g;

    x(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.g = bArr;
    }

    @Override // com.google.android.gms.common.w
    final byte[] A2() {
        return this.g;
    }
}
