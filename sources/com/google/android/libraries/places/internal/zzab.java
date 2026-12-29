package com.google.android.libraries.places.internal;

import com.android.volley.k;
import com.android.volley.o.l;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzab extends l {
    private final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzab(zzx zzxVar, int i, String str, JSONObject jSONObject, k.b bVar, k.a aVar, Map map) {
        super(0, str, null, bVar, aVar);
        this.zza = map;
    }

    @Override // com.android.volley.i
    public final Map<String, String> getHeaders() {
        return this.zza;
    }
}
