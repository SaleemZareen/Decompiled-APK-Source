package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class t6 extends v6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f6464c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ t6(s6 s6Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.v6
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) s8.y(obj, j);
        if (list instanceof r6) {
            objUnmodifiableList = ((r6) list).a();
        } else {
            if (f6464c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof p7) && (list instanceof l6)) {
                l6 l6Var = (l6) list;
                if (l6Var.zza()) {
                    l6Var.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        s8.z(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.v6
    final <E> void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listM;
        List list3 = (List) s8.y(obj2, j);
        int size = list3.size();
        List list4 = (List) s8.y(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof r6) {
                listM = new q6(size);
            } else {
                listM = ((list4 instanceof p7) && (list4 instanceof l6)) ? ((l6) list4).m(size) : new ArrayList(size);
            }
            s8.z(obj, j, listM);
            list2 = listM;
        } else {
            if (f6464c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                s8.z(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof m8) {
                q6 q6Var = new q6(list4.size() + size);
                q6Var.addAll(q6Var.size(), (m8) list4);
                s8.z(obj, j, q6Var);
                list = q6Var;
            } else if ((list4 instanceof p7) && (list4 instanceof l6)) {
                l6 l6Var = (l6) list4;
                if (!l6Var.zza()) {
                    list2 = list4;
                    list2 = list4;
                    list2 = list4;
                    l6<E> l6VarM = l6Var.m(list4.size() + size);
                    s8.z(obj, j, l6VarM);
                    list2 = l6VarM;
                }
            }
            list2 = list;
        }
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        list2 = list4;
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        s8.z(obj, j, list3);
    }
}
