package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class jn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile t f5928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile bm f5929b;

    static {
        qm.a();
    }

    public final int a() {
        if (this.f5929b != null) {
            return ((zl) this.f5929b).i.length;
        }
        if (this.f5928a != null) {
            return this.f5928a.l();
        }
        return 0;
    }

    public final bm b() {
        if (this.f5929b != null) {
            return this.f5929b;
        }
        synchronized (this) {
            if (this.f5929b != null) {
                return this.f5929b;
            }
            if (this.f5928a == null) {
                this.f5929b = bm.g;
            } else {
                this.f5929b = this.f5928a.f();
            }
            return this.f5929b;
        }
    }

    protected final void c(t tVar) {
        if (this.f5928a != null) {
            return;
        }
        synchronized (this) {
            if (this.f5928a == null) {
                try {
                    this.f5928a = tVar;
                    this.f5929b = bm.g;
                } catch (zzzw unused) {
                    this.f5928a = tVar;
                    this.f5929b = bm.g;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jn)) {
            return false;
        }
        jn jnVar = (jn) obj;
        t tVar = this.f5928a;
        t tVar2 = jnVar.f5928a;
        if (tVar == null && tVar2 == null) {
            return b().equals(jnVar.b());
        }
        if (tVar != null && tVar2 != null) {
            return tVar.equals(tVar2);
        }
        if (tVar != null) {
            jnVar.c(tVar.m());
            return tVar.equals(jnVar.f5928a);
        }
        c(tVar2.m());
        return this.f5928a.equals(tVar2);
    }

    public int hashCode() {
        return 1;
    }
}
