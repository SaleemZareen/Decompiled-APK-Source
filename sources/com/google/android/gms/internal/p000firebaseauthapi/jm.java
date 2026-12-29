package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class jm extends hm {
    private final OutputStream h;

    jm(OutputStream outputStream, int i) {
        super(i);
        this.h = outputStream;
    }

    private final void P(int i) throws IOException {
        if (this.f5897e - this.f5898f < i) {
            Q();
        }
    }

    private final void Q() throws IOException {
        this.h.write(this.f5896d, 0, this.f5898f);
        this.f5898f = 0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void A(int i) throws IOException {
        P(5);
        L(i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void B(int i) throws IOException {
        P(4);
        N(i);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void C(long j) throws IOException {
        P(10);
        M(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void D(long j) throws IOException {
        P(8);
        O(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void E() throws IOException {
        if (this.f5898f > 0) {
            Q();
        }
    }

    public final void R(String str) throws IOException {
        int iC;
        try {
            int length = str.length() * 3;
            int iB = km.b(length);
            int i = iB + length;
            int i2 = this.f5897e;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iD = l1.d(str, bArr, 0, length);
                A(iD);
                S(bArr, 0, iD);
                return;
            }
            if (i > i2 - this.f5898f) {
                Q();
            }
            int iB2 = km.b(str.length());
            int i3 = this.f5898f;
            try {
                if (iB2 == iB) {
                    int i4 = i3 + iB2;
                    this.f5898f = i4;
                    int iD2 = l1.d(str, this.f5896d, i4, this.f5897e - i4);
                    this.f5898f = i3;
                    iC = (iD2 - i3) - iB2;
                    L(iC);
                    this.f5898f = iD2;
                } else {
                    iC = l1.c(str);
                    L(iC);
                    this.f5898f = l1.d(str, this.f5896d, this.f5898f, iC);
                }
                this.g += iC;
            } catch (j1 e2) {
                this.g -= this.f5898f - i3;
                this.f5898f = i3;
                throw e2;
            } catch (ArrayIndexOutOfBoundsException e3) {
                throw new zzyu(e3);
            }
        } catch (j1 e4) {
            k(str, e4);
        }
    }

    public final void S(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f5897e;
        int i4 = this.f5898f;
        int i5 = i3 - i4;
        if (i5 >= i2) {
            System.arraycopy(bArr, 0, this.f5896d, i4, i2);
            this.f5898f += i2;
            this.g += i2;
            return;
        }
        System.arraycopy(bArr, 0, this.f5896d, i4, i5);
        int i6 = i2 - i5;
        this.f5898f = this.f5897e;
        this.g += i5;
        Q();
        if (i6 <= this.f5897e) {
            System.arraycopy(bArr, i5, this.f5896d, 0, i6);
            this.f5898f = i6;
        } else {
            this.h.write(bArr, i5, i6);
        }
        this.g += i6;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ql
    public final void a(byte[] bArr, int i, int i2) throws IOException {
        S(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void n(int i, int i2) throws IOException {
        A((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void o(int i, int i2) throws IOException {
        P(20);
        L(i << 3);
        if (i2 >= 0) {
            L(i2);
        } else {
            M(i2);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void p(int i, int i2) throws IOException {
        P(20);
        L(i << 3);
        L(i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void q(int i, int i2) throws IOException {
        P(14);
        L((i << 3) | 5);
        N(i2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void r(int i, long j) throws IOException {
        P(20);
        L(i << 3);
        M(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void t(int i, long j) throws IOException {
        P(18);
        L((i << 3) | 1);
        O(j);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void u(int i, boolean z) throws IOException {
        P(11);
        L(i << 3);
        K(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final void v(int i, String str) throws IOException {
        A((i << 3) | 2);
        R(str);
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
        if (this.f5898f == this.f5897e) {
            Q();
        }
        K(b2);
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
