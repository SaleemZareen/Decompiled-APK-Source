package com.google.android.libraries.places.internal;

import com.android.volley.o.l;
import com.google.android.gms.tasks.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzac implements h {
    private final l zza;

    private zzac(l lVar) {
        this.zza = lVar;
    }

    static h zza(l lVar) {
        return new zzac(lVar);
    }

    @Override // com.google.android.gms.tasks.h
    public final void onCanceled() {
        this.zza.cancel();
    }
}
