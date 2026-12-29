package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.VolleyError;
import com.android.volley.h;
import com.android.volley.j;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.a;
import com.google.android.gms.tasks.k;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzad {
    private final j zza;

    zzad(j jVar) {
        this.zza = jVar;
    }

    public final <HttpPhotoResponseT extends zzam<Object, ? extends Object>> com.google.android.gms.tasks.j<HttpPhotoResponseT> zza(zzaj<Object, ?> zzajVar, final zzan<HttpPhotoResponseT> zzanVar) {
        String strZzd = zzajVar.zzd();
        Map<String, String> mapZzc = zzajVar.zzc();
        a aVarZzb = zzajVar.zzb();
        final k kVar = aVarZzb != null ? new k(aVarZzb) : new k();
        zzah zzahVar = new zzah(this, strZzd, new com.android.volley.k.b(zzanVar, kVar) { // from class: com.google.android.libraries.places.internal.zzag
            private final zzan zza;
            private final k zzb;

            {
                this.zza = zzanVar;
                this.zzb = kVar;
            }

            @Override // com.android.volley.k.b
            public final void onResponse(Object obj) {
                zzan zzanVar2 = this.zza;
                k kVar2 = this.zzb;
                try {
                    zzanVar2.zza((Bitmap) obj);
                    kVar2.e(zzanVar2.zza());
                } catch (Error | RuntimeException e2) {
                    zzdk.zza(e2);
                    throw e2;
                }
            }
        }, 0, 0, ImageView.ScaleType.CENTER, Bitmap.Config.ARGB_8888, new com.android.volley.k.a(kVar) { // from class: com.google.android.libraries.places.internal.zzaf
            private final k zza;

            {
                this.zza = kVar;
            }

            @Override // com.android.volley.k.a
            public final void onErrorResponse(VolleyError volleyError) {
                ApiException apiExceptionZza;
                k kVar2 = this.zza;
                try {
                    h hVar = volleyError.f3022f;
                    if (hVar != null) {
                        int i = hVar.f3043a;
                        if (i != 400) {
                            apiExceptionZza = i != 403 ? zzv.zza(volleyError) : new ApiException(new Status(PlacesStatusCodes.REQUEST_DENIED, "The provided API key is invalid."));
                        } else {
                            apiExceptionZza = new ApiException(new Status(PlacesStatusCodes.INVALID_REQUEST, "The provided parameters are invalid (did you include a max width or height?)."));
                        }
                    }
                    kVar2.d(apiExceptionZza);
                } catch (Error | RuntimeException e2) {
                    zzdk.zza(e2);
                    throw e2;
                }
            }
        }, mapZzc);
        if (aVarZzb != null) {
            aVarZzb.b(zzai.zza(zzahVar));
        }
        this.zza.a(zzahVar);
        return kVar.a();
    }
}
