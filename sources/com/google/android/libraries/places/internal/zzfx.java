package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzfx extends zzfc<String> {
    final CharSequence zza;
    private final zzfd zzb;
    private int zze;
    private int zzd = 0;
    private final boolean zzc = false;

    protected zzfx(zzfs zzfsVar, CharSequence charSequence) {
        this.zzb = zzfsVar.zza;
        this.zze = zzfsVar.zzd;
        this.zza = charSequence;
    }

    abstract int zza(int i);

    @Override // com.google.android.libraries.places.internal.zzfc
    protected final /* synthetic */ String zza() {
        int i = this.zzd;
        while (true) {
            int i2 = this.zzd;
            if (i2 == -1) {
                zzb();
                return null;
            }
            int iZza = zza(i2);
            if (iZza == -1) {
                iZza = this.zza.length();
                this.zzd = -1;
            } else {
                this.zzd = zzb(iZza);
            }
            int i3 = this.zzd;
            if (i3 != i) {
                while (i < iZza && this.zzb.zzb(this.zza.charAt(i))) {
                    i++;
                }
                while (iZza > i && this.zzb.zzb(this.zza.charAt(iZza - 1))) {
                    iZza--;
                }
                int i4 = this.zze;
                if (i4 == 1) {
                    iZza = this.zza.length();
                    this.zzd = -1;
                    while (iZza > i && this.zzb.zzb(this.zza.charAt(iZza - 1))) {
                        iZza--;
                    }
                } else {
                    this.zze = i4 - 1;
                }
                return this.zza.subSequence(i, iZza).toString();
            }
            int i5 = i3 + 1;
            this.zzd = i5;
            if (i5 > this.zza.length()) {
                this.zzd = -1;
            }
        }
    }

    abstract int zzb(int i);
}
