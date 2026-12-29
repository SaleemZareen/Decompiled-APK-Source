package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class u4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final u4 f6640f = new u4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f6642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f6643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6645e;

    private u4() {
        this(0, new int[8], new Object[8], true);
    }

    public static u4 a() {
        return f6640f;
    }

    static u4 b(u4 u4Var, u4 u4Var2) {
        int i = u4Var.f6641a + u4Var2.f6641a;
        int[] iArrCopyOf = Arrays.copyOf(u4Var.f6642b, i);
        System.arraycopy(u4Var2.f6642b, 0, iArrCopyOf, u4Var.f6641a, u4Var2.f6641a);
        Object[] objArrCopyOf = Arrays.copyOf(u4Var.f6643c, i);
        System.arraycopy(u4Var2.f6643c, 0, objArrCopyOf, u4Var.f6641a, u4Var2.f6641a);
        return new u4(i, iArrCopyOf, objArrCopyOf, true);
    }

    private static void d(int i, Object obj, o5 o5Var) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            o5Var.zza(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            o5Var.zzd(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            o5Var.a(i2, (x0) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 != 5) {
                throw new RuntimeException(zzjk.d());
            }
            o5Var.zzd(i2, ((Integer) obj).intValue());
        } else if (o5Var.zza() == n5.f6604a) {
            o5Var.zza(i2);
            ((u4) obj).h(o5Var);
            o5Var.zzb(i2);
        } else {
            o5Var.zzb(i2);
            ((u4) obj).h(o5Var);
            o5Var.zza(i2);
        }
    }

    static u4 g() {
        return new u4();
    }

    final void c(int i, Object obj) {
        if (!this.f6645e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f6641a;
        int[] iArr = this.f6642b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f6642b = Arrays.copyOf(iArr, i3);
            this.f6643c = Arrays.copyOf(this.f6643c, i3);
        }
        int[] iArr2 = this.f6642b;
        int i4 = this.f6641a;
        iArr2[i4] = i;
        this.f6643c[i4] = obj;
        this.f6641a = i4 + 1;
    }

    final void e(o5 o5Var) throws IOException {
        if (o5Var.zza() == n5.f6605b) {
            for (int i = this.f6641a - 1; i >= 0; i--) {
                o5Var.zza(this.f6642b[i] >>> 3, this.f6643c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f6641a; i2++) {
            o5Var.zza(this.f6642b[i2] >>> 3, this.f6643c[i2]);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) obj;
        int i = this.f6641a;
        if (i == u4Var.f6641a) {
            int[] iArr = this.f6642b;
            int[] iArr2 = u4Var.f6642b;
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
                Object[] objArr = this.f6643c;
                Object[] objArr2 = u4Var.f6643c;
                int i3 = this.f6641a;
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

    final void f(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f6641a; i2++) {
            o3.d(sb, i, String.valueOf(this.f6642b[i2] >>> 3), this.f6643c[i2]);
        }
    }

    public final void h(o5 o5Var) throws IOException {
        if (this.f6641a == 0) {
            return;
        }
        if (o5Var.zza() == n5.f6604a) {
            for (int i = 0; i < this.f6641a; i++) {
                d(this.f6642b[i], this.f6643c[i], o5Var);
            }
            return;
        }
        for (int i2 = this.f6641a - 1; i2 >= 0; i2--) {
            d(this.f6642b[i2], this.f6643c[i2], o5Var);
        }
    }

    public final int hashCode() {
        int i = this.f6641a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f6642b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f6643c;
        int i6 = this.f6641a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i() {
        this.f6645e = false;
    }

    public final int j() {
        int i = this.f6644d;
        if (i != -1) {
            return i;
        }
        int iD0 = 0;
        for (int i2 = 0; i2 < this.f6641a; i2++) {
            iD0 += zzii.d0(this.f6642b[i2] >>> 3, (x0) this.f6643c[i2]);
        }
        this.f6644d = iD0;
        return iD0;
    }

    public final int k() {
        int iI0;
        int i = this.f6644d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6641a; i3++) {
            int i4 = this.f6642b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iI0 = zzii.i0(i5, ((Long) this.f6643c[i3]).longValue());
            } else if (i6 == 1) {
                iI0 = zzii.r0(i5, ((Long) this.f6643c[i3]).longValue());
            } else if (i6 == 2) {
                iI0 = zzii.U(i5, (x0) this.f6643c[i3]);
            } else if (i6 == 3) {
                iI0 = (zzii.h0(i5) << 1) + ((u4) this.f6643c[i3]).k();
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(zzjk.d());
                }
                iI0 = zzii.y0(i5, ((Integer) this.f6643c[i3]).intValue());
            }
            i2 += iI0;
        }
        this.f6644d = i2;
        return i2;
    }

    private u4(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6644d = -1;
        this.f6641a = i;
        this.f6642b = iArr;
        this.f6643c = objArr;
        this.f6645e = z;
    }
}
