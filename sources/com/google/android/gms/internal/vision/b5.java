package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
abstract class b5 {
    b5() {
    }

    abstract int a(int i, byte[] bArr, int i2, int i3);

    abstract int b(CharSequence charSequence, byte[] bArr, int i, int i2);

    final boolean c(byte[] bArr, int i, int i2) {
        return a(0, bArr, i, i2) == 0;
    }

    abstract String d(byte[] bArr, int i, int i2) throws zzjk;
}
