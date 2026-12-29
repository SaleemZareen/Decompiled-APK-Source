package com.google.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f9750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f9751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile q0 f9752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile h f9753d;

    static {
        o.b();
    }

    protected void a(q0 q0Var) {
        if (this.f9752c != null) {
            return;
        }
        synchronized (this) {
            if (this.f9752c != null) {
                return;
            }
            try {
                if (this.f9750a != null) {
                    this.f9752c = q0Var.q().a(this.f9750a, this.f9751b);
                    this.f9753d = this.f9750a;
                } else {
                    this.f9752c = q0Var;
                    this.f9753d = h.g;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f9752c = q0Var;
                this.f9753d = h.g;
            }
        }
    }

    public int b() {
        if (this.f9753d != null) {
            return this.f9753d.size();
        }
        h hVar = this.f9750a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.f9752c != null) {
            return this.f9752c.d();
        }
        return 0;
    }

    public q0 c(q0 q0Var) {
        a(q0Var);
        return this.f9752c;
    }

    public q0 d(q0 q0Var) {
        q0 q0Var2 = this.f9752c;
        this.f9750a = null;
        this.f9753d = null;
        this.f9752c = q0Var;
        return q0Var2;
    }

    public h e() {
        if (this.f9753d != null) {
            return this.f9753d;
        }
        h hVar = this.f9750a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            if (this.f9753d != null) {
                return this.f9753d;
            }
            if (this.f9752c == null) {
                this.f9753d = h.g;
            } else {
                this.f9753d = this.f9752c.p();
            }
            return this.f9753d;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        q0 q0Var = this.f9752c;
        q0 q0Var2 = d0Var.f9752c;
        if (q0Var == null && q0Var2 == null) {
            return e().equals(d0Var.e());
        }
        if (q0Var == null || q0Var2 == null) {
            return q0Var != null ? q0Var.equals(d0Var.c(q0Var.e())) : c(q0Var2.e()).equals(q0Var2);
        }
        return q0Var.equals(q0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
