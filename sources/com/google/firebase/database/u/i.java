package com.google.firebase.database.u;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: IndexedNode.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Iterable<m> {
    private static final com.google.firebase.database.q.e<m> i = new com.google.firebase.database.q.e<>(Collections.emptyList(), null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n f9033f;
    private com.google.firebase.database.q.e<m> g;
    private final h h;

    private i(n nVar, h hVar) {
        this.h = hVar;
        this.f9033f = nVar;
        this.g = null;
    }

    private void b() {
        if (this.g == null) {
            if (this.h.equals(j.j())) {
                this.g = i;
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (m mVar : this.f9033f) {
                z = z || this.h.e(mVar.d());
                arrayList.add(new m(mVar.c(), mVar.d()));
            }
            if (z) {
                this.g = new com.google.firebase.database.q.e<>(arrayList, this.h);
            } else {
                this.g = i;
            }
        }
    }

    public static i c(n nVar) {
        return new i(nVar, q.j());
    }

    public static i d(n nVar, h hVar) {
        return new i(nVar, hVar);
    }

    public Iterator<m> F1() {
        b();
        return com.google.android.gms.common.internal.n.b(this.g, i) ? this.f9033f.F1() : this.g.F1();
    }

    public m e() {
        if (!(this.f9033f instanceof c)) {
            return null;
        }
        b();
        if (!com.google.android.gms.common.internal.n.b(this.g, i)) {
            return this.g.c();
        }
        b bVarM = ((c) this.f9033f).M();
        return new m(bVarM, this.f9033f.F(bVarM));
    }

    public m f() {
        if (!(this.f9033f instanceof c)) {
            return null;
        }
        b();
        if (!com.google.android.gms.common.internal.n.b(this.g, i)) {
            return this.g.b();
        }
        b bVarN = ((c) this.f9033f).N();
        return new m(bVarN, this.f9033f.F(bVarN));
    }

    @Override // java.lang.Iterable
    public Iterator<m> iterator() {
        b();
        return com.google.android.gms.common.internal.n.b(this.g, i) ? this.f9033f.iterator() : this.g.iterator();
    }

    public n j() {
        return this.f9033f;
    }

    public b l(b bVar, n nVar, h hVar) {
        if (!this.h.equals(j.j()) && !this.h.equals(hVar)) {
            throw new IllegalArgumentException("Index not available in IndexedNode!");
        }
        b();
        if (com.google.android.gms.common.internal.n.b(this.g, i)) {
            return this.f9033f.U0(bVar);
        }
        m mVarD = this.g.d(new m(bVar, nVar));
        if (mVarD != null) {
            return mVarD.c();
        }
        return null;
    }

    public boolean n(h hVar) {
        return this.h == hVar;
    }

    public i o(b bVar, n nVar) {
        n nVarN1 = this.f9033f.n1(bVar, nVar);
        com.google.firebase.database.q.e<m> eVar = this.g;
        com.google.firebase.database.q.e<m> eVar2 = i;
        if (com.google.android.gms.common.internal.n.b(eVar, eVar2) && !this.h.e(nVar)) {
            return new i(nVarN1, this.h, eVar2);
        }
        com.google.firebase.database.q.e<m> eVar3 = this.g;
        if (eVar3 == null || com.google.android.gms.common.internal.n.b(eVar3, eVar2)) {
            return new i(nVarN1, this.h, null);
        }
        com.google.firebase.database.q.e<m> eVarF = this.g.f(new m(bVar, this.f9033f.F(bVar)));
        if (!nVar.isEmpty()) {
            eVarF = eVarF.e(new m(bVar, nVar));
        }
        return new i(nVarN1, this.h, eVarF);
    }

    public i q(n nVar) {
        return new i(this.f9033f.A0(nVar), this.h, this.g);
    }

    private i(n nVar, h hVar, com.google.firebase.database.q.e<m> eVar) {
        this.h = hVar;
        this.f9033f = nVar;
        this.g = eVar;
    }
}
