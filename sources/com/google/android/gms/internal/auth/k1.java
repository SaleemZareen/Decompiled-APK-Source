package com.google.android.gms.internal.auth;

import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
class k1 extends j1 {
    protected final byte[] h;

    k1(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.h = bArr;
    }

    @Override // com.google.android.gms.internal.auth.l1
    public byte b(int i) {
        return this.h[i];
    }

    @Override // com.google.android.gms.internal.auth.l1
    byte c(int i) {
        return this.h[i];
    }

    @Override // com.google.android.gms.internal.auth.l1
    public int d() {
        return this.h.length;
    }

    @Override // com.google.android.gms.internal.auth.l1
    protected final int e(int i, int i2, int i3) {
        return f2.d(i, this.h, 0, i3);
    }

    @Override // com.google.android.gms.internal.auth.l1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l1) || d() != ((l1) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return obj.equals(this);
        }
        k1 k1Var = (k1) obj;
        int iO = o();
        int iO2 = k1Var.o();
        if (iO != 0 && iO2 != 0 && iO != iO2) {
            return false;
        }
        int iD = d();
        if (iD > k1Var.d()) {
            throw new IllegalArgumentException("Length too large: " + iD + d());
        }
        if (iD > k1Var.d()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iD + ", " + k1Var.d());
        }
        if (!(k1Var instanceof k1)) {
            return k1Var.f(0, iD).equals(f(0, iD));
        }
        byte[] bArr = this.h;
        byte[] bArr2 = k1Var.h;
        k1Var.w();
        int i = 0;
        int i2 = 0;
        while (i < iD) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.l1
    public final l1 f(int i, int i2) {
        int iN = l1.n(0, i2, d());
        return iN == 0 ? l1.g : new g1(this.h, 0, iN);
    }

    @Override // com.google.android.gms.internal.auth.l1
    protected final String j(Charset charset) {
        return new String(this.h, 0, d(), charset);
    }

    @Override // com.google.android.gms.internal.auth.l1
    public final boolean l() {
        return r4.d(this.h, 0, d());
    }

    protected int w() {
        return 0;
    }
}
