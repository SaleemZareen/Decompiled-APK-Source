package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class z0 extends h1 {
    private final int j;
    private final int k;

    z0(byte[] bArr, int i, int i2) {
        super(bArr);
        x0.q(i, i + i2, bArr.length);
        this.j = i;
        this.k = i2;
    }

    @Override // com.google.android.gms.internal.vision.h1, com.google.android.gms.internal.vision.x0
    public final byte b(int i) {
        int iC = c();
        if (((iC - (i + 1)) | i) >= 0) {
            return this.i[this.j + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(iC);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.vision.h1, com.google.android.gms.internal.vision.x0
    public final int c() {
        return this.k;
    }

    @Override // com.google.android.gms.internal.vision.h1, com.google.android.gms.internal.vision.x0
    final byte o(int i) {
        return this.i[this.j + i];
    }

    @Override // com.google.android.gms.internal.vision.h1
    protected final int z() {
        return this.j;
    }
}
