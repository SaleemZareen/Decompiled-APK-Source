package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.android.volley.o.k;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzah extends k {
    private final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzah(zzad zzadVar, String str, com.android.volley.k.b bVar, int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, com.android.volley.k.a aVar, Map map) {
        super(str, bVar, 0, 0, scaleType, config, aVar);
        this.zza = map;
    }

    @Override // com.android.volley.i
    public final Map<String, String> getHeaders() {
        return this.zza;
    }
}
