package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class a5 extends e5 {
    private final int j;

    a5(byte[] bArr, int i, int i2) {
        super(bArr);
        g5.w(0, i2, bArr.length);
        this.j = i2;
    }

    @Override // com.google.android.gms.internal.measurement.e5, com.google.android.gms.internal.measurement.g5
    public final byte b(int i) {
        int i2 = this.j;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.i[i];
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
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.e5, com.google.android.gms.internal.measurement.g5
    final byte c(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.measurement.e5, com.google.android.gms.internal.measurement.g5
    public final int d() {
        return this.j;
    }

    @Override // com.google.android.gms.internal.measurement.e5
    protected final int x() {
        return 0;
    }
}
