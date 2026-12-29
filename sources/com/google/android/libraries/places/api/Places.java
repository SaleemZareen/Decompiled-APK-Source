package com.google.android.libraries.places.api;

import android.content.Context;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzcv;
import com.google.android.libraries.places.internal.zzdb;
import com.google.android.libraries.places.internal.zzdj;
import com.google.android.libraries.places.internal.zzdk;
import com.google.android.libraries.places.internal.zzft;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Places {
    private static final zzdb zza = new zzdb();

    private Places() {
    }

    public static synchronized PlacesClient createClient(Context context) {
        try {
            zzft.zza(context, "Context must not be null.");
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
        return zza(context, zzdj.zza(context).zzb());
    }

    public static synchronized void deinitialize() {
        zza.zze();
    }

    public static void initialize(Context context, String str) {
        try {
            zza(context, str, null, false);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    public static synchronized boolean isInitialized() {
        try {
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
        return zza.zzd();
    }

    private static synchronized void zza(Context context, String str, Locale locale, boolean z) {
        try {
            zzft.zza(context, "Application context must not be null.");
            zzft.zza(str, "API Key must not be null.");
            zzft.zza(!str.isEmpty(), "API Key must not be empty.");
            zzdk.zza(context.getApplicationContext(), false);
            zza.zza(str, locale, false);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    public static synchronized void initialize(Context context, String str, Locale locale) {
        try {
            zza(context, str, locale, false);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    public static synchronized PlacesClient zza(Context context, zzdj zzdjVar) {
        try {
            zzft.zza(context, "Context must not be null.");
            zzft.zza(zzdjVar, "ClientProfile must not be null.");
            zzft.zzb(isInitialized(), "Places must be initialized first.");
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
        return zzcv.zza().zza(context).zza(zza).zza(zzdjVar).zza().zzb();
    }
}
