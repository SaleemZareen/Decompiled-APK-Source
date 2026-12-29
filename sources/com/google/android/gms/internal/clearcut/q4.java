package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
public final class q4 implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f5474f;
    private r4[] g;
    private int h;

    static {
        new r4();
    }

    q4() {
        this(10);
    }

    private q4(int i) {
        int i2 = i << 2;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 4;
        this.f5474f = new int[i5];
        this.g = new r4[i5];
        this.h = 0;
    }

    public final boolean a() {
        return this.h == 0;
    }

    final int c() {
        return this.h;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        int i = this.h;
        q4 q4Var = new q4(i);
        System.arraycopy(this.f5474f, 0, q4Var.f5474f, 0, i);
        for (int i2 = 0; i2 < i; i2++) {
            r4[] r4VarArr = this.g;
            if (r4VarArr[i2] != null) {
                q4Var.g[i2] = (r4) r4VarArr[i2].clone();
            }
        }
        q4Var.h = i;
        return q4Var;
    }

    final r4 d(int i) {
        return this.g[i];
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        int i = this.h;
        if (i != q4Var.h) {
            return false;
        }
        int[] iArr = this.f5474f;
        int[] iArr2 = q4Var.f5474f;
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
            r4[] r4VarArr = this.g;
            r4[] r4VarArr2 = q4Var.g;
            int i3 = this.h;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    z2 = true;
                    break;
                }
                if (!r4VarArr[i4].equals(r4VarArr2[i4])) {
                    z2 = false;
                    break;
                }
                i4++;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 17;
        for (int i = 0; i < this.h; i++) {
            iHashCode = (((iHashCode * 31) + this.f5474f[i]) * 31) + this.g[i].hashCode();
        }
        return iHashCode;
    }
}
