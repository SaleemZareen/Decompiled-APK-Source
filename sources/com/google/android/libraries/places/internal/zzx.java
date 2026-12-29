package com.google.android.libraries.places.internal;

import com.android.volley.VolleyError;
import com.android.volley.j;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.a;
import com.google.android.gms.tasks.k;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzx {
    private final j zza;
    private final zzal zzb;

    zzx(j jVar, zzal zzalVar) {
        this.zza = jVar;
        this.zzb = zzalVar;
    }

    public final <HttpJsonResponseT extends zzam<Object, ? extends Object>> com.google.android.gms.tasks.j<HttpJsonResponseT> zza(zzaj<Object, ? extends zzdc> zzajVar, final Class<HttpJsonResponseT> cls) {
        String strZzd = zzajVar.zzd();
        Map<String, String> mapZzc = zzajVar.zzc();
        a aVarZzb = zzajVar.zzb();
        final k kVar = aVarZzb != null ? new k(aVarZzb) : new k();
        zzab zzabVar = new zzab(this, 0, strZzd, null, new com.android.volley.k.b(this, cls, kVar) { // from class: com.google.android.libraries.places.internal.zzaa
            private final zzx zza;
            private final Class zzb;
            private final k zzc;

            {
                this.zza = this;
                this.zzb = cls;
                this.zzc = kVar;
            }

            @Override // com.android.volley.k.b
            public final void onResponse(Object obj) {
                this.zza.zza(this.zzb, this.zzc, (JSONObject) obj);
            }
        }, new com.android.volley.k.a(kVar) { // from class: com.google.android.libraries.places.internal.zzz
            private final k zza;

            {
                this.zza = kVar;
            }

            @Override // com.android.volley.k.a
            public final void onErrorResponse(VolleyError volleyError) {
                try {
                    this.zza.d(zzv.zza(volleyError));
                } catch (Error | RuntimeException e2) {
                    zzdk.zza(e2);
                    throw e2;
                }
            }
        }, mapZzc);
        if (aVarZzb != null) {
            aVarZzb.b(zzac.zza(zzabVar));
        }
        this.zza.a(zzabVar);
        return kVar.a();
    }

    final /* synthetic */ void zza(Class cls, k kVar, JSONObject jSONObject) {
        try {
            try {
                kVar.e((zzam) this.zzb.zza(jSONObject.toString(), cls));
            } catch (zzao e2) {
                kVar.d(new ApiException(new Status(8, e2.getMessage())));
            }
        } catch (Error | RuntimeException e3) {
            zzdk.zza(e3);
            throw e3;
        }
    }
}
