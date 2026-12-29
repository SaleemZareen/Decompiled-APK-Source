package com.google.android.gms.internal.clearcut;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class u1 extends s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f5501c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private u1() {
        super();
    }

    private static <E> List<E> e(Object obj, long j) {
        return (List) y3.M(obj, j);
    }

    @Override // com.google.android.gms.internal.clearcut.s1
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) y3.M(obj, j);
        if (list instanceof r1) {
            objUnmodifiableList = ((r1) list).i1();
        } else if (f5501c.isAssignableFrom(list.getClass())) {
            return;
        } else {
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        y3.i(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.clearcut.s1
    final <E> void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listE = e(obj2, j);
        int size = listE.size();
        List listE2 = e(obj, j);
        if (listE2.isEmpty()) {
            List q1Var = listE2 instanceof r1 ? new q1(size) : new ArrayList(size);
            y3.i(obj, j, q1Var);
            list2 = q1Var;
        } else {
            if (f5501c.isAssignableFrom(listE2.getClass())) {
                ArrayList arrayList = new ArrayList(listE2.size() + size);
                arrayList.addAll(listE2);
                list = arrayList;
            } else if (listE2 instanceof v3) {
                list2 = listE2;
                q1 q1Var2 = new q1(listE2.size() + size);
                q1Var2.addAll((v3) listE2);
                list = q1Var2;
            }
            y3.i(obj, j, list);
            list2 = list;
        }
        list2 = listE2;
        int size2 = list2.size();
        int size3 = listE.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listE);
        }
        if (size2 > 0) {
            listE = list2;
        }
        y3.i(obj, j, listE);
    }
}
