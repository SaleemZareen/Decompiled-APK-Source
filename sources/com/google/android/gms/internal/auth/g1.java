package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class g1 extends k1 {
    private final int i;

    g1(byte[] bArr, int i, int i2) {
        super(bArr);
        l1.n(0, i2, bArr.length);
        this.i = i2;
    }

    @Override // com.google.android.gms.internal.auth.k1, com.google.android.gms.internal.auth.l1
    public final byte b(int i) {
        int i2 = this.i;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.h[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.auth.k1, com.google.android.gms.internal.auth.l1
    final byte c(int i) {
        return this.h[i];
    }

    @Override // com.google.android.gms.internal.auth.k1, com.google.android.gms.internal.auth.l1
    public final int d() {
        return this.i;
    }

    @Override // com.google.android.gms.internal.auth.k1
    protected final int w() {
        return 0;
    }
}
