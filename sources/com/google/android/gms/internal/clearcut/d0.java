package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class d0 extends h0 {
    private final int j;
    private final int k;

    d0(byte[] bArr, int i, int i2) {
        super(bArr);
        a0.l(i, i + i2, bArr.length);
        this.j = i;
        this.k = i2;
    }

    @Override // com.google.android.gms.internal.clearcut.h0, com.google.android.gms.internal.clearcut.a0
    public final byte q(int i) {
        int size = size();
        if (((size - (i + 1)) | i) >= 0) {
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
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.clearcut.h0, com.google.android.gms.internal.clearcut.a0
    public final int size() {
        return this.k;
    }

    @Override // com.google.android.gms.internal.clearcut.h0
    protected final int x() {
        return this.j;
    }
}
