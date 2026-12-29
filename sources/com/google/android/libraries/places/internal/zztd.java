package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zztd extends zzsy {
    private zztd() {
        super();
    }

    private static <E> zzsp<E> zzb(Object obj, long j) {
        return (zzsp) zzvc.zzf(obj, j);
    }

    @Override // com.google.android.libraries.places.internal.zzsy
    final void zza(Object obj, long j) {
        zzb(obj, j).zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzsy
    final <E> void zza(Object obj, Object obj2, long j) {
        zzsp zzspVarZzb = zzb(obj, j);
        zzsp zzspVarZzb2 = zzb(obj2, j);
        int size = zzspVarZzb.size();
        int size2 = zzspVarZzb2.size();
        if (size > 0 && size2 > 0) {
            if (!zzspVarZzb.zza()) {
                zzspVarZzb = zzspVarZzb.zzb(size2 + size);
            }
            zzspVarZzb.addAll(zzspVarZzb2);
        }
        if (size > 0) {
            zzspVarZzb2 = zzspVarZzb;
        }
        zzvc.zza(obj, j, zzspVarZzb2);
    }
}
