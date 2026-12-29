package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class k2 extends o2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f5291c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ k2(j2 j2Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.o2
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) n4.f(obj, j);
        if (list instanceof i2) {
            objUnmodifiableList = ((i2) list).zze();
        } else {
            if (f5291c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof i3) && (list instanceof e2)) {
                e2 e2Var = (e2) list;
                if (e2Var.zzc()) {
                    e2Var.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        n4.p(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.auth.o2
    final void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listG;
        List list3 = (List) n4.f(obj2, j);
        int size = list3.size();
        List list4 = (List) n4.f(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof i2) {
                listG = new h2(size);
            } else {
                listG = ((list4 instanceof i3) && (list4 instanceof e2)) ? ((e2) list4).g(size) : new ArrayList(size);
            }
            n4.p(obj, j, listG);
            list2 = listG;
        } else {
            if (f5291c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                n4.p(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof i4) {
                h2 h2Var = new h2(list4.size() + size);
                h2Var.addAll(h2Var.size(), (i4) list4);
                n4.p(obj, j, h2Var);
                list = h2Var;
            } else if ((list4 instanceof i3) && (list4 instanceof e2)) {
                e2 e2Var = (e2) list4;
                if (!e2Var.zzc()) {
                    list2 = list4;
                    list2 = list4;
                    list2 = list4;
                    e2 e2VarG = e2Var.g(list4.size() + size);
                    n4.p(obj, j, e2VarG);
                    list2 = e2VarG;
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
        n4.p(obj, j, list3);
    }
}
