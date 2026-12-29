package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
class e5 extends d5 {
    protected final byte[] i;

    e5(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.i = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.g5
    public byte b(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.measurement.g5
    byte c(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.measurement.g5
    public int d() {
        return this.i.length;
    }

    @Override // com.google.android.gms.internal.measurement.g5
    public final g5 e(int i, int i2) {
        int iW = g5.w(0, i2, d());
        return iW == 0 ? g5.g : new a5(this.i, 0, iW);
    }

    @Override // com.google.android.gms.internal.measurement.g5
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g5) || d() != ((g5) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof e5)) {
            return obj.equals(this);
        }
        e5 e5Var = (e5) obj;
        int iT = t();
        int iT2 = e5Var.t();
        if (iT != 0 && iT2 != 0 && iT != iT2) {
            return false;
        }
        int iD = d();
        if (iD > e5Var.d()) {
            int iD2 = d();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iD);
            sb.append(iD2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iD > e5Var.d()) {
            int iD3 = e5Var.d();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iD);
            sb2.append(", ");
            sb2.append(iD3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(e5Var instanceof e5)) {
            return e5Var.e(0, iD).equals(e(0, iD));
        }
        byte[] bArr = this.i;
        byte[] bArr2 = e5Var.i;
        e5Var.x();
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

    @Override // com.google.android.gms.internal.measurement.g5
    final void f(w4 w4Var) throws IOException {
        ((l5) w4Var).E(this.i, 0, d());
    }

    @Override // com.google.android.gms.internal.measurement.g5
    protected final String j(Charset charset) {
        return new String(this.i, 0, d(), charset);
    }

    @Override // com.google.android.gms.internal.measurement.g5
    public final boolean l() {
        return y8.b(this.i, 0, d());
    }

    @Override // com.google.android.gms.internal.measurement.g5
    protected final int n(int i, int i2, int i3) {
        return n6.h(i, this.i, 0, i3);
    }

    protected int x() {
        return 0;
    }
}
