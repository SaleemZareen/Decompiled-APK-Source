package com.google.android.libraries.places.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzdr {
    private final Context zza;

    public zzdr(Context context) {
        zzft.zza(context, "Context must not be null.");
        this.zza = context;
    }

    public final zzgn<String, String> zza() {
        String packageName = this.zza.getPackageName();
        String strZza = zzde.zza(this.zza.getPackageManager(), packageName);
        zzgm zzgmVar = new zzgm();
        if (packageName != null) {
            zzgmVar.zza("X-Android-Package", packageName);
        }
        if (strZza != null) {
            zzgmVar.zza("X-Android-Cert", strZza);
        }
        return zzgmVar.zza();
    }
}
