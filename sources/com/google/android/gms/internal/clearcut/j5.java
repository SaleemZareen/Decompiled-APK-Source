package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class j5 extends o4<j5> implements Cloneable {
    private static volatile j5[] j;
    private String h = BuildConfig.FLAVOR;
    private String i = BuildConfig.FLAVOR;

    public j5() {
        this.g = null;
        this.f5496f = -1;
    }

    public static j5[] i() {
        if (j == null) {
            synchronized (s4.f5492a) {
                if (j == null) {
                    j = new j5[0];
                }
            }
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final j5 clone() {
        try {
            return (j5) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    public final void a(n4 n4Var) throws IOException {
        String str = this.h;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            n4Var.c(1, this.h);
        }
        String str2 = this.i;
        if (str2 != null && !str2.equals(BuildConfig.FLAVOR)) {
            n4Var.c(2, this.i);
        }
        super.a(n4Var);
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    protected final int e() {
        int iE = super.e();
        String str = this.h;
        if (str != null && !str.equals(BuildConfig.FLAVOR)) {
            iE += n4.h(1, this.h);
        }
        String str2 = this.i;
        return (str2 == null || str2.equals(BuildConfig.FLAVOR)) ? iE : iE + n4.h(2, this.i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        String str = this.h;
        if (str == null) {
            if (j5Var.h != null) {
                return false;
            }
        } else if (!str.equals(j5Var.h)) {
            return false;
        }
        String str2 = this.i;
        if (str2 == null) {
            if (j5Var.i != null) {
                return false;
            }
        } else if (!str2.equals(j5Var.i)) {
            return false;
        }
        q4 q4Var = this.g;
        if (q4Var != null && !q4Var.a()) {
            return this.g.equals(j5Var.g);
        }
        q4 q4Var2 = j5Var.g;
        return q4Var2 == null || q4Var2.a();
    }

    @Override // com.google.android.gms.internal.clearcut.o4, com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ t4 clone() throws CloneNotSupportedException {
        return (j5) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.o4
    /* JADX INFO: renamed from: h */
    public final /* synthetic */ o4 clone() throws CloneNotSupportedException {
        return (j5) clone();
    }

    public final int hashCode() {
        int iHashCode = (j5.class.getName().hashCode() + 527) * 31;
        String str = this.h;
        int iHashCode2 = 0;
        int iHashCode3 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        q4 q4Var = this.g;
        if (q4Var != null && !q4Var.a()) {
            iHashCode2 = this.g.hashCode();
        }
        return iHashCode4 + iHashCode2;
    }
}
