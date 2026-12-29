package org.apache.http.conn.r;

/* JADX INFO: compiled from: BasicRouteDirector.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements c {
    @Override // org.apache.http.conn.r.c
    public int a(e eVar, e eVar2) {
        org.apache.http.j0.a.i(eVar, "Planned route");
        if (eVar2 == null || eVar2.a() < 1) {
            return c(eVar);
        }
        return eVar.a() > 1 ? d(eVar, eVar2) : b(eVar, eVar2);
    }

    protected int b(e eVar, e eVar2) {
        if (eVar2.a() <= 1 && eVar.h().equals(eVar2.h()) && eVar.c() == eVar2.c()) {
            return (eVar.d() == null || eVar.d().equals(eVar2.d())) ? 0 : -1;
        }
        return -1;
    }

    protected int c(e eVar) {
        return eVar.a() > 1 ? 2 : 1;
    }

    protected int d(e eVar, e eVar2) {
        int iA;
        int iA2;
        if (eVar2.a() <= 1 || !eVar.h().equals(eVar2.h()) || (iA = eVar.a()) < (iA2 = eVar2.a())) {
            return -1;
        }
        for (int i = 0; i < iA2 - 1; i++) {
            if (!eVar.g(i).equals(eVar2.g(i))) {
                return -1;
            }
        }
        if (iA > iA2) {
            return 4;
        }
        if ((eVar2.e() && !eVar.e()) || (eVar2.i() && !eVar.i())) {
            return -1;
        }
        if (eVar.e() && !eVar2.e()) {
            return 3;
        }
        if (!eVar.i() || eVar2.i()) {
            return eVar.c() != eVar2.c() ? -1 : 0;
        }
        return 5;
    }
}
