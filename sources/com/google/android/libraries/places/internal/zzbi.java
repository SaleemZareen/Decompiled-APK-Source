package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbi extends zzbt<Object, FetchPlaceRequest> {
    zzbi(FetchPlaceRequest fetchPlaceRequest, Locale locale, String str, boolean z, zzdr zzdrVar) {
        super(fetchPlaceRequest, locale, str, z, zzdrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbt
    public final Map<String, String> zze() {
        FetchPlaceRequest fetchPlaceRequest = (FetchPlaceRequest) zza();
        HashMap map = new HashMap();
        zzbt.zza(map, "placeid", fetchPlaceRequest.getPlaceId(), null);
        zzbt.zza(map, "sessiontoken", fetchPlaceRequest.getSessionToken(), null);
        zzbt.zza(map, "fields", zzcm.zzb(fetchPlaceRequest.getPlaceFields()), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzbt
    protected final String zzf() {
        return "details/json";
    }
}
