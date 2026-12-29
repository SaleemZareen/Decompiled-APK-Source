package com.google.firebase.database.s;

import java.util.Map;

/* JADX INFO: compiled from: SparseSnapshotTree.java */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.database.u.n f8937a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<com.google.firebase.database.u.b, t> f8938b = null;

    /* JADX INFO: compiled from: SparseSnapshotTree.java */
    class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f8939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f8940b;

        a(t tVar, l lVar, c cVar) {
            this.f8939a = lVar;
            this.f8940b = cVar;
        }

        @Override // com.google.firebase.database.s.t.b
        public void a(com.google.firebase.database.u.b bVar, t tVar) {
            tVar.b(this.f8939a.N(bVar), this.f8940b);
        }
    }

    /* JADX INFO: compiled from: SparseSnapshotTree.java */
    public interface b {
        void a(com.google.firebase.database.u.b bVar, t tVar);
    }

    /* JADX INFO: compiled from: SparseSnapshotTree.java */
    public interface c {
        void a(l lVar, com.google.firebase.database.u.n nVar);
    }

    public void a(b bVar) {
        Map<com.google.firebase.database.u.b, t> map = this.f8938b;
        if (map != null) {
            for (Map.Entry<com.google.firebase.database.u.b, t> entry : map.entrySet()) {
                bVar.a(entry.getKey(), entry.getValue());
            }
        }
    }

    public void b(l lVar, c cVar) {
        com.google.firebase.database.u.n nVar = this.f8937a;
        if (nVar != null) {
            cVar.a(lVar, nVar);
        } else {
            a(new a(this, lVar, cVar));
        }
    }
}
