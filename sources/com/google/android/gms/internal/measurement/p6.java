package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public class p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile h7 f6414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile g5 f6415b;

    static {
        s5.a();
    }

    public final int a() {
        if (this.f6415b != null) {
            return ((e5) this.f6415b).i.length;
        }
        if (this.f6414a != null) {
            return this.f6414a.a();
        }
        return 0;
    }

    public final g5 b() {
        if (this.f6415b != null) {
            return this.f6415b;
        }
        synchronized (this) {
            if (this.f6415b != null) {
                return this.f6415b;
            }
            if (this.f6414a == null) {
                this.f6415b = g5.g;
            } else {
                this.f6415b = this.f6414a.i();
            }
            return this.f6415b;
        }
    }

    protected final void c(h7 h7Var) {
        if (this.f6414a != null) {
            return;
        }
        synchronized (this) {
            if (this.f6414a == null) {
                try {
                    this.f6414a = h7Var;
                    this.f6415b = g5.g;
                } catch (zzic unused) {
                    this.f6414a = h7Var;
                    this.f6415b = g5.g;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6)) {
            return false;
        }
        p6 p6Var = (p6) obj;
        h7 h7Var = this.f6414a;
        h7 h7Var2 = p6Var.f6414a;
        if (h7Var == null && h7Var2 == null) {
            return b().equals(p6Var.b());
        }
        if (h7Var != null && h7Var2 != null) {
            return h7Var.equals(h7Var2);
        }
        if (h7Var != null) {
            p6Var.c(h7Var.e());
            return h7Var.equals(p6Var.f6414a);
        }
        c(h7Var2.e());
        return this.f6414a.equals(h7Var2);
    }

    public int hashCode() {
        return 1;
    }
}
