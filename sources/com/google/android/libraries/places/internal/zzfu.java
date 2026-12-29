package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfu extends zzfx {
    private final /* synthetic */ zzfv zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfu(zzfv zzfvVar, zzfs zzfsVar, CharSequence charSequence) {
        super(zzfsVar, charSequence);
        this.zzb = zzfvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzfx
    final int zza(int i) {
        return this.zzb.zza.zza(((zzfx) this).zza, i);
    }

    @Override // com.google.android.libraries.places.internal.zzfx
    final int zzb(int i) {
        return i + 1;
    }
}
