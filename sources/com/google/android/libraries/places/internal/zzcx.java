package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzcx implements zzcz {
    private Context zza;
    private zzdb zzb;
    private zzdj zzc;

    private zzcx() {
    }

    @Override // com.google.android.libraries.places.internal.zzcz
    public final zzcw zza() {
        zzvs.zza(this.zza, (Class<Context>) Context.class);
        zzvs.zza(this.zzb, (Class<zzdb>) zzdb.class);
        zzvs.zza(this.zzc, (Class<zzdj>) zzdj.class);
        return new zzcv(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.libraries.places.internal.zzcz
    public final /* synthetic */ zzcz zza(zzdj zzdjVar) {
        this.zzc = (zzdj) zzvs.zza(zzdjVar);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcz
    public final /* synthetic */ zzcz zza(zzdb zzdbVar) {
        this.zzb = (zzdb) zzvs.zza(zzdbVar);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzcz
    public final /* synthetic */ zzcz zza(Context context) {
        this.zza = (Context) zzvs.zza(context);
        return this;
    }
}
