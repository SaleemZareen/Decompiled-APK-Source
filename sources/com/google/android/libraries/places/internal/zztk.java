package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zztk implements zztl {
    zztk() {
    }

    @Override // com.google.android.libraries.places.internal.zztl
    public final zztj<?, ?> zza(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.libraries.places.internal.zztl
    public final Map<?, ?> zzb(Object obj) {
        return (zzti) obj;
    }

    @Override // com.google.android.libraries.places.internal.zztl
    public final Object zzc(Object obj) {
        ((zzti) obj).zzb();
        return obj;
    }

    @Override // com.google.android.libraries.places.internal.zztl
    public final Object zza(Object obj, Object obj2) {
        zzti zztiVarZza = (zzti) obj;
        zzti zztiVar = (zzti) obj2;
        if (!zztiVar.isEmpty()) {
            if (!zztiVarZza.zzc()) {
                zztiVarZza = zztiVarZza.zza();
            }
            zztiVarZza.zza(zztiVar);
        }
        return zztiVarZza;
    }

    @Override // com.google.android.libraries.places.internal.zztl
    public final int zza(int i, Object obj, Object obj2) {
        zzti zztiVar = (zzti) obj;
        if (zztiVar.isEmpty()) {
            return 0;
        }
        Iterator it = zztiVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
