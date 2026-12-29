package com.google.android.libraries.places.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.j;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzt implements zzcy {
    private final zzdn zza;
    private final zzdj zzb;
    private final zzds zzc;

    zzt(zzdn zzdnVar, zzdj zzdjVar, zzds zzdsVar) {
        this.zza = zzdnVar;
        this.zzb = zzdjVar;
        this.zzc = zzdsVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zza(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest) {
        zzmq.zzk.zza zzaVarZza = zzmq.zzk.zza();
        if (findAutocompletePredictionsRequest.getTypeFilter() != null) {
            zzaVarZza.zza(zzcp.zza(findAutocompletePredictionsRequest.getTypeFilter()));
        }
        zzmq.zzk zzkVar = (zzmq.zzk) ((zzsf) zzaVarZza.zzg());
        zzmq.zzo.zza zzaVarZza2 = zzmq.zzo.zza();
        if (zzkVar != null) {
            zzaVarZza2.zza(zzkVar);
        }
        zzmq.zzs.zza zzaVarZza3 = zzdq.zza(this.zzb).zza(zzmq.zzs.zzc.PLACES_QUERY).zza((zzmq.zzah) ((zzsf) zza().zza(zzmq.zzah.zza.AUTOCOMPLETE).zza((zzmq.zzo) ((zzsf) zzaVarZza2.zzg())).zzg()));
        if (findAutocompletePredictionsRequest.getSessionToken() != null) {
            zzaVarZza3.zza(findAutocompletePredictionsRequest.getSessionToken().toString());
        }
        zza((zzmq.zzs) ((zzsf) zzaVarZza3.zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zzb(j<FetchPlaceResponse> jVar, long j, long j2) {
        zza((zzmq.zzi) ((zzsf) zzmq.zzi.zza().zza(zzmq.zzi.zzd.GET_PLACE_BY_ID).zza((zzmq.zzf) ((zzsf) zzmq.zzf.zza().zza(1).zzb(jVar.s() ? 1 : 0).zzg())).zza(zza(jVar)).zza((int) (j2 - j)).zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zzc(j<FindCurrentPlaceResponse> jVar, long j, long j2) {
        zza((zzmq.zzi) ((zzsf) zzmq.zzi.zza().zza(zzmq.zzi.zzd.ESTIMATE_PLACES_BY_LOCATION).zza((zzmq.zzb) ((zzsf) zzmq.zzb.zza().zza(jVar.s() ? jVar.o().getPlaceLikelihoods().size() : 0).zzg())).zza(zza(jVar)).zza((int) (j2 - j)).zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zzd(j<FetchPhotoResponse> jVar, long j, long j2) {
        zza((zzmq.zzi) ((zzsf) zzmq.zzi.zza().zza(zzmq.zzi.zzd.GET_PHOTO).zza(zza(jVar)).zza((int) (j2 - j)).zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zza(j<FindAutocompletePredictionsResponse> jVar, long j, long j2) {
        zza((zzmq.zzi) ((zzsf) zzmq.zzi.zza().zza(zzmq.zzi.zzd.GET_AUTOCOMPLETE_PREDICTIONS).zza((zzmq.zzd) ((zzsf) zzmq.zzd.zza().zza(jVar.s() ? jVar.o().getAutocompletePredictions().size() : 0).zzg())).zza(zza(jVar)).zza((int) (j2 - j)).zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zza(FetchPlaceRequest fetchPlaceRequest) {
        zzmq.zzs.zza zzaVarZza = zzdq.zza(this.zzb).zza(zzmq.zzs.zzc.PLACES_QUERY).zza((zzmq.zzah) ((zzsf) zza().zza(zzmq.zzah.zza.BY_ID).zza((zzmq.zzv) ((zzsf) zzmq.zzv.zza().zza(1).zza((zzmq.zzaf) ((zzsf) zzmq.zzaf.zza().zza(zzcm.zza(fetchPlaceRequest.getPlaceFields())).zzg())).zzg())).zzg()));
        if (fetchPlaceRequest.getSessionToken() != null) {
            zzaVarZza.zza(fetchPlaceRequest.getSessionToken().toString());
        }
        zza((zzmq.zzs) ((zzsf) zzaVarZza.zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zza(FindCurrentPlaceRequest findCurrentPlaceRequest, j<FindCurrentPlaceResponse> jVar, long j, long j2) {
        zzmq.zzy.zza zzaVar;
        if (jVar.s()) {
            zzaVar = zzmq.zzy.zza.NEARBY_SEARCH;
        } else {
            zzaVar = zzmq.zzy.zza.NO_RESULT;
        }
        zza((zzmq.zzs) ((zzsf) zzdq.zza(this.zzb).zza(zzmq.zzs.zzc.GET_CURRENT_PLACE).zza((zzmq.zzy) ((zzsf) zzmq.zzy.zza().zza((zzmq.zzaf) ((zzsf) zzmq.zzaf.zza().zza(zzcm.zza(findCurrentPlaceRequest.getPlaceFields())).zzg())).zza((int) (j2 - j)).zza(zzaVar).zzg())).zzg()));
    }

    @Override // com.google.android.libraries.places.internal.zzcy
    public final void zza(FetchPhotoRequest fetchPhotoRequest) {
        zza((zzmq.zzs) ((zzsf) zzdq.zza(this.zzb).zza(zzmq.zzs.zzc.PLACE_PHOTO_QUERY).zza((zzmq.zzae) ((zzsf) zzmq.zzae.zza().zza(zzmq.zzae.zza.PHOTO_IMAGE).zzg())).zzg()));
    }

    private final zzmq.zzah.zzb zza() {
        Locale localeZzb = this.zzc.zzb();
        Locale locale = Locale.getDefault();
        zzmq.zzah.zzb zzbVarZza = zzmq.zzah.zza().zza(localeZzb.toString());
        if (!localeZzb.equals(locale)) {
            zzbVarZza.zzb(locale.toString());
        }
        return zzbVarZza;
    }

    private final void zza(zzmq.zzi zziVar) {
        zza((zzmq.zzs) ((zzsf) zzdq.zza(this.zzb).zza(zzmq.zzs.zzc.NETWORK_REQUEST_EVENT).zza(zziVar).zzg()));
    }

    private final void zza(zzmq.zzs zzsVar) {
        this.zza.zza(zzdq.zza(zzsVar));
    }

    private static <ResponseT> zzmq.zzi.zzf zza(j<ResponseT> jVar) {
        ApiException apiException;
        if (jVar.s()) {
            return zzmq.zzi.zzf.SUCCESS;
        }
        Exception excN = jVar.n();
        if (excN instanceof ApiException) {
            apiException = (ApiException) excN;
        } else {
            apiException = new ApiException(new Status(13, excN.getMessage()));
        }
        int iB = apiException.b();
        if (iB == 7) {
            return zzmq.zzi.zzf.NETWORK_ERROR;
        }
        if (iB != 15) {
            return zzmq.zzi.zzf.INVALID;
        }
        return zzmq.zzi.zzf.TIMEOUT;
    }
}
