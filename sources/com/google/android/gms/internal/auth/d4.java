package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class d4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d4 f5252e = new d4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f5254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f5255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5256d;

    private d4() {
        this(0, new int[8], new Object[8], true);
    }

    private d4(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f5253a = i;
        this.f5254b = iArr;
        this.f5255c = objArr;
        this.f5256d = z;
    }

    public static d4 a() {
        return f5252e;
    }

    static d4 b(d4 d4Var, d4 d4Var2) {
        int i = d4Var.f5253a + d4Var2.f5253a;
        int[] iArrCopyOf = Arrays.copyOf(d4Var.f5254b, i);
        System.arraycopy(d4Var2.f5254b, 0, iArrCopyOf, d4Var.f5253a, d4Var2.f5253a);
        Object[] objArrCopyOf = Arrays.copyOf(d4Var.f5255c, i);
        System.arraycopy(d4Var2.f5255c, 0, objArrCopyOf, d4Var.f5253a, d4Var2.f5253a);
        return new d4(i, iArrCopyOf, objArrCopyOf, true);
    }

    static d4 c() {
        return new d4(0, new int[8], new Object[8], true);
    }

    public final void d() {
        this.f5256d = false;
    }

    final void e(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f5253a; i2++) {
            c3.b(sb, i, String.valueOf(this.f5254b[i2] >>> 3), this.f5255c[i2]);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) obj;
        int i = this.f5253a;
        if (i == d4Var.f5253a) {
            int[] iArr = this.f5254b;
            int[] iArr2 = d4Var.f5254b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f5255c;
                    Object[] objArr2 = d4Var.f5255c;
                    int i3 = this.f5253a;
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

    final void f(int i, Object obj) {
        if (!this.f5256d) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f5253a;
        int[] iArr = this.f5254b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f5254b = Arrays.copyOf(iArr, i3);
            this.f5255c = Arrays.copyOf(this.f5255c, i3);
        }
        int[] iArr2 = this.f5254b;
        int i4 = this.f5253a;
        iArr2[i4] = i;
        this.f5255c[i4] = obj;
        this.f5253a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.f5253a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f5254b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f5255c;
        int i6 = this.f5253a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
