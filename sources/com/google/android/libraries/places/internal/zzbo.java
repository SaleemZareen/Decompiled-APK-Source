package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbo {
    zzbo() {
    }

    public static FindAutocompletePredictionsResponse zza(zzbl zzblVar) throws ApiException {
        int iZza = zzcl.zza(zzblVar.status);
        if (PlacesStatusCodes.isError(iZza)) {
            throw new ApiException(new Status(iZza, zzcl.zza(zzblVar.status, zzblVar.errorMessage)));
        }
        ArrayList arrayList = new ArrayList();
        zzaz[] zzazVarArr = zzblVar.predictions;
        if (zzazVarArr != null) {
            for (zzaz zzazVar : zzazVarArr) {
                if (zzazVar == null || TextUtils.isEmpty(zzazVar.zzc())) {
                    throw new ApiException(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
                }
                AutocompletePrediction.Builder builderZza = AutocompletePrediction.builder(zzazVar.zzc()).setDistanceMeters(zzazVar.zzb()).setPlaceTypes(zzci.zzb(zzci.zza(zzazVar.zze()))).setFullText(zzfz.zza(zzazVar.zza())).zza(zza(zzazVar.zzf()));
                zzaz.zzb zzbVarZzd = zzazVar.zzd();
                if (zzbVarZzd != null) {
                    builderZza.setPrimaryText(zzfz.zza(zzbVarZzd.zza())).zzb(zza(zzbVarZzd.zzc())).setSecondaryText(zzfz.zza(zzbVarZzd.zzb())).zzc(zza(zzbVarZzd.zzd()));
                }
                arrayList.add(builderZza.build());
            }
        }
        return FindAutocompletePredictionsResponse.newInstance(arrayList);
    }

    private static List<AutocompletePrediction.zza> zza(List<zzaz.zza> list) throws ApiException {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (zzaz.zza zzaVar : list) {
            if (zzaVar != null && zzaVar.offset != null && zzaVar.length != null) {
                arrayList.add(AutocompletePrediction.zza.zzc().zza(zzaVar.offset.intValue()).zzb(zzaVar.length.intValue()).zza());
            } else {
                throw new ApiException(new Status(8, "Unexpected server error: Place ID not provided for an autocomplete prediction result"));
            }
        }
        return arrayList;
    }
}
