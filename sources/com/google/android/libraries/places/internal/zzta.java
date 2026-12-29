package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzta extends zzsy {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzta() {
        super();
    }

    private static <E> List<E> zzb(Object obj, long j) {
        return (List) zzvc.zzf(obj, j);
    }

    @Override // com.google.android.libraries.places.internal.zzsy
    final void zza(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzvc.zzf(obj, j);
        if (list instanceof zzsz) {
            objUnmodifiableList = ((zzsz) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzub) && (list instanceof zzsp)) {
                zzsp zzspVar = (zzsp) list;
                if (zzspVar.zza()) {
                    zzspVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzvc.zza(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.libraries.places.internal.zzsy
    final <E> void zza(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listZzb;
        List listZzb2 = zzb(obj2, j);
        int size = listZzb2.size();
        List listZzb3 = zzb(obj, j);
        if (listZzb3.isEmpty()) {
            if (listZzb3 instanceof zzsz) {
                listZzb = new zzsw(size);
            } else if ((listZzb3 instanceof zzub) && (listZzb3 instanceof zzsp)) {
                listZzb = ((zzsp) listZzb3).zzb(size);
            } else {
                listZzb = new ArrayList(size);
            }
            zzvc.zza(obj, j, listZzb);
            list2 = listZzb;
        } else {
            if (zza.isAssignableFrom(listZzb3.getClass())) {
                ArrayList arrayList = new ArrayList(listZzb3.size() + size);
                arrayList.addAll(listZzb3);
                zzvc.zza(obj, j, arrayList);
                list = arrayList;
            } else if (listZzb3 instanceof zzvb) {
                zzsw zzswVar = new zzsw(listZzb3.size() + size);
                zzswVar.addAll((zzvb) listZzb3);
                zzvc.zza(obj, j, zzswVar);
                list = zzswVar;
            } else if ((listZzb3 instanceof zzub) && (listZzb3 instanceof zzsp)) {
                zzsp zzspVar = (zzsp) listZzb3;
                if (!zzspVar.zza()) {
                    list2 = listZzb3;
                    list2 = listZzb3;
                    list2 = listZzb3;
                    zzsp<E> zzspVarZzb = zzspVar.zzb(listZzb3.size() + size);
                    zzvc.zza(obj, j, zzspVarZzb);
                    list2 = zzspVarZzb;
                }
            }
            list2 = list;
        }
        list2 = listZzb3;
        list2 = listZzb3;
        list2 = listZzb3;
        list2 = listZzb3;
        list2 = listZzb3;
        list2 = listZzb3;
        int size2 = list2.size();
        int size3 = listZzb2.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listZzb2);
        }
        if (size2 > 0) {
            listZzb2 = list2;
        }
        zzvc.zza(obj, j, listZzb2);
    }
}
