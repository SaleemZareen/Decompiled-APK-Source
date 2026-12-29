package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class g5 extends o4<g5> implements Cloneable {
    private byte[] h = w4.f5526e;
    private String i = BuildConfig.FLAVOR;
    private byte[][] j = w4.f5525d;

    public g5() {
        this.g = null;
        this.f5496f = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final g5 clone() {
        try {
            g5 g5Var = (g5) super.clone();
            byte[][] bArr = this.j;
            if (bArr != null && bArr.length > 0) {
                g5Var.j = (byte[][]) bArr.clone();
            }
            return g5Var;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    public final void a(n4 n4Var) throws IOException {
        if (!Arrays.equals(this.h, w4.f5526e)) {
            n4Var.d(1, this.h);
        }
        byte[][] bArr = this.j;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            while (true) {
                byte[][] bArr2 = this.j;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    n4Var.d(2, bArr3);
                }
                i++;
            }
        }
        String str = this.i;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            n4Var.c(4, this.i);
        }
        super.a(n4Var);
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    protected final int e() {
        int iE = super.e();
        if (!Arrays.equals(this.h, w4.f5526e)) {
            iE += n4.i(1, this.h);
        }
        byte[][] bArr = this.j;
        if (bArr != null && bArr.length > 0) {
            int i = 0;
            int iS = 0;
            int i2 = 0;
            while (true) {
                byte[][] bArr2 = this.j;
                if (i >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i];
                if (bArr3 != null) {
                    i2++;
                    iS += n4.s(bArr3);
                }
                i++;
            }
            iE = iE + iS + (i2 * 1);
        }
        String str = this.i;
        return (str == null || str.equals(BuildConfig.FLAVOR)) ? iE : iE + n4.h(4, this.i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) obj;
        if (!Arrays.equals(this.h, g5Var.h)) {
            return false;
        }
        String str = this.i;
        if (str == null) {
            if (g5Var.i != null) {
                return false;
            }
        } else if (!str.equals(g5Var.i)) {
            return false;
        }
        if (!s4.i(this.j, g5Var.j)) {
            return false;
        }
        q4 q4Var = this.g;
        if (q4Var != null && !q4Var.a()) {
            return this.g.equals(g5Var.g);
        }
        q4 q4Var2 = g5Var.g;
        return q4Var2 == null || q4Var2.a();
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ t4 clone() throws CloneNotSupportedException {
        return (g5) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.o4
    /* JADX INFO: renamed from: h */
    public final /* synthetic */ o4 clone() throws CloneNotSupportedException {
        return (g5) clone();
    }

    public final int hashCode() {
        int iHashCode = (((g5.class.getName().hashCode() + 527) * 31) + Arrays.hashCode(this.h)) * 31;
        String str = this.i;
        int iHashCode2 = 0;
        int iHashCode3 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + s4.g(this.j)) * 31) + 1237) * 31;
        q4 q4Var = this.g;
        if (q4Var != null && !q4Var.a()) {
            iHashCode2 = this.g.hashCode();
        }
        return iHashCode3 + iHashCode2;
    }
}
