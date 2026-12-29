package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class im extends km {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f5916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5918f;

    im(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.f5916d = bArr;
        this.f5918f = 0;
        this.f5917e = i2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void A(int i) throws IOException {
        if (km.f5950c && !ll.a()) {
            int i2 = this.f5917e;
            int i3 = this.f5918f;
            if (i2 - i3 >= 5) {
                if ((i & (-128)) == 0) {
                    byte[] bArr = this.f5916d;
                    this.f5918f = i3 + 1;
                    f1.z(bArr, i3, (byte) i);
                    return;
                }
                byte[] bArr2 = this.f5916d;
                this.f5918f = i3 + 1;
                f1.z(bArr2, i3, (byte) (i | 128));
                int i4 = i >>> 7;
                if ((i4 & (-128)) == 0) {
                    byte[] bArr3 = this.f5916d;
                    int i5 = this.f5918f;
                    this.f5918f = i5 + 1;
                    f1.z(bArr3, i5, (byte) i4);
                    return;
                }
                byte[] bArr4 = this.f5916d;
                int i6 = this.f5918f;
                this.f5918f = i6 + 1;
                f1.z(bArr4, i6, (byte) (i4 | 128));
                int i7 = i4 >>> 7;
                if ((i7 & (-128)) == 0) {
                    byte[] bArr5 = this.f5916d;
                    int i8 = this.f5918f;
                    this.f5918f = i8 + 1;
                    f1.z(bArr5, i8, (byte) i7);
                    return;
                }
                byte[] bArr6 = this.f5916d;
                int i9 = this.f5918f;
                this.f5918f = i9 + 1;
                f1.z(bArr6, i9, (byte) (i7 | 128));
                int i10 = i7 >>> 7;
                if ((i10 & (-128)) == 0) {
                    byte[] bArr7 = this.f5916d;
                    int i11 = this.f5918f;
                    this.f5918f = i11 + 1;
                    f1.z(bArr7, i11, (byte) i10);
                    return;
                }
                byte[] bArr8 = this.f5916d;
                int i12 = this.f5918f;
                this.f5918f = i12 + 1;
                f1.z(bArr8, i12, (byte) (i10 | 128));
                byte[] bArr9 = this.f5916d;
                int i13 = this.f5918f;
                this.f5918f = i13 + 1;
                f1.z(bArr9, i13, (byte) (i10 >>> 7));
                return;
            }
        }
        while ((i & (-128)) != 0) {
            try {
                byte[] bArr10 = this.f5916d;
                int i14 = this.f5918f;
                this.f5918f = i14 + 1;
                bArr10[i14] = (byte) ((i & 127) | 128);
                i >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzyu(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5918f), Integer.valueOf(this.f5917e), 1), e2);
            }
        }
        byte[] bArr11 = this.f5916d;
        int i15 = this.f5918f;
        this.f5918f = i15 + 1;
        bArr11[i15] = (byte) i;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void B(int i) throws IOException {
        try {
            byte[] bArr = this.f5916d;
            int i2 = this.f5918f;
            int i3 = i2 + 1;
            this.f5918f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i3 + 1;
            this.f5918f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i4 + 1;
            this.f5918f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f5918f = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzyu(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5918f), Integer.valueOf(this.f5917e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void C(long j) throws IOException {
        if (km.f5950c && this.f5917e - this.f5918f >= 10) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.f5916d;
                int i = this.f5918f;
                this.f5918f = i + 1;
                f1.z(bArr, i, (byte) ((((int) j) & 127) | 128));
                j >>>= 7;
            }
            byte[] bArr2 = this.f5916d;
            int i2 = this.f5918f;
            this.f5918f = i2 + 1;
            f1.z(bArr2, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                byte[] bArr3 = this.f5916d;
                int i3 = this.f5918f;
                this.f5918f = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzyu(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5918f), Integer.valueOf(this.f5917e), 1), e2);
            }
        }
        byte[] bArr4 = this.f5916d;
        int i4 = this.f5918f;
        this.f5918f = i4 + 1;
        bArr4[i4] = (byte) j;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void D(long j) throws IOException {
        try {
            byte[] bArr = this.f5916d;
            int i = this.f5918f;
            int i2 = i + 1;
            this.f5918f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i2 + 1;
            this.f5918f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i3 + 1;
            this.f5918f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i4 + 1;
            this.f5918f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i5 + 1;
            this.f5918f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i6 + 1;
            this.f5918f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i7 + 1;
            this.f5918f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f5918f = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzyu(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5918f), Integer.valueOf(this.f5917e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void E() {
    }

    public final void K(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.f5916d, this.f5918f, i2);
            this.f5918f += i2;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzyu(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5918f), Integer.valueOf(this.f5917e), Integer.valueOf(i2)), e2);
        }
    }

    public final void L(String str) throws IOException {
        int i = this.f5918f;
        try {
            int iB = km.b(str.length() * 3);
            int iB2 = km.b(str.length());
            if (iB2 != iB) {
                A(l1.c(str));
                byte[] bArr = this.f5916d;
                int i2 = this.f5918f;
                this.f5918f = l1.d(str, bArr, i2, this.f5917e - i2);
                return;
            }
            int i3 = i + iB2;
            this.f5918f = i3;
            int iD = l1.d(str, this.f5916d, i3, this.f5917e - i3);
            this.f5918f = i;
            A((iD - i) - iB2);
            this.f5918f = iD;
        } catch (j1 e2) {
            this.f5918f = i;
            k(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzyu(e3);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ql
    public final void a(byte[] bArr, int i, int i2) throws IOException {
        K(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void n(int i, int i2) throws IOException {
        A((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void o(int i, int i2) throws IOException {
        A(i << 3);
        z(i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void p(int i, int i2) throws IOException {
        A(i << 3);
        A(i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void q(int i, int i2) throws IOException {
        A((i << 3) | 5);
        B(i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void r(int i, long j) throws IOException {
        A(i << 3);
        C(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final int s() {
        return this.f5917e - this.f5918f;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void t(int i, long j) throws IOException {
        A((i << 3) | 1);
        D(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void u(int i, boolean z) throws IOException {
        A(i << 3);
        y(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void v(int i, String str) throws IOException {
        A((i << 3) | 2);
        L(str);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void w(int i, bm bmVar) throws IOException {
        A((i << 3) | 2);
        A(bmVar.d());
        bmVar.j(this);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    final void x(int i, t tVar, g0 g0Var) throws IOException {
        A((i << 3) | 2);
        jl jlVar = (jl) tVar;
        int iC = jlVar.c();
        if (iC == -1) {
            iC = g0Var.a(jlVar);
            jlVar.d(iC);
        }
        A(iC);
        g0Var.g(tVar, this.f5951a);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void y(byte b2) throws IOException {
        try {
            byte[] bArr = this.f5916d;
            int i = this.f5918f;
            this.f5918f = i + 1;
            bArr[i] = b2;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzyu(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f5918f), Integer.valueOf(this.f5917e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void z(int i) throws IOException {
        if (i >= 0) {
            A(i);
        } else {
            C(i);
        }
    }
}
