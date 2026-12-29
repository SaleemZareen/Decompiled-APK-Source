package com.google.android.libraries.places.internal;

import android.location.Location;
import android.os.Build;
import android.os.Looper;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.a;
import com.google.android.gms.location.b;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.e;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.k;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzk {
    private static final long zza;
    private static final long zzb;
    private static final long zzc;
    private final zzb zzd;
    private final a zze;
    private final zzcr zzf;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zza = timeUnit.toMillis(10L);
        zzb = timeUnit.toNanos(24L);
        zzc = timeUnit.toMillis(59L);
    }

    zzk(zzb zzbVar, a aVar, zzcr zzcrVar) {
        this.zzd = zzbVar;
        this.zze = aVar;
        this.zzf = zzcrVar;
    }

    public final j<Location> zza(final com.google.android.gms.tasks.a aVar) {
        return this.zzf.zza(this.zze.y(), aVar, zza, "Location timeout.").l(new c(this, aVar) { // from class: com.google.android.libraries.places.internal.zzj
            private final zzk zza;
            private final com.google.android.gms.tasks.a zzb;

            {
                this.zza = this;
                this.zzb = aVar;
            }

            @Override // com.google.android.gms.tasks.c
            public final Object then(j jVar) {
                return this.zza.zza(this.zzb, jVar);
            }
        });
    }

    final /* synthetic */ void zza(b bVar, k kVar, j jVar) {
        this.zze.z(bVar);
        this.zzf.zza(kVar);
    }

    static /* synthetic */ j zza(k kVar, j jVar) throws Exception {
        if (jVar.r()) {
            if (jVar.q()) {
                kVar.d(new ApiException(new Status(16, "Location request was cancelled. Please try again.")));
            } else if (!jVar.s()) {
                kVar.d(new ApiException(new Status(8, jVar.n().getMessage())));
            }
        }
        return jVar;
    }

    final /* synthetic */ j zza(com.google.android.gms.tasks.a aVar, j jVar) throws Exception {
        final k kVar;
        if (jVar.s()) {
            zzb zzbVar = this.zzd;
            Location location = (Location) jVar.o();
            boolean z = false;
            if (location != null && (Build.VERSION.SDK_INT < 17 || zzbVar.zzb() - location.getElapsedRealtimeNanos() <= zzb)) {
                z = true;
            }
            if (z) {
                return jVar;
            }
        }
        if (aVar != null) {
            kVar = new k(aVar);
        } else {
            kVar = new k();
        }
        LocationRequest locationRequestW1 = LocationRequest.W1();
        locationRequestW1.c2(100);
        long j = zza;
        locationRequestW1.Y1(j);
        locationRequestW1.a2(zzc);
        locationRequestW1.Z1(10L);
        locationRequestW1.b2(1);
        final zzo zzoVar = new zzo(this, kVar);
        this.zze.A(locationRequestW1, zzoVar, Looper.getMainLooper()).l(new c(this, kVar) { // from class: com.google.android.libraries.places.internal.zzm
            private final zzk zza;
            private final k zzb;

            {
                this.zza = this;
                this.zzb = kVar;
            }

            @Override // com.google.android.gms.tasks.c
            public final Object then(j jVar2) {
                return zzk.zza(this.zzb, jVar2);
            }
        });
        this.zzf.zza(kVar, j, "Location timeout.");
        kVar.a().b(new e(this, zzoVar, kVar) { // from class: com.google.android.libraries.places.internal.zzl
            private final zzk zza;
            private final b zzb;
            private final k zzc;

            {
                this.zza = this;
                this.zzb = zzoVar;
                this.zzc = kVar;
            }

            @Override // com.google.android.gms.tasks.e
            public final void onComplete(j jVar2) {
                this.zza.zza(this.zzb, this.zzc, jVar2);
            }
        });
        return kVar.a();
    }
}
