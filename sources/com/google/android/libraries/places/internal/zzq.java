package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzq {
    private final String zza;
    private final int zzb;
    private final zzp zzc;
    private final boolean zzd;
    private final int zze;

    public zzq(WifiInfo wifiInfo, ScanResult scanResult) {
        this(wifiInfo, scanResult.BSSID, scanResult.capabilities, scanResult.level, scanResult.frequency);
    }

    public final String zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final zzp zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final int zze() {
        return this.zze;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Illegal instructions before constructor call */
    private zzq(WifiInfo wifiInfo, String str, String str2, int i, int i2) {
        zzp zzpVar;
        if (TextUtils.isEmpty(str2)) {
            zzpVar = zzp.OTHER;
        } else {
            String upperCase = str2.toUpperCase();
            if (upperCase.equals("[ESS]") || upperCase.equals("[IBSS]")) {
                zzpVar = zzp.NONE;
            } else if (upperCase.matches(".*WPA[0-9]*-PSK.*")) {
                zzpVar = zzp.PSK;
            } else if (upperCase.matches(".*WPA[0-9]*-EAP.*")) {
                zzpVar = zzp.EAP;
            } else {
                zzpVar = zzp.OTHER;
            }
        }
        this(str, i, zzpVar, (wifiInfo == null || TextUtils.isEmpty(str) || !str.equalsIgnoreCase(wifiInfo.getBSSID())) ? false : true, i2);
    }

    private zzq(String str, int i, zzp zzpVar, boolean z, int i2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = zzpVar;
        this.zzd = z;
        this.zze = i2;
    }
}
