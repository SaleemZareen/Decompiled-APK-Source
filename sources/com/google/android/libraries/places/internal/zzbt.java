package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.internal.zzdc;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbt<TypeT, RequestT extends zzdc> extends zzaj<TypeT, RequestT> {
    private final Locale zza;
    private final String zzb;
    private final boolean zzc;
    private final zzdr zzd;

    protected zzbt(RequestT requestt, Locale locale, String str, boolean z, zzdr zzdrVar) {
        super(requestt);
        this.zza = locale;
        this.zzb = str;
        this.zzc = z;
        this.zzd = zzdrVar;
    }

    protected static void zza(Map<String, String> map, String str, Object obj, Object obj2) {
        String string = obj != null ? obj.toString() : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        map.put(str, string);
    }

    @Override // com.google.android.libraries.places.internal.zzaj
    protected final Map<String, String> zzc() {
        HashMap map = new HashMap();
        map.putAll(this.zzd.zza());
        String str = this.zzc ? ".compat" : BuildConfig.FLAVOR;
        map.put("X-Places-Android-Sdk", str.length() != 0 ? "2.4.0".concat(str) : new String("2.4.0"));
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzaj
    protected final String zzd() {
        return new zzcf(zzf(), this.zzb).zza(this.zza).zza(zze()).zza();
    }

    protected abstract Map<String, String> zze();

    protected abstract String zzf();
}
