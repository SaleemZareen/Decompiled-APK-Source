package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbd implements zzan<zzbb> {
    private Bitmap zza;

    @Override // com.google.android.libraries.places.internal.zzan
    public final zzan<zzbb> zza(Bitmap bitmap) {
        this.zza = bitmap;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzan
    public final /* synthetic */ zzam zza() {
        zzft.zzb(this.zza != null, "Photo must be set to non-null value.");
        return new zzbb(this.zza);
    }
}
