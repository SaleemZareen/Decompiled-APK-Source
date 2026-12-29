package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.a;
import com.google.android.libraries.places.internal.zzdc;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzaj<TypeT, RequestT extends zzdc> {
    private final RequestT zza;

    protected zzaj(RequestT requestt) {
        this.zza = requestt;
    }

    protected final RequestT zza() {
        return this.zza;
    }

    protected final a zzb() {
        return this.zza.getCancellationToken();
    }

    protected abstract Map<String, String> zzc();

    protected abstract String zzd();
}
