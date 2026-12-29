package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzrv extends zzrw<zzsf.zze> {
    zzrv() {
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    final boolean zza(zzto zztoVar) {
        return zztoVar instanceof zzsf.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    final zzrx<zzsf.zze> zzb(Object obj) {
        zzsf.zzb zzbVar = (zzsf.zzb) obj;
        if (zzbVar.zzc.zzc()) {
            zzbVar.zzc = (zzrx) zzbVar.zzc.clone();
        }
        return zzbVar.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    final zzrx<zzsf.zze> zza(Object obj) {
        return ((zzsf.zzb) obj).zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.libraries.places.internal.zzrw
    final void zza(zzvq zzvqVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }
}
