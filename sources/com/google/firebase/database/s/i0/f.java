package com.google.firebase.database.s.i0;

import com.google.firebase.database.u.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: EventGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f8847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.u.h f8848b;

    /* JADX INFO: compiled from: EventGenerator.java */
    class a implements Comparator<c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            com.google.firebase.database.s.h0.l.f((cVar.i() == null || cVar2.i() == null) ? false : true);
            return f.this.f8848b.compare(new m(cVar.i(), cVar.k().j()), new m(cVar2.i(), cVar2.k().j()));
        }
    }

    public f(i iVar) {
        this.f8847a = iVar;
        this.f8848b = iVar.c();
    }

    private Comparator<c> b() {
        return new a();
    }

    private d c(c cVar, com.google.firebase.database.s.i iVar, com.google.firebase.database.u.i iVar2) {
        if (!cVar.j().equals(e.a.VALUE) && !cVar.j().equals(e.a.CHILD_REMOVED)) {
            cVar = cVar.a(iVar2.l(cVar.i(), cVar.k().j(), this.f8848b));
        }
        return iVar.b(cVar, this.f8847a);
    }

    private void e(List<d> list, e.a aVar, List<c> list2, List<com.google.firebase.database.s.i> list3, com.google.firebase.database.u.i iVar) {
        ArrayList<c> arrayList = new ArrayList();
        for (c cVar : list2) {
            if (cVar.j().equals(aVar)) {
                arrayList.add(cVar);
            }
        }
        Collections.sort(arrayList, b());
        for (c cVar2 : arrayList) {
            for (com.google.firebase.database.s.i iVar2 : list3) {
                if (iVar2.i(aVar)) {
                    list.add(c(cVar2, iVar2, iVar));
                }
            }
        }
    }

    public List<d> d(List<c> list, com.google.firebase.database.u.i iVar, List<com.google.firebase.database.s.i> list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (c cVar : list) {
            if (cVar.j().equals(e.a.CHILD_CHANGED) && this.f8848b.d(cVar.l().j(), cVar.k().j())) {
                arrayList2.add(c.f(cVar.i(), cVar.k()));
            }
        }
        e(arrayList, e.a.CHILD_REMOVED, list, list2, iVar);
        e(arrayList, e.a.CHILD_ADDED, list, list2, iVar);
        e(arrayList, e.a.CHILD_MOVED, arrayList2, list2, iVar);
        e(arrayList, e.a.CHILD_CHANGED, list, list2, iVar);
        e(arrayList, e.a.VALUE, list, list2, iVar);
        return arrayList;
    }
}
