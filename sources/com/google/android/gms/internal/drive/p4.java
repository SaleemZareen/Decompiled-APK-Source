package com.google.android.gms.internal.drive;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class p4 extends n4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f5644c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private p4() {
        super();
    }

    private static <E> List<E> e(Object obj, long j) {
        return (List) o6.G(obj, j);
    }

    @Override // com.google.android.gms.internal.drive.n4
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) o6.G(obj, j);
        if (list instanceof l4) {
            objUnmodifiableList = ((l4) list).T0();
        } else {
            if (f5644c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof o5) && (list instanceof d4)) {
                d4 d4Var = (d4) list;
                if (d4Var.i()) {
                    d4Var.n0();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        o6.g(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.drive.n4
    final <E> void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listE0;
        List listE = e(obj2, j);
        int size = listE.size();
        List listE2 = e(obj, j);
        if (listE2.isEmpty()) {
            if (listE2 instanceof l4) {
                listE0 = new k4(size);
            } else {
                listE0 = ((listE2 instanceof o5) && (listE2 instanceof d4)) ? ((d4) listE2).e0(size) : new ArrayList(size);
            }
            o6.g(obj, j, listE0);
            list2 = listE0;
        } else {
            if (f5644c.isAssignableFrom(listE2.getClass())) {
                ArrayList arrayList = new ArrayList(listE2.size() + size);
                arrayList.addAll(listE2);
                o6.g(obj, j, arrayList);
                list = arrayList;
            } else if (listE2 instanceof l6) {
                k4 k4Var = new k4(listE2.size() + size);
                k4Var.addAll((l6) listE2);
                o6.g(obj, j, k4Var);
                list = k4Var;
            } else if ((listE2 instanceof o5) && (listE2 instanceof d4)) {
                d4 d4Var = (d4) listE2;
                if (!d4Var.i()) {
                    list2 = listE2;
                    list2 = listE2;
                    list2 = listE2;
                    d4<E> d4VarE0 = d4Var.e0(listE2.size() + size);
                    o6.g(obj, j, d4VarE0);
                    list2 = d4VarE0;
                }
            }
            list2 = list;
        }
        list2 = listE2;
        list2 = listE2;
        list2 = listE2;
        list2 = listE2;
        list2 = listE2;
        list2 = listE2;
        int size2 = list2.size();
        int size3 = listE.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listE);
        }
        if (size2 > 0) {
            listE = list2;
        }
        o6.g(obj, j, listE);
    }
}
