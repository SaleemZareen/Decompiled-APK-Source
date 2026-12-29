package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
abstract class u8 {
    u8() {
    }

    final boolean a(byte[] bArr, int i, int i2) {
        return b(0, bArr, i, i2) == 0;
    }

    abstract int b(int i, byte[] bArr, int i2, int i3);

    abstract String c(byte[] bArr, int i, int i2) throws zzic;

    abstract int d(CharSequence charSequence, byte[] bArr, int i, int i2);
}
