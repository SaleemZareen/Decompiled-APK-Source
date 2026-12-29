package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbm extends zzbt<Object, FindAutocompletePredictionsRequest> {
    zzbm(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, Locale locale, String str, boolean z, zzdr zzdrVar) {
        super(findAutocompletePredictionsRequest, locale, str, z, zzdrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbt
    public final Map<String, String> zze() {
        FindAutocompletePredictionsRequest findAutocompletePredictionsRequest = (FindAutocompletePredictionsRequest) zza();
        HashMap map = new HashMap();
        String query = findAutocompletePredictionsRequest.getQuery();
        zzbt.zza(map, "input", query == null ? null : query.replaceFirst("^\\s+", BuildConfig.FLAVOR).replaceFirst("\\s+$", " "), null);
        zzbt.zza(map, "types", zzcp.zza(findAutocompletePredictionsRequest.getTypeFilter()), null);
        zzbt.zza(map, "sessiontoken", findAutocompletePredictionsRequest.getSessionToken(), null);
        zzbt.zza(map, "origin", zzcn.zza(findAutocompletePredictionsRequest.getOrigin()), null);
        zzbt.zza(map, "locationbias", zzcn.zza(findAutocompletePredictionsRequest.getLocationBias()), null);
        zzbt.zza(map, "locationrestriction", zzcn.zza(findAutocompletePredictionsRequest.getLocationRestriction()), null);
        zzbt.zza(map, "components", zzcn.zza(findAutocompletePredictionsRequest.getCountries()), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzbt
    protected final String zzf() {
        return "autocomplete/json";
    }
}
