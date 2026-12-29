package com.google.android.libraries.places.api.net;

import com.google.android.gms.tasks.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public interface PlacesClient {
    j<FetchPhotoResponse> fetchPhoto(FetchPhotoRequest fetchPhotoRequest);

    j<FetchPlaceResponse> fetchPlace(FetchPlaceRequest fetchPlaceRequest);

    j<FindAutocompletePredictionsResponse> findAutocompletePredictions(FindAutocompletePredictionsRequest findAutocompletePredictionsRequest);

    j<FindCurrentPlaceResponse> findCurrentPlace(FindCurrentPlaceRequest findCurrentPlaceRequest);
}
