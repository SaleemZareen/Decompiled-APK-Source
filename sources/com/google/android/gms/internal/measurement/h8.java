package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class h8 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h8 f6335f = new h8(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f6337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f6338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6340e;

    private h8() {
        this(0, new int[8], new Object[8], true);
    }

    private h8(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6339d = -1;
        this.f6336a = i;
        this.f6337b = iArr;
        this.f6338c = objArr;
        this.f6340e = z;
    }

    public static h8 a() {
        return f6335f;
    }

    static h8 b() {
        return new h8(0, new int[8], new Object[8], true);
    }

    static h8 c(h8 h8Var, h8 h8Var2) {
        int i = h8Var.f6336a + h8Var2.f6336a;
        int[] iArrCopyOf = Arrays.copyOf(h8Var.f6337b, i);
        System.arraycopy(h8Var2.f6337b, 0, iArrCopyOf, h8Var.f6336a, h8Var2.f6336a);
        Object[] objArrCopyOf = Arrays.copyOf(h8Var.f6338c, i);
        System.arraycopy(h8Var2.f6338c, 0, objArrCopyOf, h8Var.f6336a, h8Var2.f6336a);
        return new h8(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final void d() {
        this.f6340e = false;
    }

    public final int e() {
        int i = this.f6339d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.f6336a; i2++) {
            int i3 = this.f6337b[i2];
            g5 g5Var = (g5) this.f6338c[i2];
            int iA2 = m5.A(8);
            int iA3 = m5.A(16);
            int iA4 = m5.A(i3 >>> 3);
            int iA5 = m5.A(24);
            int iD = g5Var.d();
            iA += iA2 + iA2 + iA3 + iA4 + iA5 + m5.A(iD) + iD;
        }
        this.f6339d = iA;
        return iA;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof h8)) {
            return false;
        }
        h8 h8Var = (h8) obj;
        int i = this.f6336a;
        if (i == h8Var.f6336a) {
            int[] iArr = this.f6337b;
            int[] iArr2 = h8Var.f6337b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f6338c;
                    Object[] objArr2 = h8Var.f6338c;
                    int i3 = this.f6336a;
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
        int iA;
        int iB;
        int iA2;
        int i = this.f6339d;
        if (i != -1) {
            return i;
        }
        int iA3 = 0;
        for (int i2 = 0; i2 < this.f6336a; i2++) {
            int i3 = this.f6337b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        g5 g5Var = (g5) this.f6338c[i2];
                        int iA4 = m5.A(i4 << 3);
                        int iD = g5Var.d();
                        iA3 += iA4 + m5.A(iD) + iD;
                    } else if (i5 == 3) {
                        int iY = m5.y(i4);
                        iA = iY + iY;
                        iB = ((h8) this.f6338c[i2]).f();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(zzic.d());
                        }
                        ((Integer) this.f6338c[i2]).intValue();
                        iA2 = m5.A(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.f6338c[i2]).longValue();
                    iA2 = m5.A(i4 << 3) + 8;
                }
                iA3 += iA2;
            } else {
                long jLongValue = ((Long) this.f6338c[i2]).longValue();
                iA = m5.A(i4 << 3);
                iB = m5.B(jLongValue);
            }
            iA2 = iA + iB;
            iA3 += iA2;
        }
        this.f6339d = iA3;
        return iA3;
    }

    final void g(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f6336a; i2++) {
            j7.b(sb, i, String.valueOf(this.f6337b[i2] >>> 3), this.f6338c[i2]);
        }
    }

    final void h(int i, Object obj) {
        if (!this.f6340e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f6336a;
        int[] iArr = this.f6337b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f6337b = Arrays.copyOf(iArr, i3);
            this.f6338c = Arrays.copyOf(this.f6338c, i3);
        }
        int[] iArr2 = this.f6337b;
        int i4 = this.f6336a;
        iArr2[i4] = i;
        this.f6338c[i4] = obj;
        this.f6336a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.f6336a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f6337b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f6338c;
        int i6 = this.f6336a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(o5 o5Var) throws IOException {
        if (this.f6336a != 0) {
            for (int i = 0; i < this.f6336a; i++) {
                int i2 = this.f6337b[i];
                Object obj = this.f6338c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    o5Var.n(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    o5Var.u(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    o5Var.y(i3, (g5) obj);
                } else if (i4 == 3) {
                    o5Var.E(i3);
                    ((h8) obj).i(o5Var);
                    o5Var.F(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(zzic.d());
                    }
                    o5Var.v(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
