package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzft;
import com.google.android.libraries.places.internal.zzgr;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class LocalTime implements Parcelable, Comparable<LocalTime> {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static abstract class zza {
        zza() {
        }

        abstract zza zza(int i);

        abstract LocalTime zza();

        abstract zza zzb(int i);
    }

    public static LocalTime newInstance(int i, int i2) {
        try {
            LocalTime localTimeZza = new zzk().zza(i).zzb(i2).zza();
            int hours = localTimeZza.getHours();
            zzft.zza(zzgr.zza(0, 23).zzb(Integer.valueOf(hours)), "Hours must not be out-of-range: 0 to 23, but was: %s.", hours);
            int minutes = localTimeZza.getMinutes();
            zzft.zza(zzgr.zza(0, 59).zzb(Integer.valueOf(minutes)), "Minutes must not be out-of-range: 0 to 59, but was: %s.", minutes);
            return localTimeZza;
        } catch (IllegalStateException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalTime localTime) {
        int hours;
        int hours2;
        if (this == localTime) {
            return 0;
        }
        if (getHours() == localTime.getHours()) {
            hours = getMinutes();
            hours2 = localTime.getMinutes();
        } else {
            hours = getHours();
            hours2 = localTime.getHours();
        }
        return hours - hours2;
    }

    public abstract int getHours();

    public abstract int getMinutes();
}
