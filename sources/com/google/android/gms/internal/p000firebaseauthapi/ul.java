package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ul extends zl {
    private final int j;

    ul(byte[] bArr, int i, int i2) {
        super(bArr);
        bm.D(0, i2, bArr.length);
        this.j = i2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.zl
    protected final int E() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.zl, com.google.android.gms.internal.p000firebaseauthapi.bm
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

    @Override // com.google.android.gms.internal.p000firebaseauthapi.zl, com.google.android.gms.internal.p000firebaseauthapi.bm
    final byte c(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.zl, com.google.android.gms.internal.p000firebaseauthapi.bm
    public final int d() {
        return this.j;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.zl, com.google.android.gms.internal.p000firebaseauthapi.bm
    protected final void e(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.i, 0, bArr, 0, i3);
    }
}
