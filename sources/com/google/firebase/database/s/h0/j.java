package com.google.firebase.database.s.h0;

import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Tree.java */
/* JADX INFO: loaded from: classes.dex */
public class j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.database.u.b f8814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j<T> f8815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k<T> f8816c;

    /* JADX INFO: compiled from: Tree.java */
    class a implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f8817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8818b;

        a(j jVar, c cVar, boolean z) {
            this.f8817a = cVar;
            this.f8818b = z;
        }

        @Override // com.google.firebase.database.s.h0.j.c
        public void a(j<T> jVar) {
            jVar.e(this.f8817a, true, this.f8818b);
        }
    }

    /* JADX INFO: compiled from: Tree.java */
    public interface b<T> {
        boolean a(j<T> jVar);
    }

    /* JADX INFO: compiled from: Tree.java */
    public interface c<T> {
        void a(j<T> jVar);
    }

    public j(com.google.firebase.database.u.b bVar, j<T> jVar, k<T> kVar) {
        this.f8814a = bVar;
        this.f8815b = jVar;
        this.f8816c = kVar;
    }

    private void m(com.google.firebase.database.u.b bVar, j<T> jVar) {
        boolean zI = jVar.i();
        boolean zContainsKey = this.f8816c.f8819a.containsKey(bVar);
        if (zI && zContainsKey) {
            this.f8816c.f8819a.remove(bVar);
            n();
        } else {
            if (zI || zContainsKey) {
                return;
            }
            this.f8816c.f8819a.put(bVar, jVar.f8816c);
            n();
        }
    }

    private void n() {
        j<T> jVar = this.f8815b;
        if (jVar != null) {
            jVar.m(this.f8814a, this);
        }
    }

    public boolean a(b<T> bVar) {
        return b(bVar, false);
    }

    public boolean b(b<T> bVar, boolean z) {
        for (j<T> jVar = z ? this : this.f8815b; jVar != null; jVar = jVar.f8815b) {
            if (bVar.a(jVar)) {
                return true;
            }
        }
        return false;
    }

    public void c(c<T> cVar) {
        for (Object obj : this.f8816c.f8819a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            cVar.a(new j<>((com.google.firebase.database.u.b) entry.getKey(), this, (k) entry.getValue()));
        }
    }

    public void d(c<T> cVar) {
        e(cVar, false, false);
    }

    public void e(c<T> cVar, boolean z, boolean z2) {
        if (z && !z2) {
            cVar.a(this);
        }
        c(new a(this, cVar, z2));
        if (z && z2) {
            cVar.a(this);
        }
    }

    public com.google.firebase.database.s.l f() {
        if (this.f8815b == null) {
            return this.f8814a != null ? new com.google.firebase.database.s.l(this.f8814a) : com.google.firebase.database.s.l.S();
        }
        l.f(this.f8814a != null);
        return this.f8815b.f().N(this.f8814a);
    }

    public T g() {
        return this.f8816c.f8820b;
    }

    public boolean h() {
        return !this.f8816c.f8819a.isEmpty();
    }

    public boolean i() {
        k<T> kVar = this.f8816c;
        return kVar.f8820b == null && kVar.f8819a.isEmpty();
    }

    public void j(T t) {
        this.f8816c.f8820b = t;
        n();
    }

    public j<T> k(com.google.firebase.database.s.l lVar) {
        com.google.firebase.database.u.b bVarU = lVar.U();
        j<T> jVar = this;
        while (bVarU != null) {
            j<T> jVar2 = new j<>(bVarU, jVar, jVar.f8816c.f8819a.containsKey(bVarU) ? jVar.f8816c.f8819a.get(bVarU) : new k<>());
            lVar = lVar.X();
            bVarU = lVar.U();
            jVar = jVar2;
        }
        return jVar;
    }

    String l(String str) {
        com.google.firebase.database.u.b bVar = this.f8814a;
        String strG = bVar == null ? "<anon>" : bVar.g();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(strG);
        sb.append("\n");
        sb.append(this.f8816c.a(str + "\t"));
        return sb.toString();
    }

    public String toString() {
        return l(BuildConfig.FLAVOR);
    }

    public j() {
        this(null, null, new k());
    }
}
