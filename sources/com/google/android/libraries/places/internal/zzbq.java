package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbq extends zzbt<Object, FindCurrentPlaceRequest> {
    private final Location zza;
    private final zzgi<zzq> zzb;

    zzbq(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location, zzgi<zzq> zzgiVar, Locale locale, String str, boolean z, zzdr zzdrVar) {
        super(findCurrentPlaceRequest, locale, str, z, zzdrVar);
        this.zza = location;
        this.zzb = zzgiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbt
    public final Map<String, String> zze() {
        FindCurrentPlaceRequest findCurrentPlaceRequest = (FindCurrentPlaceRequest) zza();
        HashMap map = new HashMap();
        zzbt.zza(map, "location", zzcn.zzb(this.zza), null);
        zzbt.zza(map, "wifiaccesspoints", zzcn.zza(this.zzb, 4000), null);
        zzbt.zza(map, "precision", zzcn.zza(this.zza), null);
        zzbt.zza(map, "timestamp", Long.valueOf(this.zza.getTime()), null);
        zzbt.zza(map, "fields", zzcm.zzb(findCurrentPlaceRequest.getPlaceFields()), null);
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzbt
    protected final String zzf() {
        return "findplacefromuserlocation/json";
    }
}
