package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u0 f6094f = new u0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f6096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f6097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6099e;

    private u0() {
        this(0, new int[8], new Object[8], true);
    }

    private u0(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6098d = -1;
        this.f6095a = i;
        this.f6096b = iArr;
        this.f6097c = objArr;
        this.f6099e = z;
    }

    public static u0 a() {
        return f6094f;
    }

    static u0 b() {
        return new u0(0, new int[8], new Object[8], true);
    }

    static u0 c(u0 u0Var, u0 u0Var2) {
        int i = u0Var.f6095a + u0Var2.f6095a;
        int[] iArrCopyOf = Arrays.copyOf(u0Var.f6096b, i);
        System.arraycopy(u0Var2.f6096b, 0, iArrCopyOf, u0Var.f6095a, u0Var2.f6095a);
        Object[] objArrCopyOf = Arrays.copyOf(u0Var.f6097c, i);
        System.arraycopy(u0Var2.f6097c, 0, objArrCopyOf, u0Var.f6095a, u0Var2.f6095a);
        return new u0(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final void d() {
        this.f6099e = false;
    }

    public final int e() {
        int i = this.f6098d;
        if (i != -1) {
            return i;
        }
        int iB = 0;
        for (int i2 = 0; i2 < this.f6095a; i2++) {
            int i3 = this.f6096b[i2];
            bm bmVar = (bm) this.f6097c[i2];
            int I = km.I(1);
            int I2 = km.I(2);
            int iB2 = km.b(i3 >>> 3);
            int I3 = km.I(3);
            int iD = bmVar.d();
            iB += I + I + I2 + iB2 + I3 + km.b(iD) + iD;
        }
        this.f6098d = iB;
        return iB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        int i = this.f6095a;
        if (i == u0Var.f6095a) {
            int[] iArr = this.f6096b;
            int[] iArr2 = u0Var.f6096b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f6097c;
                    Object[] objArr2 = u0Var.f6097c;
                    int i3 = this.f6095a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (!objArr[i4].equals(objArr2[i4])) {
                            break;
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int f() {
        int I;
        int iC;
        int I2;
        int i = this.f6098d;
        if (i != -1) {
            return i;
        }
        int iB = 0;
        for (int i2 = 0; i2 < this.f6095a; i2++) {
            int i3 = this.f6096b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        bm bmVar = (bm) this.f6097c[i2];
                        int I3 = km.I(i4);
                        int iD = bmVar.d();
                        iB += I3 + km.b(iD) + iD;
                    } else if (i5 == 3) {
                        int I4 = km.I(i4);
                        I = I4 + I4;
                        iC = ((u0) this.f6097c[i2]).f();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(zzzw.g());
                        }
                        ((Integer) this.f6097c[i2]).intValue();
                        I2 = km.I(i4) + 4;
                    }
                } else {
                    ((Long) this.f6097c[i2]).longValue();
                    I2 = km.I(i4) + 8;
                }
                iB += I2;
            } else {
                long jLongValue = ((Long) this.f6097c[i2]).longValue();
                I = km.I(i4);
                iC = km.c(jLongValue);
            }
            I2 = I + iC;
            iB += I2;
        }
        this.f6098d = iB;
        return iB;
    }

    final void g(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f6095a; i2++) {
            v.b(sb, i, String.valueOf(this.f6096b[i2] >>> 3), this.f6097c[i2]);
        }
    }

    final void h(int i, Object obj) {
        if (!this.f6099e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f6095a;
        int[] iArr = this.f6096b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f6096b = Arrays.copyOf(iArr, i3);
            this.f6097c = Arrays.copyOf(this.f6097c, i3);
        }
        int[] iArr2 = this.f6096b;
        int i4 = this.f6095a;
        iArr2[i4] = i;
        this.f6097c[i4] = obj;
        this.f6095a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.f6095a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f6096b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f6097c;
        int i6 = this.f6095a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(lm lmVar) throws IOException {
        if (this.f6095a != 0) {
            for (int i = 0; i < this.f6095a; i++) {
                int i2 = this.f6096b[i];
                Object obj = this.f6097c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    lmVar.n(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    lmVar.u(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    lmVar.y(i3, (bm) obj);
                } else if (i4 == 3) {
                    lmVar.E(i3);
                    ((u0) obj).i(lmVar);
                    lmVar.F(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(zzzw.g());
                    }
                    lmVar.v(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
