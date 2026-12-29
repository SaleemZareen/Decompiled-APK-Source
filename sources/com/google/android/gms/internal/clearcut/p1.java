package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
public class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile i2 f5469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile a0 f5470b;

    static {
        q0.b();
    }

    private final i2 b(i2 i2Var) {
        if (this.f5469a == null) {
            synchronized (this) {
                if (this.f5469a == null) {
                    try {
                        this.f5469a = i2Var;
                        this.f5470b = a0.g;
                    } catch (zzco unused) {
                        this.f5469a = i2Var;
                        this.f5470b = a0.g;
                    }
                }
            }
        }
        return this.f5469a;
    }

    public final int a() {
        if (this.f5470b != null) {
            return this.f5470b.size();
        }
        if (this.f5469a != null) {
            return this.f5469a.e();
        }
        return 0;
    }

    public final i2 c(i2 i2Var) {
        i2 i2Var2 = this.f5469a;
        this.f5470b = null;
        this.f5469a = i2Var;
        return i2Var2;
    }

    public final a0 d() {
        if (this.f5470b != null) {
            return this.f5470b;
        }
        synchronized (this) {
            if (this.f5470b != null) {
                return this.f5470b;
            }
            this.f5470b = this.f5469a == null ? a0.g : this.f5469a.d();
            return this.f5470b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        i2 i2Var = this.f5469a;
        i2 i2Var2 = p1Var.f5469a;
        if (i2Var == null && i2Var2 == null) {
            return d().equals(p1Var.d());
        }
        if (i2Var == null || i2Var2 == null) {
            return i2Var != null ? i2Var.equals(p1Var.b(i2Var.i())) : b(i2Var2.i()).equals(i2Var2);
        }
        return i2Var.equals(i2Var2);
    }

    public int hashCode() {
        return 1;
    }
}
