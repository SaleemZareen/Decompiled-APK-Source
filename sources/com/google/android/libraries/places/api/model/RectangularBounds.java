package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RectangularBounds implements LocationBias, LocationRestriction {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
    static abstract class zza {
        zza() {
        }

        abstract zza zza(LatLng latLng);

        abstract RectangularBounds zza();

        abstract zza zzb(LatLng latLng);
    }

    public static RectangularBounds newInstance(LatLngBounds latLngBounds) {
        return new zzv().zza(latLngBounds.f6749f).zzb(latLngBounds.g).zza();
    }

    public abstract LatLng getNortheast();

    public abstract LatLng getSouthwest();

    public static RectangularBounds newInstance(LatLng latLng, LatLng latLng2) {
        return newInstance(new LatLngBounds(latLng, latLng2));
    }
}
