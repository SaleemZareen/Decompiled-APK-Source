package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class s3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final s3 f5486f = new s3(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f5488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f5489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5491e;

    private s3() {
        this(0, new int[8], new Object[8], true);
    }

    private s3(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f5490d = -1;
        this.f5487a = i;
        this.f5488b = iArr;
        this.f5489c = objArr;
        this.f5491e = z;
    }

    static s3 a(s3 s3Var, s3 s3Var2) {
        int i = s3Var.f5487a + s3Var2.f5487a;
        int[] iArrCopyOf = Arrays.copyOf(s3Var.f5488b, i);
        System.arraycopy(s3Var2.f5488b, 0, iArrCopyOf, s3Var.f5487a, s3Var2.f5487a);
        Object[] objArrCopyOf = Arrays.copyOf(s3Var.f5489c, i);
        System.arraycopy(s3Var2.f5489c, 0, objArrCopyOf, s3Var.f5487a, s3Var2.f5487a);
        return new s3(i, iArrCopyOf, objArrCopyOf, true);
    }

    private static void f(int i, Object obj, m4 m4Var) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            m4Var.e(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            m4Var.zzc(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            m4Var.f(i2, (a0) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                throw new RuntimeException(zzco.c());
            }
            m4Var.zzf(i2, ((Integer) obj).intValue());
        } else if (m4Var.l() == e1.e.k) {
            m4Var.i(i2);
            ((s3) obj).g(m4Var);
            m4Var.m(i2);
        } else {
            m4Var.m(i2);
            ((s3) obj).g(m4Var);
            m4Var.i(i2);
        }
    }

    public static s3 h() {
        return f5486f;
    }

    static s3 i() {
        return new s3();
    }

    final void b(m4 m4Var) throws IOException {
        if (m4Var.l() == e1.e.l) {
            for (int i = this.f5487a - 1; i >= 0; i--) {
                m4Var.zza(this.f5488b[i] >>> 3, this.f5489c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f5487a; i2++) {
            m4Var.zza(this.f5488b[i2] >>> 3, this.f5489c[i2]);
        }
    }

    final void c(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f5487a; i2++) {
            l2.c(sb, i, String.valueOf(this.f5488b[i2] >>> 3), this.f5489c[i2]);
        }
    }

    public final int d() {
        int iE0;
        int i = this.f5490d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f5487a; i3++) {
            int i4 = this.f5488b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iE0 = zzbn.e0(i5, ((Long) this.f5489c[i3]).longValue());
            } else if (i6 == 1) {
                iE0 = zzbn.l0(i5, ((Long) this.f5489c[i3]).longValue());
            } else if (i6 == 2) {
                iE0 = zzbn.N(i5, (a0) this.f5489c[i3]);
            } else if (i6 == 3) {
                iE0 = (zzbn.C0(i5) << 1) + ((s3) this.f5489c[i3]).d();
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(zzco.c());
                }
                iE0 = zzbn.u0(i5, ((Integer) this.f5489c[i3]).intValue());
            }
            i2 += iE0;
        }
        this.f5490d = i2;
        return i2;
    }

    final void e(int i, Object obj) {
        if (!this.f5491e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f5487a;
        int[] iArr = this.f5488b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f5488b = Arrays.copyOf(iArr, i3);
            this.f5489c = Arrays.copyOf(this.f5489c, i3);
        }
        int[] iArr2 = this.f5488b;
        int i4 = this.f5487a;
        iArr2[i4] = i;
        this.f5489c[i4] = obj;
        this.f5487a = i4 + 1;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        int i = this.f5487a;
        if (i == s3Var.f5487a) {
            int[] iArr = this.f5488b;
            int[] iArr2 = s3Var.f5488b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                }
                if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                Object[] objArr = this.f5489c;
                Object[] objArr2 = s3Var.f5489c;
                int i3 = this.f5487a;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    }
                    if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    }
                    i4++;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void g(m4 m4Var) throws IOException {
        if (this.f5487a == 0) {
            return;
        }
        if (m4Var.l() == e1.e.k) {
            for (int i = 0; i < this.f5487a; i++) {
                f(this.f5488b[i], this.f5489c[i], m4Var);
            }
            return;
        }
        for (int i2 = this.f5487a - 1; i2 >= 0; i2--) {
            f(this.f5488b[i2], this.f5489c[i2], m4Var);
        }
    }

    public final int hashCode() {
        int i = this.f5487a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f5488b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f5489c;
        int i6 = this.f5487a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int j() {
        int i = this.f5490d;
        if (i != -1) {
            return i;
        }
        int iX = 0;
        for (int i2 = 0; i2 < this.f5487a; i2++) {
            iX += zzbn.X(this.f5488b[i2] >>> 3, (a0) this.f5489c[i2]);
        }
        this.f5490d = iX;
        return iX;
    }

    public final void k() {
        this.f5491e = false;
    }
}
