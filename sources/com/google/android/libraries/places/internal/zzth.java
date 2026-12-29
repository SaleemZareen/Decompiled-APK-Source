package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzth implements zztp {
    private zztp[] zza;

    zzth(zztp... zztpVarArr) {
        this.zza = zztpVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zztp
    public final boolean zza(Class<?> cls) {
        for (zztp zztpVar : this.zza) {
            if (zztpVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zztp
    public final zztm zzb(Class<?> cls) {
        for (zztp zztpVar : this.zza) {
            if (zztpVar.zza(cls)) {
                return zztpVar.zzb(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
