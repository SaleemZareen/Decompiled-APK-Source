package com.google.firebase.database.s;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: WriteTree.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.database.s.h0.i<y> f8738d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.database.s.b f8739a = com.google.firebase.database.s.b.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<y> f8740b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f8741c = -1L;

    /* JADX INFO: compiled from: WriteTree.java */
    class a implements com.google.firebase.database.s.h0.i<y> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f8743c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l f8744d;

        a(c0 c0Var, boolean z, List list, l lVar) {
            this.f8742b = z;
            this.f8743c = list;
            this.f8744d = lVar;
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(y yVar) {
            return (yVar.f() || this.f8742b) && !this.f8743c.contains(Long.valueOf(yVar.d())) && (yVar.c().Q(this.f8744d) || this.f8744d.Q(yVar.c()));
        }
    }

    /* JADX INFO: compiled from: WriteTree.java */
    class b implements com.google.firebase.database.s.h0.i<y> {
        b() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(y yVar) {
            return yVar.f();
        }
    }

    private static com.google.firebase.database.s.b j(List<y> list, com.google.firebase.database.s.h0.i<y> iVar, l lVar) {
        com.google.firebase.database.s.b bVarN = com.google.firebase.database.s.b.n();
        for (y yVar : list) {
            if (iVar.a(yVar)) {
                l lVarC = yVar.c();
                if (yVar.e()) {
                    if (lVar.Q(lVarC)) {
                        bVarN = bVarN.b(l.W(lVar, lVarC), yVar.b());
                    } else if (lVarC.Q(lVar)) {
                        bVarN = bVarN.b(l.S(), yVar.b().k0(l.W(lVarC, lVar)));
                    }
                } else if (lVar.Q(lVarC)) {
                    bVarN = bVarN.d(l.W(lVar, lVarC), yVar.a());
                } else if (lVarC.Q(lVar)) {
                    l lVarW = l.W(lVarC, lVar);
                    if (lVarW.isEmpty()) {
                        bVarN = bVarN.d(l.S(), yVar.a());
                    } else {
                        com.google.firebase.database.u.n nVarT = yVar.a().t(lVarW);
                        if (nVarT != null) {
                            bVarN = bVarN.b(l.S(), nVarT);
                        }
                    }
                }
            }
        }
        return bVarN;
    }

    private boolean k(y yVar, l lVar) {
        if (yVar.e()) {
            return yVar.c().Q(lVar);
        }
        Iterator<Map.Entry<l, com.google.firebase.database.u.n>> it = yVar.a().iterator();
        while (it.hasNext()) {
            if (yVar.c().M(it.next().getKey()).Q(lVar)) {
                return true;
            }
        }
        return false;
    }

    private void m() {
        this.f8739a = j(this.f8740b, f8738d, l.S());
        if (this.f8740b.size() <= 0) {
            this.f8741c = -1L;
        } else {
            List<y> list = this.f8740b;
            this.f8741c = Long.valueOf(list.get(list.size() - 1).d());
        }
    }

    public void a(l lVar, com.google.firebase.database.s.b bVar, Long l) {
        com.google.firebase.database.s.h0.l.f(l.longValue() > this.f8741c.longValue());
        this.f8740b.add(new y(l.longValue(), lVar, bVar));
        this.f8739a = this.f8739a.d(lVar, bVar);
        this.f8741c = l;
    }

    public void b(l lVar, com.google.firebase.database.u.n nVar, Long l, boolean z) {
        com.google.firebase.database.s.h0.l.f(l.longValue() > this.f8741c.longValue());
        this.f8740b.add(new y(l.longValue(), lVar, nVar, z));
        if (z) {
            this.f8739a = this.f8739a.b(lVar, nVar);
        }
        this.f8741c = l;
    }

    public com.google.firebase.database.u.n c(l lVar, com.google.firebase.database.u.b bVar, com.google.firebase.database.s.i0.a aVar) {
        l lVarN = lVar.N(bVar);
        com.google.firebase.database.u.n nVarT = this.f8739a.t(lVarN);
        if (nVarT != null) {
            return nVarT;
        }
        if (aVar.c(bVar)) {
            return this.f8739a.j(lVarN).e(aVar.b().F(bVar));
        }
        return null;
    }

    public com.google.firebase.database.u.n d(l lVar, com.google.firebase.database.u.n nVar, List<Long> list, boolean z) {
        if (list.isEmpty() && !z) {
            com.google.firebase.database.u.n nVarT = this.f8739a.t(lVar);
            if (nVarT != null) {
                return nVarT;
            }
            com.google.firebase.database.s.b bVarJ = this.f8739a.j(lVar);
            if (bVarJ.isEmpty()) {
                return nVar;
            }
            if (nVar == null && !bVarJ.x(l.S())) {
                return null;
            }
            if (nVar == null) {
                nVar = com.google.firebase.database.u.g.Q();
            }
            return bVarJ.e(nVar);
        }
        com.google.firebase.database.s.b bVarJ2 = this.f8739a.j(lVar);
        if (!z && bVarJ2.isEmpty()) {
            return nVar;
        }
        if (!z && nVar == null && !bVarJ2.x(l.S())) {
            return null;
        }
        com.google.firebase.database.s.b bVarJ3 = j(this.f8740b, new a(this, z, list, lVar), lVar);
        if (nVar == null) {
            nVar = com.google.firebase.database.u.g.Q();
        }
        return bVarJ3.e(nVar);
    }

    public com.google.firebase.database.u.n e(l lVar, com.google.firebase.database.u.n nVar) {
        com.google.firebase.database.u.n nVarQ = com.google.firebase.database.u.g.Q();
        com.google.firebase.database.u.n nVarT = this.f8739a.t(lVar);
        if (nVarT != null) {
            if (!nVarT.C0()) {
                for (com.google.firebase.database.u.m mVar : nVarT) {
                    nVarQ = nVarQ.n1(mVar.c(), mVar.d());
                }
            }
            return nVarQ;
        }
        com.google.firebase.database.s.b bVarJ = this.f8739a.j(lVar);
        for (com.google.firebase.database.u.m mVar2 : nVar) {
            nVarQ = nVarQ.n1(mVar2.c(), bVarJ.j(new l(mVar2.c())).e(mVar2.d()));
        }
        for (com.google.firebase.database.u.m mVar3 : bVarJ.r()) {
            nVarQ = nVarQ.n1(mVar3.c(), mVar3.d());
        }
        return nVarQ;
    }

    public com.google.firebase.database.u.n f(l lVar, l lVar2, com.google.firebase.database.u.n nVar, com.google.firebase.database.u.n nVar2) {
        com.google.firebase.database.s.h0.l.g((nVar == null && nVar2 == null) ? false : true, "Either existingEventSnap or existingServerSnap must exist");
        l lVarM = lVar.M(lVar2);
        if (this.f8739a.x(lVarM)) {
            return null;
        }
        com.google.firebase.database.s.b bVarJ = this.f8739a.j(lVarM);
        return bVarJ.isEmpty() ? nVar2.k0(lVar2) : bVarJ.e(nVar2.k0(lVar2));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    public com.google.firebase.database.u.m g(l lVar, com.google.firebase.database.u.n nVar, com.google.firebase.database.u.m mVar, boolean z, com.google.firebase.database.u.h hVar) {
        com.google.firebase.database.s.b bVarJ = this.f8739a.j(lVar);
        com.google.firebase.database.u.n nVarT = bVarJ.t(l.S());
        com.google.firebase.database.u.m mVar2 = null;
        if (nVarT != null) {
            while (r3.hasNext()) {
                if (hVar.a(mVar, mVar, z) <= 0) {
                }
            }
        } else if (nVar != null) {
            nVarT = bVarJ.e(nVar);
            for (com.google.firebase.database.u.m mVar3 : nVarT) {
                if (hVar.a(mVar3, mVar, z) <= 0 && (mVar2 == null || hVar.a(mVar3, mVar2, z) < 0)) {
                    mVar2 = mVar3;
                }
            }
        }
        return mVar2;
    }

    public d0 h(l lVar) {
        return new d0(lVar, this);
    }

    public y i(long j) {
        for (y yVar : this.f8740b) {
            if (yVar.d() == j) {
                return yVar;
            }
        }
        return null;
    }

    public boolean l(long j) {
        y next;
        Iterator<y> it = this.f8740b.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.d() == j) {
                break;
            }
            i++;
        }
        com.google.firebase.database.s.h0.l.g(next != null, "removeWrite called with nonexistent writeId");
        this.f8740b.remove(next);
        boolean zF = next.f();
        boolean z = false;
        for (int size = this.f8740b.size() - 1; zF && size >= 0; size--) {
            y yVar = this.f8740b.get(size);
            if (yVar.f()) {
                if (size >= i && k(yVar, next.c())) {
                    zF = false;
                } else if (next.c().Q(yVar.c())) {
                    z = true;
                }
            }
        }
        if (!zF) {
            return false;
        }
        if (z) {
            m();
            return true;
        }
        if (next.e()) {
            this.f8739a = this.f8739a.z(next.c());
        } else {
            Iterator<Map.Entry<l, com.google.firebase.database.u.n>> it2 = next.a().iterator();
            while (it2.hasNext()) {
                this.f8739a = this.f8739a.z(next.c().M(it2.next().getKey()));
            }
        }
        return true;
    }

    public com.google.firebase.database.u.n n(l lVar) {
        return this.f8739a.t(lVar);
    }
}
