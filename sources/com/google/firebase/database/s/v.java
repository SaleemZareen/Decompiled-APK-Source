package com.google.firebase.database.s;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: SyncTree.java */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f8947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.s.g0.e f8948f;
    private final com.google.firebase.database.t.c g;
    private long h = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.database.s.h0.d<u> f8943a = com.google.firebase.database.s.h0.d.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0 f8944b = new c0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<w, com.google.firebase.database.s.i0.i> f8945c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<com.google.firebase.database.s.i0.i, w> f8946d = new HashMap();

    /* JADX INFO: compiled from: SyncTree.java */
    class a implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f8949f;
        final /* synthetic */ com.google.firebase.database.s.l g;
        final /* synthetic */ Map h;

        a(w wVar, com.google.firebase.database.s.l lVar, Map map) {
            this.f8949f = wVar;
            this.g = lVar;
            this.h = map;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            com.google.firebase.database.s.i0.i iVarN = v.this.N(this.f8949f);
            if (iVarN == null) {
                return Collections.emptyList();
            }
            com.google.firebase.database.s.l lVarW = com.google.firebase.database.s.l.W(iVarN.e(), this.g);
            com.google.firebase.database.s.b bVarO = com.google.firebase.database.s.b.o(this.h);
            v.this.f8948f.n(this.g, bVarO);
            return v.this.C(iVarN, new com.google.firebase.database.s.f0.c(com.google.firebase.database.s.f0.e.a(iVarN.d()), lVarW, bVarO));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class b implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.i f8950f;

        b(com.google.firebase.database.s.i iVar) {
            this.f8950f = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            com.google.firebase.database.s.i0.a aVarO;
            com.google.firebase.database.u.n nVarD;
            com.google.firebase.database.s.i0.i iVarE = this.f8950f.e();
            com.google.firebase.database.s.l lVarE = iVarE.e();
            com.google.firebase.database.s.h0.d dVarO = v.this.f8943a;
            com.google.firebase.database.u.n nVarD2 = null;
            com.google.firebase.database.s.l lVarX = lVarE;
            boolean z = false;
            while (!dVarO.isEmpty()) {
                u uVar = (u) dVarO.getValue();
                if (uVar != null) {
                    if (nVarD2 == null) {
                        nVarD2 = uVar.d(lVarX);
                    }
                    z = z || uVar.g();
                }
                dVarO = dVarO.o(lVarX.isEmpty() ? com.google.firebase.database.u.b.i(BuildConfig.FLAVOR) : lVarX.U());
                lVarX = lVarX.X();
            }
            u uVar2 = (u) v.this.f8943a.n(lVarE);
            if (uVar2 == null) {
                uVar2 = new u(v.this.f8948f);
                v vVar = v.this;
                vVar.f8943a = vVar.f8943a.z(lVarE, uVar2);
            } else {
                z = z || uVar2.g();
                if (nVarD2 == null) {
                    nVarD2 = uVar2.d(com.google.firebase.database.s.l.S());
                }
            }
            v.this.f8948f.l(iVarE);
            if (nVarD2 != null) {
                aVarO = new com.google.firebase.database.s.i0.a(com.google.firebase.database.u.i.d(nVarD2, iVarE.c()), true, false);
            } else {
                aVarO = v.this.f8948f.o(iVarE);
                if (!aVarO.f()) {
                    com.google.firebase.database.u.n nVarQ = com.google.firebase.database.u.g.Q();
                    for (Map.Entry entry : v.this.f8943a.B(lVarE).q()) {
                        u uVar3 = (u) ((com.google.firebase.database.s.h0.d) entry.getValue()).getValue();
                        if (uVar3 != null && (nVarD = uVar3.d(com.google.firebase.database.s.l.S())) != null) {
                            nVarQ = nVarQ.n1((com.google.firebase.database.u.b) entry.getKey(), nVarD);
                        }
                    }
                    for (com.google.firebase.database.u.m mVar : aVarO.b()) {
                        if (!nVarQ.W0(mVar.c())) {
                            nVarQ = nVarQ.n1(mVar.c(), mVar.d());
                        }
                    }
                    aVarO = new com.google.firebase.database.s.i0.a(com.google.firebase.database.u.i.d(nVarQ, iVarE.c()), false, false);
                }
            }
            boolean zJ = uVar2.j(iVarE);
            if (!zJ && !iVarE.g()) {
                com.google.firebase.database.s.h0.l.g(!v.this.f8946d.containsKey(iVarE), "View does not exist but we have a tag");
                w wVarL = v.this.L();
                v.this.f8946d.put(iVarE, wVarL);
                v.this.f8945c.put(wVarL, iVarE);
            }
            List<com.google.firebase.database.s.i0.d> listA = uVar2.a(this.f8950f, v.this.f8944b.h(lVarE), aVarO);
            if (!zJ && !z) {
                v.this.S(iVarE, uVar2.k(iVarE));
            }
            return listA;
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class c implements Callable<List<com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.i0.i f8951f;
        final /* synthetic */ com.google.firebase.database.s.i g;
        final /* synthetic */ com.google.firebase.database.b h;

        c(com.google.firebase.database.s.i0.i iVar, com.google.firebase.database.s.i iVar2, com.google.firebase.database.b bVar) {
            this.f8951f = iVar;
            this.g = iVar2;
            this.h = bVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<com.google.firebase.database.s.i0.e> call() {
            boolean z;
            com.google.firebase.database.s.l lVarE = this.f8951f.e();
            u uVar = (u) v.this.f8943a.n(lVarE);
            List<com.google.firebase.database.s.i0.e> arrayList = new ArrayList<>();
            if (uVar != null && (this.f8951f.f() || uVar.j(this.f8951f))) {
                com.google.firebase.database.s.h0.g<List<com.google.firebase.database.s.i0.i>, List<com.google.firebase.database.s.i0.e>> gVarI = uVar.i(this.f8951f, this.g, this.h);
                if (uVar.h()) {
                    v vVar = v.this;
                    vVar.f8943a = vVar.f8943a.w(lVarE);
                }
                List<com.google.firebase.database.s.i0.i> listA = gVarI.a();
                arrayList = gVarI.b();
                Iterator<com.google.firebase.database.s.i0.i> it = listA.iterator();
                loop0: while (true) {
                    while (true) {
                        if (!it.hasNext()) {
                            break loop0;
                        }
                        com.google.firebase.database.s.i0.i next = it.next();
                        v.this.f8948f.e(this.f8951f);
                        z = z || next.g();
                    }
                }
                com.google.firebase.database.s.h0.d dVarO = v.this.f8943a;
                boolean z2 = dVarO.getValue() != null && ((u) dVarO.getValue()).g();
                Iterator<com.google.firebase.database.u.b> it2 = lVarE.iterator();
                while (it2.hasNext()) {
                    dVarO = dVarO.o(it2.next());
                    z2 = z2 || (dVarO.getValue() != null && ((u) dVarO.getValue()).g());
                    if (z2 || dVarO.isEmpty()) {
                        break;
                    }
                }
                if (z && !z2) {
                    com.google.firebase.database.s.h0.d dVarB = v.this.f8943a.B(lVarE);
                    if (!dVarB.isEmpty()) {
                        for (com.google.firebase.database.s.i0.j jVar : v.this.J(dVarB)) {
                            o oVar = v.this.new o(jVar);
                            v.this.f8947e.a(v.this.M(jVar.g()), oVar.f8967b, oVar, oVar);
                        }
                    }
                }
                if (!z2 && !listA.isEmpty() && this.h == null) {
                    if (z) {
                        v.this.f8947e.b(v.this.M(this.f8951f), null);
                    } else {
                        for (com.google.firebase.database.s.i0.i iVar : listA) {
                            w wVarT = v.this.T(iVar);
                            com.google.firebase.database.s.h0.l.f(wVarT != null);
                            v.this.f8947e.b(v.this.M(iVar), wVarT);
                        }
                    }
                }
                v.this.R(listA);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class d implements com.google.firebase.database.s.h0.d.c<u, Void> {
        d() {
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(com.google.firebase.database.s.l lVar, u uVar, Void r5) {
            if (!lVar.isEmpty() && uVar.g()) {
                com.google.firebase.database.s.i0.i iVarG = uVar.e().g();
                v.this.f8947e.b(v.this.M(iVarG), v.this.T(iVarG));
                return null;
            }
            Iterator<com.google.firebase.database.s.i0.j> it = uVar.f().iterator();
            while (it.hasNext()) {
                com.google.firebase.database.s.i0.i iVarG2 = it.next().g();
                v.this.f8947e.b(v.this.M(iVarG2), v.this.T(iVarG2));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class e extends com.google.firebase.database.q.h.b<com.google.firebase.database.u.b, com.google.firebase.database.s.h0.d<u>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.u.n f8953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f8954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.f0.d f8955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f8956d;

        e(com.google.firebase.database.u.n nVar, d0 d0Var, com.google.firebase.database.s.f0.d dVar, List list) {
            this.f8953a = nVar;
            this.f8954b = d0Var;
            this.f8955c = dVar;
            this.f8956d = list;
        }

        @Override // com.google.firebase.database.q.h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.database.u.b bVar, com.google.firebase.database.s.h0.d<u> dVar) {
            com.google.firebase.database.u.n nVar = this.f8953a;
            com.google.firebase.database.u.n nVarF = nVar != null ? nVar.F(bVar) : null;
            d0 d0VarH = this.f8954b.h(bVar);
            com.google.firebase.database.s.f0.d dVarD = this.f8955c.d(bVar);
            if (dVarD != null) {
                this.f8956d.addAll(v.this.v(dVarD, dVar, nVarF, d0VarH));
            }
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class f implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f8958f;
        final /* synthetic */ com.google.firebase.database.s.l g;
        final /* synthetic */ com.google.firebase.database.u.n h;
        final /* synthetic */ long i;
        final /* synthetic */ com.google.firebase.database.u.n j;
        final /* synthetic */ boolean k;

        f(boolean z, com.google.firebase.database.s.l lVar, com.google.firebase.database.u.n nVar, long j, com.google.firebase.database.u.n nVar2, boolean z2) {
            this.f8958f = z;
            this.g = lVar;
            this.h = nVar;
            this.i = j;
            this.j = nVar2;
            this.k = z2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            if (this.f8958f) {
                v.this.f8948f.d(this.g, this.h, this.i);
            }
            v.this.f8944b.b(this.g, this.j, Long.valueOf(this.i), this.k);
            return !this.k ? Collections.emptyList() : v.this.x(new com.google.firebase.database.s.f0.f(com.google.firebase.database.s.f0.e.f8760d, this.g, this.j));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class g implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f8959f;
        final /* synthetic */ com.google.firebase.database.s.l g;
        final /* synthetic */ com.google.firebase.database.s.b h;
        final /* synthetic */ long i;
        final /* synthetic */ com.google.firebase.database.s.b j;

        g(boolean z, com.google.firebase.database.s.l lVar, com.google.firebase.database.s.b bVar, long j, com.google.firebase.database.s.b bVar2) {
            this.f8959f = z;
            this.g = lVar;
            this.h = bVar;
            this.i = j;
            this.j = bVar2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() throws Exception {
            if (this.f8959f) {
                v.this.f8948f.b(this.g, this.h, this.i);
            }
            v.this.f8944b.a(this.g, this.j, Long.valueOf(this.i));
            return v.this.x(new com.google.firebase.database.s.f0.c(com.google.firebase.database.s.f0.e.f8760d, this.g, this.j));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class h implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f8960f;
        final /* synthetic */ long g;
        final /* synthetic */ boolean h;
        final /* synthetic */ com.google.firebase.database.s.h0.a i;

        h(boolean z, long j, boolean z2, com.google.firebase.database.s.h0.a aVar) {
            this.f8960f = z;
            this.g = j;
            this.h = z2;
            this.i = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            if (this.f8960f) {
                v.this.f8948f.a(this.g);
            }
            y yVarI = v.this.f8944b.i(this.g);
            boolean zL = v.this.f8944b.l(this.g);
            if (yVarI.f() && !this.h) {
                Map<String, Object> mapC = r.c(this.i);
                if (yVarI.e()) {
                    v.this.f8948f.k(yVarI.c(), r.g(yVarI.b(), v.this, yVarI.c(), mapC));
                } else {
                    v.this.f8948f.m(yVarI.c(), r.f(yVarI.a(), v.this, yVarI.c(), mapC));
                }
            }
            if (!zL) {
                return Collections.emptyList();
            }
            com.google.firebase.database.s.h0.d dVarC = com.google.firebase.database.s.h0.d.c();
            if (yVarI.e()) {
                dVarC = dVarC.z(com.google.firebase.database.s.l.S(), Boolean.TRUE);
            } else {
                Iterator<Map.Entry<com.google.firebase.database.s.l, com.google.firebase.database.u.n>> it = yVarI.a().iterator();
                while (it.hasNext()) {
                    dVarC = dVarC.z(it.next().getKey(), Boolean.TRUE);
                }
            }
            return v.this.x(new com.google.firebase.database.s.f0.a(yVarI.c(), dVarC, this.h));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class i implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.l f8961f;
        final /* synthetic */ com.google.firebase.database.u.n g;

        i(com.google.firebase.database.s.l lVar, com.google.firebase.database.u.n nVar) {
            this.f8961f = lVar;
            this.g = nVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            v.this.f8948f.j(com.google.firebase.database.s.i0.i.a(this.f8961f), this.g);
            return v.this.x(new com.google.firebase.database.s.f0.f(com.google.firebase.database.s.f0.e.f8761e, this.f8961f, this.g));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class j implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Map f8962f;
        final /* synthetic */ com.google.firebase.database.s.l g;

        j(Map map, com.google.firebase.database.s.l lVar) {
            this.f8962f = map;
            this.g = lVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            com.google.firebase.database.s.b bVarO = com.google.firebase.database.s.b.o(this.f8962f);
            v.this.f8948f.n(this.g, bVarO);
            return v.this.x(new com.google.firebase.database.s.f0.c(com.google.firebase.database.s.f0.e.f8761e, this.g, bVarO));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class k implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.s.l f8963f;

        k(com.google.firebase.database.s.l lVar) {
            this.f8963f = lVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            v.this.f8948f.f(com.google.firebase.database.s.i0.i.a(this.f8963f));
            return v.this.x(new com.google.firebase.database.s.f0.b(com.google.firebase.database.s.f0.e.f8761e, this.f8963f));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class l implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f8964f;

        l(w wVar) {
            this.f8964f = wVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            com.google.firebase.database.s.i0.i iVarN = v.this.N(this.f8964f);
            if (iVarN == null) {
                return Collections.emptyList();
            }
            v.this.f8948f.f(iVarN);
            return v.this.C(iVarN, new com.google.firebase.database.s.f0.b(com.google.firebase.database.s.f0.e.a(iVarN.d()), com.google.firebase.database.s.l.S()));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    class m implements Callable<List<? extends com.google.firebase.database.s.i0.e>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w f8965f;
        final /* synthetic */ com.google.firebase.database.s.l g;
        final /* synthetic */ com.google.firebase.database.u.n h;

        m(w wVar, com.google.firebase.database.s.l lVar, com.google.firebase.database.u.n nVar) {
            this.f8965f = wVar;
            this.g = lVar;
            this.h = nVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<? extends com.google.firebase.database.s.i0.e> call() {
            com.google.firebase.database.s.i0.i iVarN = v.this.N(this.f8965f);
            if (iVarN == null) {
                return Collections.emptyList();
            }
            com.google.firebase.database.s.l lVarW = com.google.firebase.database.s.l.W(iVarN.e(), this.g);
            v.this.f8948f.j(lVarW.isEmpty() ? iVarN : com.google.firebase.database.s.i0.i.a(this.g), this.h);
            return v.this.C(iVarN, new com.google.firebase.database.s.f0.f(com.google.firebase.database.s.f0.e.a(iVarN.d()), lVarW, this.h));
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    public interface n {
        List<? extends com.google.firebase.database.s.i0.e> a(com.google.firebase.database.b bVar);
    }

    /* JADX INFO: compiled from: SyncTree.java */
    private class o implements com.google.firebase.database.r.g, n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.database.s.i0.j f8966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f8967b;

        public o(com.google.firebase.database.s.i0.j jVar) {
            this.f8966a = jVar;
            this.f8967b = v.this.T(jVar.g());
        }

        @Override // com.google.firebase.database.s.v.n
        public List<? extends com.google.firebase.database.s.i0.e> a(com.google.firebase.database.b bVar) {
            if (bVar == null) {
                com.google.firebase.database.s.i0.i iVarG = this.f8966a.g();
                w wVar = this.f8967b;
                return wVar != null ? v.this.B(wVar) : v.this.u(iVarG.e());
            }
            v.this.g.i("Listen at " + this.f8966a.g().e() + " failed: " + bVar.toString());
            return v.this.O(this.f8966a.g(), bVar);
        }

        @Override // com.google.firebase.database.r.g
        public com.google.firebase.database.r.a b() {
            com.google.firebase.database.u.d dVarB = com.google.firebase.database.u.d.b(this.f8966a.h());
            List<com.google.firebase.database.s.l> listE = dVarB.e();
            ArrayList arrayList = new ArrayList(listE.size());
            Iterator<com.google.firebase.database.s.l> it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().L());
            }
            return new com.google.firebase.database.r.a(arrayList, dVarB.d());
        }

        @Override // com.google.firebase.database.r.g
        public boolean c() {
            return com.google.firebase.database.s.h0.e.b(this.f8966a.h()) > 1024;
        }

        @Override // com.google.firebase.database.r.g
        public String d() {
            return this.f8966a.h().y();
        }
    }

    /* JADX INFO: compiled from: SyncTree.java */
    public interface p {
        void a(com.google.firebase.database.s.i0.i iVar, w wVar, com.google.firebase.database.r.g gVar, n nVar);

        void b(com.google.firebase.database.s.i0.i iVar, w wVar);
    }

    public v(com.google.firebase.database.s.g gVar, com.google.firebase.database.s.g0.e eVar, p pVar) {
        new HashSet();
        this.f8947e = pVar;
        this.f8948f = eVar;
        this.g = gVar.n("SyncTree");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<? extends com.google.firebase.database.s.i0.e> C(com.google.firebase.database.s.i0.i iVar, com.google.firebase.database.s.f0.d dVar) {
        com.google.firebase.database.s.l lVarE = iVar.e();
        u uVarN = this.f8943a.n(lVarE);
        com.google.firebase.database.s.h0.l.g(uVarN != null, "Missing sync point for query tag that we're tracking");
        return uVarN.b(dVar, this.f8944b.h(lVarE), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.google.firebase.database.s.i0.j> J(com.google.firebase.database.s.h0.d<u> dVar) {
        ArrayList arrayList = new ArrayList();
        K(dVar, arrayList);
        return arrayList;
    }

    private void K(com.google.firebase.database.s.h0.d<u> dVar, List<com.google.firebase.database.s.i0.j> list) {
        u value = dVar.getValue();
        if (value != null && value.g()) {
            list.add(value.e());
            return;
        }
        if (value != null) {
            list.addAll(value.f());
        }
        Iterator<Map.Entry<com.google.firebase.database.u.b, com.google.firebase.database.s.h0.d<u>>> it = dVar.q().iterator();
        while (it.hasNext()) {
            K(it.next().getValue(), list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public w L() {
        long j2 = this.h;
        this.h = 1 + j2;
        return new w(j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.firebase.database.s.i0.i M(com.google.firebase.database.s.i0.i iVar) {
        return (!iVar.g() || iVar.f()) ? iVar : com.google.firebase.database.s.i0.i.a(iVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.firebase.database.s.i0.i N(w wVar) {
        return this.f8945c.get(wVar);
    }

    private List<com.google.firebase.database.s.i0.e> Q(com.google.firebase.database.s.i0.i iVar, com.google.firebase.database.s.i iVar2, com.google.firebase.database.b bVar) {
        return (List) this.f8948f.i(new c(iVar, iVar2, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(List<com.google.firebase.database.s.i0.i> list) {
        for (com.google.firebase.database.s.i0.i iVar : list) {
            if (!iVar.g()) {
                w wVarT = T(iVar);
                com.google.firebase.database.s.h0.l.f(wVarT != null);
                this.f8946d.remove(iVar);
                this.f8945c.remove(wVarT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(com.google.firebase.database.s.i0.i iVar, com.google.firebase.database.s.i0.j jVar) {
        com.google.firebase.database.s.l lVarE = iVar.e();
        w wVarT = T(iVar);
        o oVar = new o(jVar);
        this.f8947e.a(M(iVar), wVarT, oVar, oVar);
        com.google.firebase.database.s.h0.d<u> dVarB = this.f8943a.B(lVarE);
        if (wVarT != null) {
            com.google.firebase.database.s.h0.l.g(!dVarB.getValue().g(), "If we're adding a query, it shouldn't be shadowed");
        } else {
            dVarB.l(new d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public w T(com.google.firebase.database.s.i0.i iVar) {
        return this.f8946d.get(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.google.firebase.database.s.i0.e> v(com.google.firebase.database.s.f0.d dVar, com.google.firebase.database.s.h0.d<u> dVar2, com.google.firebase.database.u.n nVar, d0 d0Var) {
        u value = dVar2.getValue();
        if (nVar == null && value != null) {
            nVar = value.d(com.google.firebase.database.s.l.S());
        }
        ArrayList arrayList = new ArrayList();
        dVar2.q().l(new e(nVar, d0Var, dVar, arrayList));
        if (value != null) {
            arrayList.addAll(value.b(dVar, d0Var, nVar));
        }
        return arrayList;
    }

    private List<com.google.firebase.database.s.i0.e> w(com.google.firebase.database.s.f0.d dVar, com.google.firebase.database.s.h0.d<u> dVar2, com.google.firebase.database.u.n nVar, d0 d0Var) {
        if (dVar.a().isEmpty()) {
            return v(dVar, dVar2, nVar, d0Var);
        }
        u value = dVar2.getValue();
        if (nVar == null && value != null) {
            nVar = value.d(com.google.firebase.database.s.l.S());
        }
        ArrayList arrayList = new ArrayList();
        com.google.firebase.database.u.b bVarU = dVar.a().U();
        com.google.firebase.database.s.f0.d dVarD = dVar.d(bVarU);
        com.google.firebase.database.s.h0.d<u> dVarC = dVar2.q().c(bVarU);
        if (dVarC != null && dVarD != null) {
            arrayList.addAll(w(dVarD, dVarC, nVar != null ? nVar.F(bVarU) : null, d0Var.h(bVarU)));
        }
        if (value != null) {
            arrayList.addAll(value.b(dVar, d0Var, nVar));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<com.google.firebase.database.s.i0.e> x(com.google.firebase.database.s.f0.d dVar) {
        return w(dVar, this.f8943a, null, this.f8944b.h(com.google.firebase.database.s.l.S()));
    }

    public List<? extends com.google.firebase.database.s.i0.e> A(com.google.firebase.database.s.l lVar, List<com.google.firebase.database.u.s> list) {
        u uVarN = this.f8943a.n(lVar);
        if (uVarN == null) {
            return Collections.emptyList();
        }
        com.google.firebase.database.s.i0.j jVarE = uVarN.e();
        if (jVarE == null) {
            return Collections.emptyList();
        }
        com.google.firebase.database.u.n nVarH = jVarE.h();
        Iterator<com.google.firebase.database.u.s> it = list.iterator();
        while (it.hasNext()) {
            nVarH = it.next().a(nVarH);
        }
        return z(lVar, nVarH);
    }

    public List<? extends com.google.firebase.database.s.i0.e> B(w wVar) {
        return (List) this.f8948f.i(new l(wVar));
    }

    public List<? extends com.google.firebase.database.s.i0.e> D(com.google.firebase.database.s.l lVar, Map<com.google.firebase.database.s.l, com.google.firebase.database.u.n> map, w wVar) {
        return (List) this.f8948f.i(new a(wVar, lVar, map));
    }

    public List<? extends com.google.firebase.database.s.i0.e> E(com.google.firebase.database.s.l lVar, com.google.firebase.database.u.n nVar, w wVar) {
        return (List) this.f8948f.i(new m(wVar, lVar, nVar));
    }

    public List<? extends com.google.firebase.database.s.i0.e> F(com.google.firebase.database.s.l lVar, List<com.google.firebase.database.u.s> list, w wVar) {
        com.google.firebase.database.s.i0.i iVarN = N(wVar);
        if (iVarN == null) {
            return Collections.emptyList();
        }
        com.google.firebase.database.s.h0.l.f(lVar.equals(iVarN.e()));
        u uVarN = this.f8943a.n(iVarN.e());
        com.google.firebase.database.s.h0.l.g(uVarN != null, "Missing sync point for query tag that we're tracking");
        com.google.firebase.database.s.i0.j jVarK = uVarN.k(iVarN);
        com.google.firebase.database.s.h0.l.g(jVarK != null, "Missing view for query tag that we're tracking");
        com.google.firebase.database.u.n nVarH = jVarK.h();
        Iterator<com.google.firebase.database.u.s> it = list.iterator();
        while (it.hasNext()) {
            nVarH = it.next().a(nVarH);
        }
        return E(lVar, nVarH, wVar);
    }

    public List<? extends com.google.firebase.database.s.i0.e> G(com.google.firebase.database.s.l lVar, com.google.firebase.database.s.b bVar, com.google.firebase.database.s.b bVar2, long j2, boolean z) {
        return (List) this.f8948f.i(new g(z, lVar, bVar, j2, bVar2));
    }

    public List<? extends com.google.firebase.database.s.i0.e> H(com.google.firebase.database.s.l lVar, com.google.firebase.database.u.n nVar, com.google.firebase.database.u.n nVar2, long j2, boolean z, boolean z2) {
        com.google.firebase.database.s.h0.l.g(z || !z2, "We shouldn't be persisting non-visible writes.");
        return (List) this.f8948f.i(new f(z2, lVar, nVar, j2, nVar2, z));
    }

    public com.google.firebase.database.u.n I(com.google.firebase.database.s.l lVar, List<Long> list) {
        com.google.firebase.database.s.h0.d<u> dVarO = this.f8943a;
        dVarO.getValue();
        com.google.firebase.database.s.l lVarS = com.google.firebase.database.s.l.S();
        com.google.firebase.database.u.n nVarD = null;
        com.google.firebase.database.s.l lVarX = lVar;
        do {
            com.google.firebase.database.u.b bVarU = lVarX.U();
            lVarX = lVarX.X();
            lVarS = lVarS.N(bVarU);
            com.google.firebase.database.s.l lVarW = com.google.firebase.database.s.l.W(lVarS, lVar);
            dVarO = bVarU != null ? dVarO.o(bVarU) : com.google.firebase.database.s.h0.d.c();
            u value = dVarO.getValue();
            if (value != null) {
                nVarD = value.d(lVarW);
            }
            if (lVarX.isEmpty()) {
                break;
            }
        } while (nVarD == null);
        return this.f8944b.d(lVar, nVarD, list, true);
    }

    public List<com.google.firebase.database.s.i0.e> O(com.google.firebase.database.s.i0.i iVar, com.google.firebase.database.b bVar) {
        return Q(iVar, null, bVar);
    }

    public List<com.google.firebase.database.s.i0.e> P(com.google.firebase.database.s.i iVar) {
        return Q(iVar.e(), iVar, null);
    }

    public List<? extends com.google.firebase.database.s.i0.e> s(long j2, boolean z, boolean z2, com.google.firebase.database.s.h0.a aVar) {
        return (List) this.f8948f.i(new h(z2, j2, z, aVar));
    }

    public List<? extends com.google.firebase.database.s.i0.e> t(com.google.firebase.database.s.i iVar) {
        return (List) this.f8948f.i(new b(iVar));
    }

    public List<? extends com.google.firebase.database.s.i0.e> u(com.google.firebase.database.s.l lVar) {
        return (List) this.f8948f.i(new k(lVar));
    }

    public List<? extends com.google.firebase.database.s.i0.e> y(com.google.firebase.database.s.l lVar, Map<com.google.firebase.database.s.l, com.google.firebase.database.u.n> map) {
        return (List) this.f8948f.i(new j(map, lVar));
    }

    public List<? extends com.google.firebase.database.s.i0.e> z(com.google.firebase.database.s.l lVar, com.google.firebase.database.u.n nVar) {
        return (List) this.f8948f.i(new i(lVar, nVar));
    }
}
