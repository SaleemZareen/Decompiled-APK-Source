package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
class zzrl extends zzrm {
    protected final byte[] zzb;

    zzrl(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.zzb = bArr;
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzrb) || zza() != ((zzrb) obj).zza()) {
            return false;
        }
        if (zza() == 0) {
            return true;
        }
        if (!(obj instanceof zzrl)) {
            return obj.equals(this);
        }
        zzrl zzrlVar = (zzrl) obj;
        int iZzd = zzd();
        int iZzd2 = zzrlVar.zzd();
        if (iZzd == 0 || iZzd2 == 0 || iZzd == iZzd2) {
            return zza(zzrlVar, 0, zza());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    public byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    byte zzb(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    public final boolean zzc() {
        int iZze = zze();
        return zzvf.zza(this.zzb, iZze, zza() + iZze);
    }

    protected int zze() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    public int zza() {
        return this.zzb.length;
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    public final zzrb zza(int i, int i2) {
        int iZzb = zzrb.zzb(0, i2, zza());
        if (iZzb == 0) {
            return zzrb.zza;
        }
        return new zzri(this.zzb, zze(), iZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    final void zza(zzrc zzrcVar) throws IOException {
        zzrcVar.zza(this.zzb, zze(), zza());
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    protected final String zza(Charset charset) {
        return new String(this.zzb, zze(), zza(), charset);
    }

    @Override // com.google.android.libraries.places.internal.zzrm
    final boolean zza(zzrb zzrbVar, int i, int i2) {
        if (i2 <= zzrbVar.zza()) {
            if (i2 <= zzrbVar.zza()) {
                if (zzrbVar instanceof zzrl) {
                    zzrl zzrlVar = (zzrl) zzrbVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzrlVar.zzb;
                    int iZze = zze() + i2;
                    int iZze2 = zze();
                    int iZze3 = zzrlVar.zze();
                    while (iZze2 < iZze) {
                        if (bArr[iZze2] != bArr2[iZze3]) {
                            return false;
                        }
                        iZze2++;
                        iZze3++;
                    }
                    return true;
                }
                return zzrbVar.zza(0, i2).equals(zza(0, i2));
            }
            int iZza = zzrbVar.zza();
            StringBuilder sb = new StringBuilder(59);
            sb.append("Ran off end of other: 0, ");
            sb.append(i2);
            sb.append(", ");
            sb.append(iZza);
            throw new IllegalArgumentException(sb.toString());
        }
        int iZza2 = zza();
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Length too large: ");
        sb2.append(i2);
        sb2.append(iZza2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.android.libraries.places.internal.zzrb
    protected final int zza(int i, int i2, int i3) {
        return zzsg.zza(i, this.zzb, zze(), i3);
    }
}
