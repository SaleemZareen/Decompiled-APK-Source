package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzs {
    private static final long zza = TimeUnit.MINUTES.toMicros(1);
    private final WifiManager zzb;
    private final zzb zzc;

    zzs(WifiManager wifiManager, zzb zzbVar) {
        this.zzb = wifiManager;
        this.zzc = zzbVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Multi-variable type inference failed */
    public final zzgi<zzq> zza() {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT < 17) {
            return zzgi.zza();
        }
        WifiManager wifiManager = this.zzb;
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            return zzgi.zza();
        }
        List<ScanResult> scanResults = this.zzb.getScanResults();
        if (scanResults == null || scanResults.isEmpty()) {
            return zzgi.zza();
        }
        zzgi zzgiVarZza = zzgi.zza((Comparator) zzgo.zza(zzr.zza), (Iterable) scanResults);
        ArrayList arrayList = new ArrayList();
        WifiInfo connectionInfo = this.zzb.getConnectionInfo();
        int size = zzgiVarZza.size();
        int i = 0;
        while (i < size) {
            E e2 = zzgiVarZza.get(i);
            i++;
            ScanResult scanResult = (ScanResult) e2;
            if (Build.VERSION.SDK_INT >= 17 && scanResult != null && !TextUtils.isEmpty(scanResult.SSID)) {
                boolean z3 = (this.zzc.zza() * 1000) - scanResult.timestamp > zza;
                String str = scanResult.SSID;
                if (str == null) {
                    throw new IllegalArgumentException("Null SSID.");
                }
                if (str.indexOf(95) >= 0) {
                    String lowerCase = str.toLowerCase(Locale.ENGLISH);
                    if (lowerCase.contains("_nomap") || lowerCase.contains("_optout")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                z = (z3 || z2) ? false : true;
            }
            if (z) {
                arrayList.add(new zzq(connectionInfo, scanResult));
            }
        }
        return zzgi.zza((Collection) arrayList);
    }

    static final /* synthetic */ int zza(ScanResult scanResult, ScanResult scanResult2) {
        return scanResult2.level - scanResult.level;
    }
}
