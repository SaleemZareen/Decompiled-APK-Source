package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class d3 extends h3 {
    private final int i;
    private final int j;

    d3(byte[] bArr, int i, int i2) {
        super(bArr);
        a3.f(i, i + i2, bArr.length);
        this.i = i;
        this.j = i2;
    }

    @Override // com.google.android.gms.internal.drive.h3, com.google.android.gms.internal.drive.a3
    public final byte q(int i) {
        int size = size();
        if (((size - (i + 1)) | i) >= 0) {
            return this.h[this.i + i];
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
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.drive.h3, com.google.android.gms.internal.drive.a3
    final byte r(int i) {
        return this.h[this.i + i];
    }

    @Override // com.google.android.gms.internal.drive.h3, com.google.android.gms.internal.drive.a3
    public final int size() {
        return this.j;
    }

    @Override // com.google.android.gms.internal.drive.h3
    protected final int x() {
        return this.i;
    }
}
