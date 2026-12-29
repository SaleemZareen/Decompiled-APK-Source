package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzuz {
    private static final zzuz zza = new zzuz(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzuz() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzuz zza() {
        return zza;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzuz)) {
            return false;
        }
        zzuz zzuzVar = (zzuz) obj;
        int i = this.zzb;
        if (i == zzuzVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzuzVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                }
                if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                Object[] objArr = this.zzd;
                Object[] objArr2 = zzuzVar.zzd;
                int i3 = this.zzb;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    }
                    if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    }
                    i4++;
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = (i + 527) * 31;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.zzd;
        int i6 = this.zzb;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void zzb() {
        this.zzf = false;
    }

    public final int zzc() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int iZzd = 0;
        for (int i2 = 0; i2 < this.zzb; i2++) {
            iZzd += zzrs.zzd(this.zzc[i2] >>> 3, (zzrb) this.zzd[i2]);
        }
        this.zze = iZzd;
        return iZzd;
    }

    public final int zzd() {
        int iZze;
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                iZze = zzrs.zze(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 1) {
                iZze = zzrs.zzg(i5, ((Long) this.zzd[i3]).longValue());
            } else if (i6 == 2) {
                iZze = zzrs.zzc(i5, (zzrb) this.zzd[i3]);
            } else if (i6 == 3) {
                iZze = (zzrs.zze(i5) << 1) + ((zzuz) this.zzd[i3]).zzd();
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException(zzso.zza());
                }
                iZze = zzrs.zzi(i5, ((Integer) this.zzd[i3]).intValue());
            }
            i2 += iZze;
        }
        this.zze = i2;
        return i2;
    }

    private zzuz(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    static zzuz zza(zzuz zzuzVar, zzuz zzuzVar2) {
        int i = zzuzVar.zzb + zzuzVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzuzVar.zzc, i);
        System.arraycopy(zzuzVar2.zzc, 0, iArrCopyOf, zzuzVar.zzb, zzuzVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzuzVar.zzd, i);
        System.arraycopy(zzuzVar2.zzd, 0, objArrCopyOf, zzuzVar.zzb, zzuzVar2.zzb);
        return new zzuz(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final void zzb(zzvq zzvqVar) throws IOException {
        if (this.zzb == 0) {
            return;
        }
        if (zzvqVar.zza() == zzvt.zza) {
            for (int i = 0; i < this.zzb; i++) {
                zza(this.zzc[i], this.zzd[i], zzvqVar);
            }
            return;
        }
        for (int i2 = this.zzb - 1; i2 >= 0; i2--) {
            zza(this.zzc[i2], this.zzd[i2], zzvqVar);
        }
    }

    final void zza(zzvq zzvqVar) throws IOException {
        if (zzvqVar.zza() == zzvt.zzb) {
            for (int i = this.zzb - 1; i >= 0; i--) {
                zzvqVar.zza(this.zzc[i] >>> 3, this.zzd[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzvqVar.zza(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    private static void zza(int i, Object obj, zzvq zzvqVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zzvqVar.zza(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 1) {
            zzvqVar.zzd(i2, ((Long) obj).longValue());
            return;
        }
        if (i3 == 2) {
            zzvqVar.zza(i2, (zzrb) obj);
            return;
        }
        if (i3 != 3) {
            if (i3 == 5) {
                zzvqVar.zzd(i2, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzso.zza());
        }
        if (zzvqVar.zza() == zzvt.zza) {
            zzvqVar.zza(i2);
            ((zzuz) obj).zzb(zzvqVar);
            zzvqVar.zzb(i2);
        } else {
            zzvqVar.zzb(i2);
            ((zzuz) obj).zzb(zzvqVar);
            zzvqVar.zza(i2);
        }
    }

    final void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zztt.zza(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }
}
