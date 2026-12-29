package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzru implements zzvq {
    private final zzrs zza;

    private zzru(zzrs zzrsVar) {
        zzrs zzrsVar2 = (zzrs) zzsg.zza(zzrsVar, "output");
        this.zza = zzrsVar2;
        zzrsVar2.zza = this;
    }

    public static zzru zza(zzrs zzrsVar) {
        zzru zzruVar = zzrsVar.zza;
        return zzruVar != null ? zzruVar : new zzru(zzrsVar);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i, long j) throws IOException {
        this.zza.zzc(i, j);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzc(int i, long j) throws IOException {
        this.zza.zza(i, j);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzd(int i, long j) throws IOException {
        this.zza.zzc(i, j);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zze(int i, int i2) throws IOException {
        this.zza.zzc(i, i2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzf(int i, int i2) throws IOException {
        this.zza.zzd(i, i2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzg(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zza(i, list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzb = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzb += zzrs.zzb(list.get(i3).doubleValue());
        }
        this.zza.zzb(iZzb);
        while (i2 < list.size()) {
            this.zza.zza(list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzh(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zzb(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzk = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzk += zzrs.zzk(list.get(i3).intValue());
        }
        this.zza.zzb(iZzk);
        while (i2 < list.size()) {
            this.zza.zza(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzi(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zza(i, list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzb = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzb += zzrs.zzb(list.get(i3).booleanValue());
        }
        this.zza.zzb(iZzb);
        while (i2 < list.size()) {
            this.zza.zza(list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzj(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zzc(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzg = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzg += zzrs.zzg(list.get(i3).intValue());
        }
        this.zza.zzb(iZzg);
        while (i2 < list.size()) {
            this.zza.zzb(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzk(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zze(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzj = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzj += zzrs.zzj(list.get(i3).intValue());
        }
        this.zza.zzb(iZzj);
        while (i2 < list.size()) {
            this.zza.zzd(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzl(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zzc(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzh = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzh += zzrs.zzh(list.get(i3).longValue());
        }
        this.zza.zzb(iZzh);
        while (i2 < list.size()) {
            this.zza.zzc(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzm(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zzd(i, list.get(i2).intValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzh = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzh += zzrs.zzh(list.get(i3).intValue());
        }
        this.zza.zzb(iZzh);
        while (i2 < list.size()) {
            this.zza.zzc(list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzn(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zzb(i, list.get(i2).longValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzf = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzf += zzrs.zzf(list.get(i3).longValue());
        }
        this.zza.zzb(iZzf);
        while (i2 < list.size()) {
            this.zza.zzb(list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzc(int i, int i2) throws IOException {
        this.zza.zzb(i, i2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzd(int i, int i2) throws IOException {
        this.zza.zze(i, i2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zze(int i, long j) throws IOException {
        this.zza.zzb(i, j);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzf(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                this.zza.zza(i, list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        this.zza.zza(i, 2);
        int iZzb = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iZzb += zzrs.zzb(list.get(i3).floatValue());
        }
        this.zza.zzb(iZzb);
        while (i2 < list.size()) {
            this.zza.zza(list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final int zza() {
        return zzvt.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i, int i2) throws IOException {
        this.zza.zzb(i, i2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzc(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zza.zza(i, 2);
            int iZzd = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzd += zzrs.zzd(list.get(i3).longValue());
            }
            this.zza.zzb(iZzd);
            while (i2 < list.size()) {
                this.zza.zza(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zza(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzd(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zza.zza(i, 2);
            int iZze = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZze += zzrs.zze(list.get(i3).longValue());
            }
            this.zza.zzb(iZze);
            while (i2 < list.size()) {
                this.zza.zza(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zza(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zze(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zza.zza(i, 2);
            int iZzg = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzg += zzrs.zzg(list.get(i3).longValue());
            }
            this.zza.zzb(iZzg);
            while (i2 < list.size()) {
                this.zza.zzc(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zzc(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, int i2) throws IOException {
        this.zza.zze(i, i2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i, Object obj, zzue zzueVar) throws IOException {
        zzrs zzrsVar = this.zza;
        zzrsVar.zza(i, 3);
        zzueVar.zza((zzto) obj, zzrsVar.zza);
        zzrsVar.zza(i, 4);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, long j) throws IOException {
        this.zza.zza(i, j);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, float f2) throws IOException {
        this.zza.zza(i, f2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, double d2) throws IOException {
        this.zza.zza(i, d2);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i) throws IOException {
        this.zza.zza(i, 4);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, boolean z) throws IOException {
        this.zza.zza(i, z);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zza.zza(i, 2);
            int iZzi = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzi += zzrs.zzi(list.get(i3).intValue());
            }
            this.zza.zzb(iZzi);
            while (i2 < list.size()) {
                this.zza.zzd(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zze(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, String str) throws IOException {
        this.zza.zza(i, str);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, zzrb zzrbVar) throws IOException {
        this.zza.zza(i, zzrbVar);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, Object obj, zzue zzueVar) throws IOException {
        this.zza.zza(i, (zzto) obj, zzueVar);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i) throws IOException {
        this.zza.zza(i, 3);
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, Object obj) throws IOException {
        if (obj instanceof zzrb) {
            this.zza.zzb(i, (zzrb) obj);
        } else {
            this.zza.zza(i, (zzto) obj);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.zza.zza(i, 2);
            int iZzf = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzf += zzrs.zzf(list.get(i3).intValue());
            }
            this.zza.zzb(iZzf);
            while (i2 < list.size()) {
                this.zza.zza(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zzb(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i, List<zzrb> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zza(i, list.get(i2));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zzb(int i, List<?> list, zzue zzueVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzb(i, list.get(i2), zzueVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof zzsz) {
            zzsz zzszVar = (zzsz) list;
            while (i2 < list.size()) {
                Object objZza = zzszVar.zza(i2);
                if (objZza instanceof String) {
                    this.zza.zza(i, (String) objZza);
                } else {
                    this.zza.zza(i, (zzrb) objZza);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.zza.zza(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final void zza(int i, List<?> list, zzue zzueVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            zza(i, list.get(i2), zzueVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvq
    public final <K, V> void zza(int i, zztj<K, V> zztjVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zza(i, 2);
            this.zza.zzb(zzrx.zza(zztjVar.zza, 1, entry.getKey()) + zzrx.zza(zztjVar.zzb, 2, entry.getValue()));
            zzrs zzrsVar = this.zza;
            K key = entry.getKey();
            V value = entry.getValue();
            zzrx.zza(zzrsVar, zztjVar.zza, 1, key);
            zzrx.zza(zzrsVar, zztjVar.zzb, 2, value);
        }
    }
}
