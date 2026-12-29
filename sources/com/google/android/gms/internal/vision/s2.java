package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile j3 f6627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile x0 f6628b;

    static {
        p1.b();
    }

    private final j3 c(j3 j3Var) {
        if (this.f6627a == null) {
            synchronized (this) {
                try {
                    if (this.f6627a == null) {
                        try {
                            this.f6627a = j3Var;
                            this.f6628b = x0.g;
                        } catch (zzjk unused) {
                            this.f6627a = j3Var;
                            this.f6628b = x0.g;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f6627a;
    }

    public final j3 a(j3 j3Var) {
        j3 j3Var2 = this.f6627a;
        this.f6628b = null;
        this.f6627a = j3Var;
        return j3Var2;
    }

    public final int b() {
        if (this.f6628b != null) {
            return this.f6628b.c();
        }
        if (this.f6627a != null) {
            return this.f6627a.g();
        }
        return 0;
    }

    public final x0 d() {
        if (this.f6628b != null) {
            return this.f6628b;
        }
        synchronized (this) {
            if (this.f6628b != null) {
                return this.f6628b;
            }
            if (this.f6627a == null) {
                this.f6628b = x0.g;
            } else {
                this.f6628b = this.f6627a.zzg();
            }
            return this.f6628b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        j3 j3Var = this.f6627a;
        j3 j3Var2 = s2Var.f6627a;
        if (j3Var == null && j3Var2 == null) {
            return d().equals(s2Var.d());
        }
        if (j3Var == null || j3Var2 == null) {
            return j3Var != null ? j3Var.equals(s2Var.c(j3Var.d())) : c(j3Var2.d()).equals(j3Var2);
        }
        return j3Var.equals(j3Var2);
    }

    public int hashCode() {
        return 1;
    }
}
