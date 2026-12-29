package com.google.android.gms.internal.vision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class v2 extends t2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f6650c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private v2() {
        super();
    }

    private static <L> List<L> e(Object obj, long j, int i) {
        Object obj2;
        List<L> listZza;
        List<L> listF = f(obj, j);
        if (listF.isEmpty()) {
            if (listF instanceof u2) {
                listZza = new r2(i);
            } else {
                listZza = ((listF instanceof v3) && (listF instanceof l2)) ? ((l2) listF).zza(i) : new ArrayList<>(i);
            }
            x4.j(obj, j, listZza);
            return listZza;
        }
        if (f6650c.isAssignableFrom(listF.getClass())) {
            ArrayList arrayList = new ArrayList(listF.size() + i);
            arrayList.addAll(listF);
            x4.j(obj, j, arrayList);
            obj2 = arrayList;
        } else {
            if (!(listF instanceof w4)) {
                if (!(listF instanceof v3) || !(listF instanceof l2)) {
                    return listF;
                }
                l2 l2Var = (l2) listF;
                if (l2Var.zza()) {
                    return listF;
                }
                l2 l2VarZza = l2Var.zza(listF.size() + i);
                x4.j(obj, j, l2VarZza);
                return l2VarZza;
            }
            r2 r2Var = new r2(listF.size() + i);
            r2Var.addAll((w4) listF);
            x4.j(obj, j, r2Var);
            obj2 = r2Var;
        }
        return (List<L>) obj2;
    }

    private static <E> List<E> f(Object obj, long j) {
        return (List) x4.F(obj, j);
    }

    @Override // com.google.android.gms.internal.vision.t2
    final <E> void b(Object obj, Object obj2, long j) {
        List listF = f(obj2, j);
        List listE = e(obj, j, listF.size());
        int size = listE.size();
        int size2 = listF.size();
        if (size > 0 && size2 > 0) {
            listE.addAll(listF);
        }
        if (size > 0) {
            listF = listE;
        }
        x4.j(obj, j, listF);
    }

    @Override // com.google.android.gms.internal.vision.t2
    final void d(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) x4.F(obj, j);
        if (list instanceof u2) {
            objUnmodifiableList = ((u2) list).zze();
        } else {
            if (f6650c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof v3) && (list instanceof l2)) {
                l2 l2Var = (l2) list;
                if (l2Var.zza()) {
                    l2Var.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        x4.j(obj, j, objUnmodifiableList);
    }
}
