package com.google.firebase.database.s.i0.m;

import com.google.firebase.database.s.l;
import com.google.firebase.database.u.h;
import com.google.firebase.database.u.i;
import com.google.firebase.database.u.m;
import com.google.firebase.database.u.n;

/* JADX INFO: compiled from: IndexedFilter.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f8881a;

    public b(h hVar) {
        this.f8881a = hVar;
    }

    @Override // com.google.firebase.database.s.i0.m.d
    public d a() {
        return this;
    }

    @Override // com.google.firebase.database.s.i0.m.d
    public i b(i iVar, n nVar) {
        return iVar.j().isEmpty() ? iVar : iVar.q(nVar);
    }

    @Override // com.google.firebase.database.s.i0.m.d
    public boolean c() {
        return false;
    }

    @Override // com.google.firebase.database.s.i0.m.d
    public h d() {
        return this.f8881a;
    }

    @Override // com.google.firebase.database.s.i0.m.d
    public i e(i iVar, com.google.firebase.database.u.b bVar, n nVar, l lVar, d.a aVar, a aVar2) {
        com.google.firebase.database.s.h0.l.g(iVar.n(this.f8881a), "The index must match the filter");
        n nVarJ = iVar.j();
        n nVarF = nVarJ.F(bVar);
        if (nVarF.k0(lVar).equals(nVar.k0(lVar)) && nVarF.isEmpty() == nVar.isEmpty()) {
            return iVar;
        }
        if (aVar2 != null) {
            if (nVar.isEmpty()) {
                if (nVarJ.W0(bVar)) {
                    aVar2.b(com.google.firebase.database.s.i0.c.h(bVar, nVarF));
                } else {
                    com.google.firebase.database.s.h0.l.g(nVarJ.C0(), "A child remove without an old child only makes sense on a leaf node");
                }
            } else if (nVarF.isEmpty()) {
                aVar2.b(com.google.firebase.database.s.i0.c.c(bVar, nVar));
            } else {
                aVar2.b(com.google.firebase.database.s.i0.c.e(bVar, nVar, nVarF));
            }
        }
        return (nVarJ.C0() && nVar.isEmpty()) ? iVar : iVar.o(bVar, nVar);
    }

    @Override // com.google.firebase.database.s.i0.m.d
    public i f(i iVar, i iVar2, a aVar) {
        com.google.firebase.database.s.h0.l.g(iVar2.n(this.f8881a), "Can't use IndexedNode that doesn't have filter's index");
        if (aVar != null) {
            for (m mVar : iVar.j()) {
                if (!iVar2.j().W0(mVar.c())) {
                    aVar.b(com.google.firebase.database.s.i0.c.h(mVar.c(), mVar.d()));
                }
            }
            if (!iVar2.j().C0()) {
                for (m mVar2 : iVar2.j()) {
                    if (iVar.j().W0(mVar2.c())) {
                        n nVarF = iVar.j().F(mVar2.c());
                        if (!nVarF.equals(mVar2.d())) {
                            aVar.b(com.google.firebase.database.s.i0.c.e(mVar2.c(), mVar2.d(), nVarF));
                        }
                    } else {
                        aVar.b(com.google.firebase.database.s.i0.c.c(mVar2.c(), mVar2.d()));
                    }
                }
            }
        }
        return iVar2;
    }
}
