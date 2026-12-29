package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
class h0 extends g0 {
    protected final byte[] i;

    h0(byte[] bArr) {
        this.i = bArr;
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    protected final int b(int i, int i2, int i3) {
        return g1.c(i, this.i, x(), i3);
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    public final a0 c(int i, int i2) {
        int iL = a0.l(0, i2, size());
        return iL == 0 ? a0.g : new d0(this.i, x(), iL);
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    protected final String d(Charset charset) {
        return new String(this.i, x(), size(), charset);
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    final void e(z zVar) throws IOException {
        zVar.a(this.i, x(), size());
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0) || size() != ((a0) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return obj.equals(this);
        }
        h0 h0Var = (h0) obj;
        int iJ = j();
        int iJ2 = h0Var.j();
        if (iJ == 0 || iJ2 == 0 || iJ == iJ2) {
            return w(h0Var, 0, size());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    public final boolean f() {
        int iX = x();
        return a4.i(this.i, iX, size() + iX);
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    public byte q(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.clearcut.a0
    public int size() {
        return this.i.length;
    }

    @Override // com.google.android.gms.internal.clearcut.g0
    final boolean w(a0 a0Var, int i, int i2) {
        if (i2 > a0Var.size()) {
            int size = size();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > a0Var.size()) {
            int size2 = a0Var.size();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(a0Var instanceof h0)) {
            return a0Var.c(0, i2).equals(c(0, i2));
        }
        h0 h0Var = (h0) a0Var;
        byte[] bArr = this.i;
        byte[] bArr2 = h0Var.i;
        int iX = x() + i2;
        int iX2 = x();
        int iX3 = h0Var.x();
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
