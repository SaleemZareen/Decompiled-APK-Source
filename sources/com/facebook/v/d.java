package com.facebook.v;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: AppEventCollection.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<a, o> f4047a = new HashMap<>();

    private synchronized o e(a aVar) {
        o oVar;
        oVar = this.f4047a.get(aVar);
        if (oVar == null) {
            Context contextE = com.facebook.h.e();
            oVar = new o(com.facebook.internal.a.h(contextE), g.c(contextE));
        }
        this.f4047a.put(aVar, oVar);
        return oVar;
    }

    public synchronized void a(a aVar, c cVar) {
        e(aVar).a(cVar);
    }

    public synchronized void b(n nVar) {
        if (nVar == null) {
            return;
        }
        for (a aVar : nVar.d()) {
            o oVarE = e(aVar);
            Iterator<c> it = nVar.c(aVar).iterator();
            while (it.hasNext()) {
                oVarE.a(it.next());
            }
        }
    }

    public synchronized o c(a aVar) {
        return this.f4047a.get(aVar);
    }

    public synchronized int d() {
        int iC;
        iC = 0;
        Iterator<o> it = this.f4047a.values().iterator();
        while (it.hasNext()) {
            iC += it.next().c();
        }
        return iC;
    }

    public synchronized Set<a> f() {
        return this.f4047a.keySet();
    }
}
