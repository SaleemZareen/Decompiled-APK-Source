package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
class zl extends yl {
    protected final byte[] i;

    zl(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.i = bArr;
    }

    protected int E() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    public byte b(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    byte c(int i) {
        return this.i[i];
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    public int d() {
        return this.i.length;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    protected void e(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.i, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bm) || d() != ((bm) obj).d()) {
            return false;
        }
        if (d() == 0) {
            return true;
        }
        if (!(obj instanceof zl)) {
            return obj.equals(this);
        }
        zl zlVar = (zl) obj;
        int iC = C();
        int iC2 = zlVar.C();
        if (iC != 0 && iC2 != 0 && iC != iC2) {
            return false;
        }
        int iD = d();
        if (iD > zlVar.d()) {
            int iD2 = d();
            StringBuilder sb = new StringBuilder(40);
            sb.append("Length too large: ");
            sb.append(iD);
            sb.append(iD2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iD > zlVar.d()) {
            int iD3 = zlVar.d();
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Ran off end of other: ");
            sb2.append(0);
            sb2.append(", ");
            sb2.append(iD);
            sb2.append(", ");
            sb2.append(iD3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(zlVar instanceof zl)) {
            return zlVar.f(0, iD).equals(f(0, iD));
        }
        byte[] bArr = this.i;
        byte[] bArr2 = zlVar.i;
        zlVar.E();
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

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    public final bm f(int i, int i2) {
        int iD = bm.D(0, i2, d());
        return iD == 0 ? bm.g : new ul(this.i, 0, iD);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    final void j(ql qlVar) throws IOException {
        qlVar.a(this.i, 0, d());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    protected final String l(Charset charset) {
        return new String(this.i, 0, d(), charset);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    public final boolean n() {
        return l1.b(this.i, 0, d());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    protected final int o(int i, int i2, int i3) {
        return hn.h(i, this.i, 0, i3);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bm
    public final em q() {
        return em.l(this.i, 0, d(), true);
    }
}
