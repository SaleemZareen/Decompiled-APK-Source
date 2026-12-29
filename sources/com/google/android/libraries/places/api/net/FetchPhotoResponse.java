package com.google.android.libraries.places.api.net;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FetchPhotoResponse {
    public static FetchPhotoResponse newInstance(Bitmap bitmap) {
        return new zzc(bitmap);
    }

    public abstract Bitmap getBitmap();
}
