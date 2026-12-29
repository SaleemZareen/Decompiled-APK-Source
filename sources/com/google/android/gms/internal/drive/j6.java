package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final j6 f5610e = new j6(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f5612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f5613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5614d;

    private j6() {
        this(0, new int[8], new Object[8], true);
    }

    static j6 a(j6 j6Var, j6 j6Var2) {
        int i = j6Var.f5611a + j6Var2.f5611a;
        int[] iArrCopyOf = Arrays.copyOf(j6Var.f5612b, i);
        System.arraycopy(j6Var2.f5612b, 0, iArrCopyOf, j6Var.f5611a, j6Var2.f5611a);
        Object[] objArrCopyOf = Arrays.copyOf(j6Var.f5613c, i);
        System.arraycopy(j6Var2.f5613c, 0, objArrCopyOf, j6Var.f5611a, j6Var2.f5611a);
        return new j6(i, iArrCopyOf, objArrCopyOf, true);
    }

    private static void d(int i, Object obj, c7 c7Var) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            c7Var.e(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            c7Var.zzc(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            c7Var.h(i2, (a3) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                throw new RuntimeException(zzkq.c());
            }
            c7Var.zzf(i2, ((Integer) obj).intValue());
        } else if (c7Var.m() == z3.d.k) {
            c7Var.n(i2);
            ((j6) obj).e(c7Var);
            c7Var.g(i2);
        } else {
            c7Var.g(i2);
            ((j6) obj).e(c7Var);
            c7Var.n(i2);
        }
    }

    public static j6 h() {
        return f5610e;
    }

    final void b(c7 c7Var) throws IOException {
        if (c7Var.m() == z3.d.l) {
            for (int i = this.f5611a - 1; i >= 0; i--) {
                c7Var.zza(this.f5612b[i] >>> 3, this.f5613c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f5611a; i2++) {
            c7Var.zza(this.f5612b[i2] >>> 3, this.f5613c[i2]);
        }
    }

    final void c(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f5611a; i2++) {
            g5.c(sb, i, String.valueOf(this.f5612b[i2] >>> 3), this.f5613c[i2]);
        }
    }

    public final void e(c7 c7Var) throws IOException {
        if (this.f5611a == 0) {
            return;
        }
        if (c7Var.m() == z3.d.k) {
            for (int i = 0; i < this.f5611a; i++) {
                d(this.f5612b[i], this.f5613c[i], c7Var);
            }
            return;
        }
        for (int i2 = this.f5611a - 1; i2 >= 0; i2--) {
            d(this.f5612b[i2], this.f5613c[i2], c7Var);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j6)) {
            return false;
        }
        j6 j6Var = (j6) obj;
        int i = this.f5611a;
        if (i == j6Var.f5611a) {
            int[] iArr = this.f5612b;
            int[] iArr2 = j6Var.f5612b;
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
                Object[] objArr = this.f5613c;
                Object[] objArr2 = j6Var.f5613c;
                int i3 = this.f5611a;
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

    public final void f() {
    }

    public final int g() {
        int iG0;
        int i = this.f5614d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f5611a; i3++) {
            int i4 = this.f5612b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iG0 = zzjr.g0(i5, ((Long) this.f5613c[i3]).longValue());
            } else if (i6 == 1) {
                iG0 = zzjr.l0(i5, ((Long) this.f5613c[i3]).longValue());
            } else if (i6 == 2) {
                iG0 = zzjr.O(i5, (a3) this.f5613c[i3]);
            } else if (i6 == 3) {
                iG0 = (zzjr.q(i5) << 1) + ((j6) this.f5613c[i3]).g();
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(zzkq.c());
                }
                iG0 = zzjr.p0(i5, ((Integer) this.f5613c[i3]).intValue());
            }
            i2 += iG0;
        }
        this.f5614d = i2;
        return i2;
    }

    public final int hashCode() {
        int i = this.f5611a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f5612b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f5613c;
        int i6 = this.f5611a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final int i() {
        int i = this.f5614d;
        if (i != -1) {
            return i;
        }
        int iB0 = 0;
        for (int i2 = 0; i2 < this.f5611a; i2++) {
            iB0 += zzjr.b0(this.f5612b[i2] >>> 3, (a3) this.f5613c[i2]);
        }
        this.f5614d = iB0;
        return iB0;
    }

    private j6(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f5614d = -1;
        this.f5611a = i;
        this.f5612b = iArr;
        this.f5613c = objArr;
    }
}
