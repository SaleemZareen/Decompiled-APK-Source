package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.j;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public interface zzek {
    j<FetchPlaceResponse> zza(AutocompletePrediction autocompletePrediction);

    j<FindAutocompletePredictionsResponse> zza(String str);

    void zza();
}
