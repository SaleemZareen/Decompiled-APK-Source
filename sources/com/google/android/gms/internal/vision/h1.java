package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
class h1 extends e1 {
    protected final byte[] i;

    h1(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.i = bArr;
    }

    @Override // com.google.android.gms.internal.vision.x0
    public byte b(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.vision.x0
    public int c() {
        return this.i.length;
    }

    @Override // com.google.android.gms.internal.vision.x0
    protected final int d(int i, int i2, int i3) {
        return g2.a(i, this.i, z(), i3);
    }

    @Override // com.google.android.gms.internal.vision.x0
    public final x0 e(int i, int i2) {
        int iQ = x0.q(0, i2, c());
        return iQ == 0 ? x0.g : new z0(this.i, z(), iQ);
    }

    @Override // com.google.android.gms.internal.vision.x0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x0) || c() != ((x0) obj).c()) {
            return false;
        }
        if (c() == 0) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return obj.equals(this);
        }
        h1 h1Var = (h1) obj;
        int iW = w();
        int iW2 = h1Var.w();
        if (iW == 0 || iW2 == 0 || iW == iW2) {
            return x(h1Var, 0, c());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.x0
    protected final String l(Charset charset) {
        return new String(this.i, z(), c(), charset);
    }

    @Override // com.google.android.gms.internal.vision.x0
    final void n(u0 u0Var) throws IOException {
        u0Var.a(this.i, z(), c());
    }

    @Override // com.google.android.gms.internal.vision.x0
    byte o(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.vision.e1
    final boolean x(x0 x0Var, int i, int i2) {
        if (i2 > x0Var.c()) {
            int iC = c();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(iC);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i2 > x0Var.c()) {
            int iC2 = x0Var.c();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i2);
            sb2.append(", ");
            sb2.append(iC2);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(x0Var instanceof h1)) {
            return x0Var.e(0, i2).equals(e(0, i2));
        }
        h1 h1Var = (h1) x0Var;
        byte[] bArr = this.i;
        byte[] bArr2 = h1Var.i;
        int iZ = z() + i2;
        int iZ2 = z();
        int iZ3 = h1Var.z();
        while (iZ2 < iZ) {
            if (bArr[iZ2] != bArr2[iZ3]) {
                return false;
            }
            iZ2++;
            iZ3++;
        }
        return true;
    }

    protected int z() {
        return 0;
    }

    @Override // com.google.android.gms.internal.vision.x0
    public final boolean zzc() {
        int iZ = z();
        return a5.g(this.i, iZ, c() + iZ);
    }
}
