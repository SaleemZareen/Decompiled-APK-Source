package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class zzso extends IOException {
    private zzto zza;

    public zzso(String str) {
        super(str);
        this.zza = null;
    }

    static zzsr zza() {
        return new zzsr("Protocol message tag had invalid wire type.");
    }
}
