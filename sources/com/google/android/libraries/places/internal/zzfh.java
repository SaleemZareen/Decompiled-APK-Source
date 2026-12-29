package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzfh extends zzfi {
    static final zzfh zza = new zzfh();

    private zzfh() {
        super("CharMatcher.none()");
    }

    @Override // com.google.android.libraries.places.internal.zzfd
    public final int zza(CharSequence charSequence, int i) {
        zzft.zza(i, charSequence.length(), "index");
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zzfd
    public final boolean zzb(char c2) {
        return false;
    }
}
