package com.google.firebase.database.u;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: RangeMerge.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.l f9046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.l f9047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f9048c;

    public s(com.google.firebase.database.r.k kVar) {
        List<String> listA = kVar.a();
        this.f9046a = listA != null ? new com.google.firebase.database.s.l(listA) : null;
        List<String> listB = kVar.b();
        this.f9047b = listB != null ? new com.google.firebase.database.s.l(listB) : null;
        this.f9048c = o.a(kVar.c());
    }

    private n b(com.google.firebase.database.s.l lVar, n nVar, n nVar2) {
        com.google.firebase.database.s.l lVar2 = this.f9046a;
        boolean z = true;
        int iCompareTo = lVar2 == null ? 1 : lVar.compareTo(lVar2);
        com.google.firebase.database.s.l lVar3 = this.f9047b;
        int iCompareTo2 = lVar3 == null ? -1 : lVar.compareTo(lVar3);
        com.google.firebase.database.s.l lVar4 = this.f9046a;
        boolean z2 = lVar4 != null && lVar.Q(lVar4);
        com.google.firebase.database.s.l lVar5 = this.f9047b;
        boolean z3 = lVar5 != null && lVar.Q(lVar5);
        if (iCompareTo > 0 && iCompareTo2 < 0 && !z3) {
            return nVar2;
        }
        if (iCompareTo > 0 && z3 && nVar2.C0()) {
            return nVar2;
        }
        if (iCompareTo > 0 && iCompareTo2 == 0) {
            com.google.firebase.database.s.h0.l.f(z3);
            com.google.firebase.database.s.h0.l.f(!nVar2.C0());
            return nVar.C0() ? g.Q() : nVar;
        }
        if (!z2 && !z3) {
            if (iCompareTo2 <= 0 && iCompareTo > 0) {
                z = false;
            }
            com.google.firebase.database.s.h0.l.f(z);
            return nVar;
        }
        HashSet hashSet = new HashSet();
        Iterator<m> it = nVar.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().c());
        }
        Iterator<m> it2 = nVar2.iterator();
        while (it2.hasNext()) {
            hashSet.add(it2.next().c());
        }
        ArrayList<b> arrayList = new ArrayList(hashSet.size() + 1);
        arrayList.addAll(hashSet);
        if (!nVar2.K().isEmpty() || !nVar.K().isEmpty()) {
            arrayList.add(b.p());
        }
        n nVarN1 = nVar;
        for (b bVar : arrayList) {
            n nVarF = nVar.F(bVar);
            n nVarB = b(lVar.N(bVar), nVar.F(bVar), nVar2.F(bVar));
            if (nVarB != nVarF) {
                nVarN1 = nVarN1.n1(bVar, nVarB);
            }
        }
        return nVarN1;
    }

    public n a(n nVar) {
        return b(com.google.firebase.database.s.l.S(), nVar, this.f9048c);
    }

    public String toString() {
        return "RangeMerge{optExclusiveStart=" + this.f9046a + ", optInclusiveEnd=" + this.f9047b + ", snap=" + this.f9048c + '}';
    }
}
