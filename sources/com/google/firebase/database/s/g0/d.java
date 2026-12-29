package com.google.firebase.database.s.g0;

import android.util.Log;
import com.google.firebase.database.s.h0.l;
import com.google.firebase.database.s.y;
import com.google.firebase.database.u.n;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: NoopPersistenceManager.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8781a = false;

    private void p() {
        l.g(this.f8781a, "Transaction expected to already be in progress.");
    }

    @Override // com.google.firebase.database.s.g0.e
    public void a(long j) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void b(com.google.firebase.database.s.l lVar, com.google.firebase.database.s.b bVar, long j) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public List<y> c() {
        return Collections.emptyList();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void d(com.google.firebase.database.s.l lVar, n nVar, long j) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void e(com.google.firebase.database.s.i0.i iVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void f(com.google.firebase.database.s.i0.i iVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void g(com.google.firebase.database.s.i0.i iVar, Set<com.google.firebase.database.u.b> set, Set<com.google.firebase.database.u.b> set2) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void h(com.google.firebase.database.s.i0.i iVar, Set<com.google.firebase.database.u.b> set) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public <T> T i(Callable<T> callable) {
        l.g(!this.f8781a, "runInTransaction called when an existing transaction is already in progress.");
        this.f8781a = true;
        try {
            T tCall = callable.call();
            this.f8781a = false;
            return tCall;
        } catch (Throwable th) {
            try {
                Log.e("NoopPersistenceManager", "Caught Throwable.", th);
                throw new RuntimeException(th);
            } catch (Throwable th2) {
                this.f8781a = false;
                throw th2;
            }
        }
    }

    @Override // com.google.firebase.database.s.g0.e
    public void j(com.google.firebase.database.s.i0.i iVar, n nVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void k(com.google.firebase.database.s.l lVar, n nVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void l(com.google.firebase.database.s.i0.i iVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void m(com.google.firebase.database.s.l lVar, com.google.firebase.database.s.b bVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public void n(com.google.firebase.database.s.l lVar, com.google.firebase.database.s.b bVar) {
        p();
    }

    @Override // com.google.firebase.database.s.g0.e
    public com.google.firebase.database.s.i0.a o(com.google.firebase.database.s.i0.i iVar) {
        return new com.google.firebase.database.s.i0.a(com.google.firebase.database.u.i.d(com.google.firebase.database.u.g.Q(), iVar.c()), false, false);
    }
}
