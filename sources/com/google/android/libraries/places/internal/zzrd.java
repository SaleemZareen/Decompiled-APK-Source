package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzrd implements Comparator<zzrb> {
    zzrd() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzrb zzrbVar, zzrb zzrbVar2) {
        zzrb zzrbVar3 = zzrbVar;
        zzrb zzrbVar4 = zzrbVar2;
        zzrk zzrkVar = (zzrk) zzrbVar3.iterator();
        zzrk zzrkVar2 = (zzrk) zzrbVar4.iterator();
        while (zzrkVar.hasNext() && zzrkVar2.hasNext()) {
            int iCompare = Integer.compare(zzrb.zzb(zzrkVar.zza()), zzrb.zzb(zzrkVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzrbVar3.zza(), zzrbVar4.zza());
    }
}
