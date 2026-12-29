package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f5 extends o4<f5> implements Cloneable {
    private String[] h;
    private String[] i;
    private int[] j;
    private long[] k;
    private long[] l;

    public f5() {
        String[] strArr = w4.f5524c;
        this.h = strArr;
        this.i = strArr;
        this.j = w4.f5522a;
        long[] jArr = w4.f5523b;
        this.k = jArr;
        this.l = jArr;
        this.g = null;
        this.f5496f = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final f5 clone() {
        try {
            f5 f5Var = (f5) super.clone();
            String[] strArr = this.h;
            if (strArr != null && strArr.length > 0) {
                f5Var.h = (String[]) strArr.clone();
            }
            String[] strArr2 = this.i;
            if (strArr2 != null && strArr2.length > 0) {
                f5Var.i = (String[]) strArr2.clone();
            }
            int[] iArr = this.j;
            if (iArr != null && iArr.length > 0) {
                f5Var.j = (int[]) iArr.clone();
            }
            long[] jArr = this.k;
            if (jArr != null && jArr.length > 0) {
                f5Var.k = (long[]) jArr.clone();
            }
            long[] jArr2 = this.l;
            if (jArr2 != null && jArr2.length > 0) {
                f5Var.l = (long[]) jArr2.clone();
            }
            return f5Var;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    public final void a(n4 n4Var) throws IOException {
        String[] strArr = this.h;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.h;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    n4Var.c(1, str);
                }
                i2++;
            }
        }
        String[] strArr3 = this.i;
        if (strArr3 != null && strArr3.length > 0) {
            int i3 = 0;
            while (true) {
                String[] strArr4 = this.i;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    n4Var.c(2, str2);
                }
                i3++;
            }
        }
        int[] iArr = this.j;
        if (iArr != null && iArr.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr2 = this.j;
                if (i4 >= iArr2.length) {
                    break;
                }
                n4Var.l(3, iArr2[i4]);
                i4++;
            }
        }
        long[] jArr = this.k;
        if (jArr != null && jArr.length > 0) {
            int i5 = 0;
            while (true) {
                long[] jArr2 = this.k;
                if (i5 >= jArr2.length) {
                    break;
                }
                n4Var.u(4, jArr2[i5]);
                i5++;
            }
        }
        long[] jArr3 = this.l;
        if (jArr3 != null && jArr3.length > 0) {
            while (true) {
                long[] jArr4 = this.l;
                if (i >= jArr4.length) {
                    break;
                }
                n4Var.u(5, jArr4[i]);
                i++;
            }
        }
        super.a(n4Var);
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    protected final int e() {
        long[] jArr;
        int[] iArr;
        int iE = super.e();
        String[] strArr = this.h;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int iR = 0;
            int i3 = 0;
            while (true) {
                String[] strArr2 = this.h;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i3++;
                    iR += n4.r(str);
                }
                i2++;
            }
            iE = iE + iR + (i3 * 1);
        }
        String[] strArr3 = this.i;
        if (strArr3 != null && strArr3.length > 0) {
            int i4 = 0;
            int iR2 = 0;
            int i5 = 0;
            while (true) {
                String[] strArr4 = this.i;
                if (i4 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i4];
                if (str2 != null) {
                    i5++;
                    iR2 += n4.r(str2);
                }
                i4++;
            }
            iE = iE + iR2 + (i5 * 1);
        }
        int[] iArr2 = this.j;
        if (iArr2 != null && iArr2.length > 0) {
            int i6 = 0;
            int iZ = 0;
            while (true) {
                iArr = this.j;
                if (i6 >= iArr.length) {
                    break;
                }
                iZ += n4.z(iArr[i6]);
                i6++;
            }
            iE = iE + iZ + (iArr.length * 1);
        }
        long[] jArr2 = this.k;
        if (jArr2 != null && jArr2.length > 0) {
            int i7 = 0;
            int iX = 0;
            while (true) {
                jArr = this.k;
                if (i7 >= jArr.length) {
                    break;
                }
                iX += n4.x(jArr[i7]);
                i7++;
            }
            iE = iE + iX + (jArr.length * 1);
        }
        long[] jArr3 = this.l;
        if (jArr3 == null || jArr3.length <= 0) {
            return iE;
        }
        int iX2 = 0;
        while (true) {
            long[] jArr4 = this.l;
            if (i >= jArr4.length) {
                return iE + iX2 + (jArr4.length * 1);
            }
            iX2 += n4.x(jArr4[i]);
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) obj;
        if (!s4.c(this.h, f5Var.h) || !s4.c(this.i, f5Var.i) || !s4.a(this.j, f5Var.j) || !s4.b(this.k, f5Var.k) || !s4.b(this.l, f5Var.l)) {
            return false;
        }
        q4 q4Var = this.g;
        if (q4Var != null && !q4Var.a()) {
            return this.g.equals(f5Var.g);
        }
        q4 q4Var2 = f5Var.g;
        return q4Var2 == null || q4Var2.a();
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ t4 clone() throws CloneNotSupportedException {
        return (f5) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.o4
    /* JADX INFO: renamed from: h */
    public final /* synthetic */ o4 clone() throws CloneNotSupportedException {
        return (f5) clone();
    }

    public final int hashCode() {
        int iHashCode = (((((((((((f5.class.getName().hashCode() + 527) * 31) + s4.f(this.h)) * 31) + s4.f(this.i)) * 31) + s4.d(this.j)) * 31) + s4.e(this.k)) * 31) + s4.e(this.l)) * 31;
        q4 q4Var = this.g;
        return iHashCode + ((q4Var == null || q4Var.a()) ? 0 : this.g.hashCode());
    }
}
