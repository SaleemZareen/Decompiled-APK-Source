package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class h3 extends g3 {
    protected final byte[] h;

    h3(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.h = bArr;
    }

    @Override // com.google.android.gms.internal.drive.a3
    protected final int b(int i, int i2, int i3) {
        return b4.c(i, this.h, x(), i3);
    }

    @Override // com.google.android.gms.internal.drive.a3
    public final a3 c(int i, int i2) {
        int iF = a3.f(0, i2, size());
        return iF == 0 ? a3.g : new d3(this.h, x(), iF);
    }

    @Override // com.google.android.gms.internal.drive.a3
    protected final String d(Charset charset) {
        return new String(this.h, x(), size(), charset);
    }

    @Override // com.google.android.gms.internal.drive.a3
    final void e(z2 z2Var) throws IOException {
        z2Var.a(this.h, x(), size());
    }

    @Override // com.google.android.gms.internal.drive.a3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a3) || size() != ((a3) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return obj.equals(this);
        }
        h3 h3Var = (h3) obj;
        int iN = n();
        int iN2 = h3Var.n();
        if (iN == 0 || iN2 == 0 || iN == iN2) {
            return w(h3Var, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.a3
    public final boolean l() {
        int iX = x();
        return q6.h(this.h, iX, size() + iX);
    }

    @Override // com.google.android.gms.internal.drive.a3
    public byte q(int i) {
        return this.h[i];
    }

    @Override // com.google.android.gms.internal.drive.a3
    byte r(int i) {
        return this.h[i];
    }

    @Override // com.google.android.gms.internal.drive.a3
    public int size() {
        return this.h.length;
    }

    @Override // com.google.android.gms.internal.drive.g3
    final boolean w(a3 a3Var, int i, int i2) {
        if (i2 > a3Var.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > a3Var.size()) {
            int size2 = a3Var.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(a3Var instanceof h3)) {
            return a3Var.c(0, i2).equals(c(0, i2));
        }
        h3 h3Var = (h3) a3Var;
        byte[] bArr = this.h;
        byte[] bArr2 = h3Var.h;
        int iX = x() + i2;
        int iX2 = x();
        int iX3 = h3Var.x();
        while (iX2 < iX) {
            if (bArr[iX2] != bArr2[iX3]) {
                return false;
            }
            iX2++;
            iX3++;
        }
        return true;
    }

    protected int x() {
        return 0;
    }
}
