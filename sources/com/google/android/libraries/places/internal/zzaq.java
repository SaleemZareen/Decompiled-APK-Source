package com.google.android.libraries.places.internal;

import android.location.Location;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.i;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.m;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.PlacesClient;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaq implements PlacesClient {
    private final zzy zza;
    private final zzk zzb;
    private final zzs zzc;
    private final zzcy zzd;
    private final zzb zze;

    zzaq(zzy zzyVar, zzk zzkVar, zzs zzsVar, zzcy zzcyVar, zzb zzbVar) {
        this.zza = zzyVar;
        this.zzb = zzkVar;
        this.zzc = zzsVar;
        this.zzd = zzcyVar;
        this.zze = zzbVar;
    }

    private static void zza(zzh zzhVar, zzg zzgVar) {
        if (zzgVar != null) {
            zzf.zza().zza(zzgVar, zzh.zza(zzhVar, zzh.zza("Duration")));
        }
        zzf.zza().zza(zzhVar);
        zzf.zza().zzb(zzh.zza(zzhVar, zzh.zza("Battery")));
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final j<FetchPhotoResponse> fetchPhoto(final FetchPhotoRequest fetchPhotoRequest) {
        try {
            zzft.zza(fetchPhotoRequest, "Request must not be null.");
            final zzg zzgVarZzb = zzf.zza().zzb();
            return this.zza.zza(fetchPhotoRequest).j(new c(this, fetchPhotoRequest, zzgVarZzb) { // from class: com.google.android.libraries.places.internal.zzar
                private final zzaq zza;
                private final FetchPhotoRequest zzb;
                private final zzg zzc;

                {
                    this.zza = this;
                    this.zzb = fetchPhotoRequest;
                    this.zzc = zzgVarZzb;
                }

                @Override // com.google.android.gms.tasks.c
                public final Object then(j jVar) {
                    return this.zza.zza(this.zzb, this.zzc, jVar);
                }
            }).l(zzau.zza);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final j<FetchPlaceResponse> fetchPlace(final FetchPlaceRequest fetchPlaceRequest) {
        try {
            zzft.zza(fetchPlaceRequest, "Request must not be null.");
            final zzg zzgVarZzb = zzf.zza().zzb();
            return this.zza.zza(fetchPlaceRequest).j(new c(this, fetchPlaceRequest, zzgVarZzb) { // from class: com.google.android.libraries.places.internal.zzat
                private final zzaq zza;
                private final FetchPlaceRequest zzb;
                private final zzg zzc;

                {
                    this.zza = this;
                    this.zzb = fetchPlaceRequest;
                    this.zzc = zzgVarZzb;
                }

                @Override // com.google.android.gms.tasks.c
                public final Object then(j jVar) {
                    return this.zza.zza(this.zzb, this.zzc, jVar);
                }
            }).l(zzaw.zza);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final j<FindAutocompletePredictionsResponse> findAutocompletePredictions(final FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        try {
            zzft.zza(findAutocompletePredictionsRequest, "Request must not be null.");
            final zzg zzgVarZzb = zzf.zza().zzb();
            return this.zza.zza(findAutocompletePredictionsRequest).j(new c(this, findAutocompletePredictionsRequest, zzgVarZzb) { // from class: com.google.android.libraries.places.internal.zzap
                private final zzaq zza;
                private final FindAutocompletePredictionsRequest zzb;
                private final zzg zzc;

                {
                    this.zza = this;
                    this.zzb = findAutocompletePredictionsRequest;
                    this.zzc = zzgVarZzb;
                }

                @Override // com.google.android.gms.tasks.c
                public final Object then(j jVar) {
                    return this.zza.zza(this.zzb, this.zzc, jVar);
                }
            }).l(zzas.zza);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final j<FindCurrentPlaceResponse> findCurrentPlace(final FindCurrentPlaceRequest findCurrentPlaceRequest) {
        try {
            zzft.zza(findCurrentPlaceRequest, "Request must not be null.");
            final long jZza = this.zze.zza();
            final zzg zzgVarZzb = zzf.zza().zzb();
            return this.zzb.zza(findCurrentPlaceRequest.getCancellationToken()).t(new i(this, findCurrentPlaceRequest) { // from class: com.google.android.libraries.places.internal.zzav
                private final zzaq zza;
                private final FindCurrentPlaceRequest zzb;

                {
                    this.zza = this;
                    this.zzb = findCurrentPlaceRequest;
                }

                @Override // com.google.android.gms.tasks.i
                public final j then(Object obj) {
                    return this.zza.zza(this.zzb, (Location) obj);
                }
            }).j(new c(this, findCurrentPlaceRequest, jZza, zzgVarZzb) { // from class: com.google.android.libraries.places.internal.zzay
                private final zzaq zza;
                private final FindCurrentPlaceRequest zzb;
                private final long zzc;
                private final zzg zzd;

                {
                    this.zza = this;
                    this.zzb = findCurrentPlaceRequest;
                    this.zzc = jZza;
                    this.zzd = zzgVarZzb;
                }

                @Override // com.google.android.gms.tasks.c
                public final Object then(j jVar) {
                    return this.zza.zza(this.zzb, this.zzc, this.zzd, jVar);
                }
            }).l(zzax.zza);
        } catch (Error | RuntimeException e2) {
            zzdk.zza(e2);
            throw e2;
        }
    }

    final /* synthetic */ FindCurrentPlaceResponse zza(FindCurrentPlaceRequest findCurrentPlaceRequest, long j, zzg zzgVar, j jVar) throws Exception {
        this.zzd.zza(findCurrentPlaceRequest, jVar, j, this.zze.zza());
        zza(zzh.zza("FindCurrentPlace"), zzgVar);
        return (FindCurrentPlaceResponse) jVar.o();
    }

    final /* synthetic */ j zza(FindCurrentPlaceRequest findCurrentPlaceRequest, Location location) throws Exception {
        return this.zza.zza(findCurrentPlaceRequest, location, this.zzc.zza());
    }

    final /* synthetic */ FetchPlaceResponse zza(FetchPlaceRequest fetchPlaceRequest, zzg zzgVar, j jVar) throws Exception {
        this.zzd.zza(fetchPlaceRequest);
        zza(zzh.zza("FetchPlace"), zzgVar);
        return (FetchPlaceResponse) jVar.o();
    }

    final /* synthetic */ FetchPhotoResponse zza(FetchPhotoRequest fetchPhotoRequest, zzg zzgVar, j jVar) throws Exception {
        this.zzd.zza(fetchPhotoRequest);
        zza(zzh.zza("FetchPhoto"), zzgVar);
        return (FetchPhotoResponse) jVar.o();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest, zzg zzgVar, j jVar) throws Exception {
        this.zzd.zza(findAutocompletePredictionsRequest);
        zza(zzh.zza("FindAutocompletePredictions"), zzgVar);
        return (FindAutocompletePredictionsResponse) jVar.o();
    }

    static final /* synthetic */ j zza(j jVar) {
        ApiException apiException;
        Exception excN = jVar.n();
        if (excN == null) {
            return jVar;
        }
        if (excN instanceof ApiException) {
            apiException = (ApiException) excN;
        } else {
            apiException = new ApiException(new Status(13, excN.toString()));
        }
        return m.e(apiException);
    }
}
