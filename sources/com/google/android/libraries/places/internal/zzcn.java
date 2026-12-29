package com.google.android.libraries.places.internal;

import android.location.Location;
import android.text.TextUtils;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.RectangularBounds;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzcn {
    private static final zzgn<zzp, String> zza = new zzgm().zza(zzp.NONE, "NONE").zza(zzp.PSK, "WPA_PSK").zza(zzp.EAP, "WPA_EAP").zza(zzp.OTHER, "SECURED_NONE").zza();

    public static String zza(zzgi<zzq> zzgiVar, int i) {
        zzft.zza(true, (Object) "maxLength must not be negative");
        StringBuilder sb = new StringBuilder();
        int size = zzgiVar.size();
        int i2 = 0;
        while (i2 < size) {
            zzq zzqVar = zzgiVar.get(i2);
            i2++;
            zzq zzqVar2 = zzqVar;
            String str = sb.length() > 0 ? "|" : BuildConfig.FLAVOR;
            String strValueOf = String.valueOf(zzfj.zza(",").zzb("=").zza(new StringBuilder(), new zzgm().zza("mac", zzqVar2.zza()).zza("strength_dbm", Integer.valueOf(zzqVar2.zzb())).zza("wifi_auth_type", zza.get(zzqVar2.zzc())).zza("is_connected", Boolean.valueOf(zzqVar2.zzd())).zza("frequency_mhz", Integer.valueOf(zzqVar2.zze())).zza().entrySet().iterator()).toString());
            String strConcat = strValueOf.length() != 0 ? str.concat(strValueOf) : new String(str);
            if (4000 < sb.length() + strConcat.length()) {
                break;
            }
            sb.append(strConcat);
        }
        return sb.toString();
    }

    public static String zzb(Location location) {
        if (location == null) {
            return null;
        }
        return zza(location.getLatitude(), location.getLongitude());
    }

    public static Integer zza(Location location) {
        if (location == null) {
            return null;
        }
        float accuracy = location.getAccuracy();
        if (!location.hasAccuracy() || accuracy <= 0.0f) {
            return null;
        }
        return Integer.valueOf(Math.round(accuracy * 100.0f));
    }

    public static String zza(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return zza(latLng.f6748f, latLng.g);
    }

    private static String zza(double d2, double d3) {
        return String.format(Locale.US, "%.15f,%.15f", Double.valueOf(d2), Double.valueOf(d3));
    }

    public static String zza(List<String> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (true) {
            String strConcat = null;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                String strValueOf = String.valueOf(next.toLowerCase(Locale.US));
                strConcat = strValueOf.length() != 0 ? "country:".concat(strValueOf) : new String("country:");
            }
            if (strConcat != null) {
                if (sb.length() != 0) {
                    sb.append('|');
                }
                sb.append(strConcat);
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    public static String zza(LocationBias locationBias) {
        if (locationBias == null) {
            return null;
        }
        if (locationBias instanceof RectangularBounds) {
            return zza((RectangularBounds) locationBias);
        }
        throw new AssertionError("Unknown LocationBias type.");
    }

    public static String zza(LocationRestriction locationRestriction) {
        if (locationRestriction == null) {
            return null;
        }
        if (locationRestriction instanceof RectangularBounds) {
            return zza((RectangularBounds) locationRestriction);
        }
        throw new AssertionError("Unknown LocationRestriction type.");
    }

    private static String zza(RectangularBounds rectangularBounds) {
        LatLng southwest = rectangularBounds.getSouthwest();
        double d2 = southwest.f6748f;
        double d3 = southwest.g;
        LatLng northeast = rectangularBounds.getNortheast();
        return String.format(Locale.US, "rectangle:%.15f,%.15f|%.15f,%.15f", Double.valueOf(d2), Double.valueOf(d3), Double.valueOf(northeast.f6748f), Double.valueOf(northeast.g));
    }
}
