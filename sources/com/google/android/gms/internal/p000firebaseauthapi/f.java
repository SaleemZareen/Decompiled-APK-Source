package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class f extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f5845c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ f(e eVar) {
        super(null);
    }

    private static <L> List<L> f(Object obj, long j, int i) {
        Object obj2;
        List<L> listM;
        List<L> list = (List) f1.w(obj, j);
        if (list.isEmpty()) {
            if (list instanceof d) {
                listM = new c(i);
            } else {
                listM = ((list instanceof a0) && (list instanceof gn)) ? ((gn) list).m(i) : new ArrayList<>(i);
            }
            f1.x(obj, j, listM);
            return listM;
        }
        if (f5845c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            f1.x(obj, j, arrayList);
            obj2 = arrayList;
        } else {
            if (!(list instanceof y0)) {
                if (!(list instanceof a0) || !(list instanceof gn)) {
                    return list;
                }
                gn gnVar = (gn) list;
                if (gnVar.zza()) {
                    return list;
                }
                gn gnVarM = gnVar.m(list.size() + i);
                f1.x(obj, j, gnVarM);
                return gnVarM;
            }
            c cVar = new c(list.size() + i);
            cVar.addAll(cVar.size(), (y0) list);
            f1.x(obj, j, cVar);
            obj2 = cVar;
        }
        return (List<L>) obj2;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h
    final <L> List<L> a(Object obj, long j) {
        return f(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h
    final void b(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) f1.w(obj, j);
        if (list instanceof d) {
            objUnmodifiableList = ((d) list).a();
        } else {
            if (f5845c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof a0) && (list instanceof gn)) {
                gn gnVar = (gn) list;
                if (gnVar.zza()) {
                    gnVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        f1.x(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h
    final <E> void c(Object obj, Object obj2, long j) {
        List list = (List) f1.w(obj2, j);
        List listF = f(obj, j, list.size());
        int size = listF.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listF.addAll(list);
        }
        if (size > 0) {
            list = listF;
        }
        f1.x(obj, j, list);
    }
}
