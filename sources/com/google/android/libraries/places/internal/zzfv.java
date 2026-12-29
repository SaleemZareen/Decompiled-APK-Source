package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfv implements zzfw {
    final /* synthetic */ zzfd zza;

    zzfv(zzfd zzfdVar) {
        this.zza = zzfdVar;
    }

    @Override // com.google.android.libraries.places.internal.zzfw
    public final /* synthetic */ Iterator zza(zzfs zzfsVar, CharSequence charSequence) {
        return new zzfu(this, zzfsVar, charSequence);
    }
}
