package com.google.android.libraries.places.widget;

import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzb {
    static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[AutocompleteActivityMode.values().length];
        zza = iArr;
        try {
            iArr[AutocompleteActivityMode.OVERLAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zza[AutocompleteActivityMode.FULLSCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
