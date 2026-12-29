package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
public class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile d5 f5608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile a3 f5609b;

    static {
        o3.b();
    }

    private final d5 c(d5 d5Var) {
        if (this.f5608a == null) {
            synchronized (this) {
                try {
                    if (this.f5608a == null) {
                        try {
                            this.f5608a = d5Var;
                            this.f5609b = a3.g;
                        } catch (zzkq unused) {
                            this.f5608a = d5Var;
                            this.f5609b = a3.g;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5608a;
    }

    public final a3 a() {
        if (this.f5609b != null) {
            return this.f5609b;
        }
        synchronized (this) {
            if (this.f5609b != null) {
                return this.f5609b;
            }
            if (this.f5608a == null) {
                this.f5609b = a3.g;
            } else {
                this.f5609b = this.f5608a.c();
            }
            return this.f5609b;
        }
    }

    public final int b() {
        if (this.f5609b != null) {
            return this.f5609b.size();
        }
        if (this.f5608a != null) {
            return this.f5608a.g();
        }
        return 0;
    }

    public final d5 d(d5 d5Var) {
        d5 d5Var2 = this.f5608a;
        this.f5609b = null;
        this.f5608a = d5Var;
        return d5Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        d5 d5Var = this.f5608a;
        d5 d5Var2 = j4Var.f5608a;
        if (d5Var == null && d5Var2 == null) {
            return a().equals(j4Var.a());
        }
        if (d5Var == null || d5Var2 == null) {
            return d5Var != null ? d5Var.equals(j4Var.c(d5Var.d())) : c(d5Var2.d()).equals(d5Var2);
        }
        return d5Var.equals(d5Var2);
    }

    public int hashCode() {
        return 1;
    }
}
