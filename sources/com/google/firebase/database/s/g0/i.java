package com.google.firebase.database.s.g0;

import com.google.firebase.database.s.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TrackedQueryManager.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.database.s.h0.i<Map<com.google.firebase.database.s.i0.h, h>> f8793f = new a();
    private static final com.google.firebase.database.s.h0.i<Map<com.google.firebase.database.s.i0.h, h>> g = new b();
    private static final com.google.firebase.database.s.h0.i<h> h = new c();
    private static final com.google.firebase.database.s.h0.i<h> i = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.database.s.h0.d<Map<com.google.firebase.database.s.i0.h, h>> f8794a = new com.google.firebase.database.s.h0.d<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.g0.f f8795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.t.c f8796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.database.s.h0.a f8797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f8798e;

    /* JADX INFO: compiled from: TrackedQueryManager.java */
    class a implements com.google.firebase.database.s.h0.i<Map<com.google.firebase.database.s.i0.h, h>> {
        a() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(Map<com.google.firebase.database.s.i0.h, h> map) {
            h hVar = map.get(com.google.firebase.database.s.i0.h.i);
            return hVar != null && hVar.f8791d;
        }
    }

    /* JADX INFO: compiled from: TrackedQueryManager.java */
    class b implements com.google.firebase.database.s.h0.i<Map<com.google.firebase.database.s.i0.h, h>> {
        b() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(Map<com.google.firebase.database.s.i0.h, h> map) {
            h hVar = map.get(com.google.firebase.database.s.i0.h.i);
            return hVar != null && hVar.f8792e;
        }
    }

    /* JADX INFO: compiled from: TrackedQueryManager.java */
    class c implements com.google.firebase.database.s.h0.i<h> {
        c() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(h hVar) {
            return !hVar.f8792e;
        }
    }

    /* JADX INFO: compiled from: TrackedQueryManager.java */
    class d implements com.google.firebase.database.s.h0.i<h> {
        d() {
        }

        @Override // com.google.firebase.database.s.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(h hVar) {
            return !i.h.a(hVar);
        }
    }

    /* JADX INFO: compiled from: TrackedQueryManager.java */
    class e implements com.google.firebase.database.s.h0.d.c<Map<com.google.firebase.database.s.i0.h, h>, Void> {
        e() {
        }

        @Override // com.google.firebase.database.s.h0.d.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(l lVar, Map<com.google.firebase.database.s.i0.h, h> map, Void r3) {
            Iterator<Map.Entry<com.google.firebase.database.s.i0.h, h>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                h value = it.next().getValue();
                if (!value.f8791d) {
                    i.this.s(value.b());
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: TrackedQueryManager.java */
    class f implements Comparator<h> {
        f(i iVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(h hVar, h hVar2) {
            return com.google.firebase.database.s.h0.l.b(hVar.f8790c, hVar2.f8790c);
        }
    }

    public i(com.google.firebase.database.s.g0.f fVar, com.google.firebase.database.t.c cVar, com.google.firebase.database.s.h0.a aVar) {
        this.f8798e = 0L;
        this.f8795b = fVar;
        this.f8796c = cVar;
        this.f8797d = aVar;
        r();
        for (h hVar : fVar.p()) {
            this.f8798e = Math.max(hVar.f8788a + 1, this.f8798e);
            d(hVar);
        }
    }

    private static void c(com.google.firebase.database.s.i0.i iVar) {
        com.google.firebase.database.s.h0.l.g(!iVar.g() || iVar.f(), "Can't have tracked non-default query that loads all data");
    }

    private void d(h hVar) {
        c(hVar.f8789b);
        Map<com.google.firebase.database.s.i0.h, h> mapN = this.f8794a.n(hVar.f8789b.e());
        if (mapN == null) {
            mapN = new HashMap<>();
            this.f8794a = this.f8794a.z(hVar.f8789b.e(), mapN);
        }
        h hVar2 = mapN.get(hVar.f8789b.d());
        com.google.firebase.database.s.h0.l.f(hVar2 == null || hVar2.f8788a == hVar.f8788a);
        mapN.put(hVar.f8789b.d(), hVar);
    }

    private static long e(com.google.firebase.database.s.g0.a aVar, long j) {
        return j - Math.min((long) Math.floor(j * (1.0f - aVar.b())), aVar.c());
    }

    private Set<Long> h(l lVar) {
        HashSet hashSet = new HashSet();
        Map<com.google.firebase.database.s.i0.h, h> mapN = this.f8794a.n(lVar);
        if (mapN != null) {
            for (h hVar : mapN.values()) {
                if (!hVar.f8789b.g()) {
                    hashSet.add(Long.valueOf(hVar.f8788a));
                }
            }
        }
        return hashSet;
    }

    private List<h> k(com.google.firebase.database.s.h0.i<h> iVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<l, Map<com.google.firebase.database.s.i0.h, h>>> it = this.f8794a.iterator();
        while (it.hasNext()) {
            for (h hVar : it.next().getValue().values()) {
                if (iVar.a(hVar)) {
                    arrayList.add(hVar);
                }
            }
        }
        return arrayList;
    }

    private boolean m(l lVar) {
        return this.f8794a.d(lVar, f8793f) != null;
    }

    private static com.google.firebase.database.s.i0.i o(com.google.firebase.database.s.i0.i iVar) {
        return iVar.g() ? com.google.firebase.database.s.i0.i.a(iVar.e()) : iVar;
    }

    private void r() {
        try {
            this.f8795b.f();
            this.f8795b.i(this.f8797d.a());
            this.f8795b.r();
        } finally {
            this.f8795b.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(h hVar) {
        d(hVar);
        this.f8795b.l(hVar);
    }

    private void v(com.google.firebase.database.s.i0.i iVar, boolean z) {
        h hVar;
        com.google.firebase.database.s.i0.i iVarO = o(iVar);
        h hVarI = i(iVarO);
        long jA = this.f8797d.a();
        if (hVarI != null) {
            hVar = hVarI.c(jA).a(z);
        } else {
            com.google.firebase.database.s.h0.l.g(z, "If we're setting the query to inactive, we should already be tracking it!");
            long j = this.f8798e;
            this.f8798e = 1 + j;
            hVar = new h(j, iVarO, jA, false, z);
        }
        s(hVar);
    }

    public long f() {
        return k(h).size();
    }

    public void g(l lVar) {
        h hVarB;
        if (m(lVar)) {
            return;
        }
        com.google.firebase.database.s.i0.i iVarA = com.google.firebase.database.s.i0.i.a(lVar);
        h hVarI = i(iVarA);
        if (hVarI == null) {
            long j = this.f8798e;
            this.f8798e = 1 + j;
            hVarB = new h(j, iVarA, this.f8797d.a(), true, false);
        } else {
            com.google.firebase.database.s.h0.l.g(!hVarI.f8791d, "This should have been handled above!");
            hVarB = hVarI.b();
        }
        s(hVarB);
    }

    public h i(com.google.firebase.database.s.i0.i iVar) {
        com.google.firebase.database.s.i0.i iVarO = o(iVar);
        Map<com.google.firebase.database.s.i0.h, h> mapN = this.f8794a.n(iVarO.e());
        if (mapN != null) {
            return mapN.get(iVarO.d());
        }
        return null;
    }

    public Set<com.google.firebase.database.u.b> j(l lVar) {
        com.google.firebase.database.s.h0.l.g(!n(com.google.firebase.database.s.i0.i.a(lVar)), "Path is fully complete.");
        HashSet hashSet = new HashSet();
        Set<Long> setH = h(lVar);
        if (!setH.isEmpty()) {
            hashSet.addAll(this.f8795b.t(setH));
        }
        for (Map.Entry<com.google.firebase.database.u.b, com.google.firebase.database.s.h0.d<Map<com.google.firebase.database.s.i0.h, h>>> entry : this.f8794a.B(lVar).q()) {
            com.google.firebase.database.u.b key = entry.getKey();
            com.google.firebase.database.s.h0.d<Map<com.google.firebase.database.s.i0.h, h>> value = entry.getValue();
            if (value.getValue() != null && f8793f.a(value.getValue())) {
                hashSet.add(key);
            }
        }
        return hashSet;
    }

    public boolean l(l lVar) {
        return this.f8794a.x(lVar, g) != null;
    }

    public boolean n(com.google.firebase.database.s.i0.i iVar) {
        Map<com.google.firebase.database.s.i0.h, h> mapN;
        if (m(iVar.e())) {
            return true;
        }
        return !iVar.g() && (mapN = this.f8794a.n(iVar.e())) != null && mapN.containsKey(iVar.d()) && mapN.get(iVar.d()).f8791d;
    }

    public g p(com.google.firebase.database.s.g0.a aVar) {
        List<h> listK = k(h);
        long jE = e(aVar, listK.size());
        g gVar = new g();
        if (this.f8796c.f()) {
            this.f8796c.b("Pruning old queries.  Prunable: " + listK.size() + " Count to prune: " + jE, new Object[0]);
        }
        Collections.sort(listK, new f(this));
        for (int i2 = 0; i2 < jE; i2++) {
            h hVar = listK.get(i2);
            gVar = gVar.d(hVar.f8789b.e());
            q(hVar.f8789b);
        }
        for (int i3 = (int) jE; i3 < listK.size(); i3++) {
            gVar = gVar.c(listK.get(i3).f8789b.e());
        }
        List<h> listK2 = k(i);
        if (this.f8796c.f()) {
            this.f8796c.b("Unprunable queries: " + listK2.size(), new Object[0]);
        }
        Iterator<h> it = listK2.iterator();
        while (it.hasNext()) {
            gVar = gVar.c(it.next().f8789b.e());
        }
        return gVar;
    }

    public void q(com.google.firebase.database.s.i0.i iVar) {
        com.google.firebase.database.s.i0.i iVarO = o(iVar);
        h hVarI = i(iVarO);
        com.google.firebase.database.s.h0.l.g(hVarI != null, "Query must exist to be removed.");
        this.f8795b.g(hVarI.f8788a);
        Map<com.google.firebase.database.s.i0.h, h> mapN = this.f8794a.n(iVarO.e());
        mapN.remove(iVarO.d());
        if (mapN.isEmpty()) {
            this.f8794a = this.f8794a.w(iVarO.e());
        }
    }

    public void t(l lVar) {
        this.f8794a.B(lVar).l(new e());
    }

    public void u(com.google.firebase.database.s.i0.i iVar) {
        v(iVar, true);
    }

    public void w(com.google.firebase.database.s.i0.i iVar) {
        h hVarI = i(o(iVar));
        if (hVarI == null || hVarI.f8791d) {
            return;
        }
        s(hVarI.b());
    }

    public void x(com.google.firebase.database.s.i0.i iVar) {
        v(iVar, false);
    }
}
