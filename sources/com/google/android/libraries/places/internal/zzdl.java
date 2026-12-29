package com.google.android.libraries.places.internal;

import android.content.Context;
import b.d.a.a.c;
import b.d.a.a.f;
import b.d.a.a.i.r;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdl implements zzdn {
    private final f<zzhh.zza> zza;

    public zzdl(Context context) {
        r.f(context.getApplicationContext());
        this.zza = r.c().h("cct").a("LE", zzhh.zza.class, zzdo.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzdn
    public final void zza(zzhh.zza zzaVar) {
        this.zza.a(c.d(zzaVar));
    }
}
