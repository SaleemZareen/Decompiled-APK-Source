package com.google.android.libraries.places.internal;

import com.android.volley.o.k;
import com.google.android.gms.tasks.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzai implements h {
    private final k zza;

    private zzai(k kVar) {
        this.zza = kVar;
    }

    static h zza(k kVar) {
        return new zzai(kVar);
    }

    @Override // com.google.android.gms.tasks.h
    public final void onCanceled() {
        this.zza.cancel();
    }
}
