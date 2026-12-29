package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzbc extends zzbt<Object, FetchPhotoRequest> {
    zzbc(FetchPhotoRequest fetchPhotoRequest, String str, boolean z, zzdr zzdrVar) {
        super(fetchPhotoRequest, null, str, z, zzdrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzbt
    public final Map<String, String> zze() {
        FetchPhotoRequest fetchPhotoRequest = (FetchPhotoRequest) zza();
        PhotoMetadata photoMetadata = fetchPhotoRequest.getPhotoMetadata();
        HashMap map = new HashMap();
        zzbt.zza(map, "maxheight", fetchPhotoRequest.getMaxHeight(), null);
        zzbt.zza(map, "maxwidth", fetchPhotoRequest.getMaxWidth(), null);
        map.put("photoreference", photoMetadata.zza());
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzbt
    protected final String zzf() {
        return "photo";
    }
}
