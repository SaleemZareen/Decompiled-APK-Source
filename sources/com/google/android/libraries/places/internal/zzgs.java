package com.google.android.libraries.places.internal;

import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzgs<K, V> extends zzgn<K, V> {
    private static final zzgn<Object, Object> zza = new zzgs(null, new Object[0], 0);
    private final transient Object zzb;
    private final transient Object[] zzc;
    private final transient int zzd;

    private zzgs(Object obj, Object[] objArr, int i) {
        this.zzb = obj;
        this.zzc = objArr;
        this.zzd = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    static <K, V> zzgs<K, V> zza(int i, Object[] objArr) {
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        if (i == 0) {
            return (zzgs) zza;
        }
        ?? r0 = 0;
        int i5 = 0;
        if (i == 1) {
            zzgb.zza(objArr[0], objArr[1]);
            return new zzgs<>(null, objArr, 1);
        }
        zzft.zzb(i, objArr.length >> 1);
        int iMax = Math.max(i, 2);
        int iHighestOneBit = 1073741824;
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
            while (true) {
                double d2 = iHighestOneBit;
                Double.isNaN(d2);
                if (d2 * 0.7d >= iMax) {
                    break;
                }
                iHighestOneBit <<= 1;
            }
        } else {
            zzft.zza(iMax < 1073741824, "collection too large");
        }
        if (i == 1) {
            zzgb.zza(objArr[0], objArr[1]);
        } else {
            int i6 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                while (i5 < i) {
                    int i7 = i5 * 2;
                    Object obj = objArr[i7];
                    Object obj2 = objArr[i7 ^ 1];
                    zzgb.zza(obj, obj2);
                    int iZza = zzgg.zza(obj.hashCode());
                    while (true) {
                        i4 = iZza & i6;
                        int i8 = bArr[i4] & 255;
                        if (i8 == 255) {
                            break;
                        }
                        if (objArr[i8].equals(obj)) {
                            throw zza(obj, obj2, objArr, i8);
                        }
                        iZza = i4 + 1;
                    }
                    bArr[i4] = (byte) i7;
                    i5++;
                }
            } else if (iHighestOneBit <= 32768) {
                bArr = new short[iHighestOneBit];
                Arrays.fill(bArr, (short) -1);
                while (i5 < i) {
                    int i9 = i5 * 2;
                    Object obj3 = objArr[i9];
                    Object obj4 = objArr[i9 ^ 1];
                    zzgb.zza(obj3, obj4);
                    int iZza2 = zzgg.zza(obj3.hashCode());
                    while (true) {
                        i3 = iZza2 & i6;
                        int i10 = bArr[i3] & 65535;
                        if (i10 == 65535) {
                            break;
                        }
                        if (objArr[i10].equals(obj3)) {
                            throw zza(obj3, obj4, objArr, i10);
                        }
                        iZza2 = i3 + 1;
                    }
                    bArr[i3] = (short) i9;
                    i5++;
                }
            } else {
                bArr = new int[iHighestOneBit];
                Arrays.fill((int[]) bArr, -1);
                while (i5 < i) {
                    int i11 = i5 * 2;
                    Object obj5 = objArr[i11];
                    Object obj6 = objArr[i11 ^ 1];
                    zzgb.zza(obj5, obj6);
                    int iZza3 = zzgg.zza(obj5.hashCode());
                    while (true) {
                        i2 = iZza3 & i6;
                        ?? r8 = bArr[i2];
                        if (r8 == -1) {
                            break;
                        }
                        if (objArr[r8].equals(obj5)) {
                            throw zza(obj5, obj6, objArr, r8);
                        }
                        iZza3 = i2 + 1;
                    }
                    bArr[i2] = i11;
                    i5++;
                }
            }
            r0 = bArr;
        }
        return new zzgs<>(r0, objArr, i);
    }

    @Override // com.google.android.libraries.places.internal.zzgn, java.util.Map
    @NullableDecl
    public final V get(@NullableDecl Object obj) {
        Object obj2 = this.zzb;
        Object[] objArr = this.zzc;
        int i = this.zzd;
        if (obj == null) {
            return null;
        }
        if (i == 1) {
            if (objArr[0].equals(obj)) {
                return (V) objArr[1];
            }
            return null;
        }
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof byte[]) {
            byte[] bArr = (byte[]) obj2;
            int length = bArr.length - 1;
            int iZza = zzgg.zza(obj.hashCode());
            while (true) {
                int i2 = iZza & length;
                int i3 = bArr[i2] & 255;
                if (i3 == 255) {
                    return null;
                }
                if (objArr[i3].equals(obj)) {
                    return (V) objArr[i3 ^ 1];
                }
                iZza = i2 + 1;
            }
        } else if (obj2 instanceof short[]) {
            short[] sArr = (short[]) obj2;
            int length2 = sArr.length - 1;
            int iZza2 = zzgg.zza(obj.hashCode());
            while (true) {
                int i4 = iZza2 & length2;
                int i5 = sArr[i4] & 65535;
                if (i5 == 65535) {
                    return null;
                }
                if (objArr[i5].equals(obj)) {
                    return (V) objArr[i5 ^ 1];
                }
                iZza2 = i4 + 1;
            }
        } else {
            int[] iArr = (int[]) obj2;
            int length3 = iArr.length - 1;
            int iZza3 = zzgg.zza(obj.hashCode());
            while (true) {
                int i6 = iZza3 & length3;
                int i7 = iArr[i6];
                if (i7 == -1) {
                    return null;
                }
                if (objArr[i7].equals(obj)) {
                    return (V) objArr[i7 ^ 1];
                }
                iZza3 = i6 + 1;
            }
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzgn
    final zzgp<K> zzb() {
        return new zzgx(this, new zzgw(this.zzc, 0, this.zzd));
    }

    @Override // com.google.android.libraries.places.internal.zzgn
    final zzgj<V> zzc() {
        return new zzgw(this.zzc, 1, this.zzd);
    }

    private static IllegalArgumentException zza(Object obj, Object obj2, Object[] objArr, int i) {
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(obj2);
        String strValueOf3 = String.valueOf(objArr[i]);
        String strValueOf4 = String.valueOf(objArr[i ^ 1]);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 39 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length());
        sb.append("Multiple entries with same key: ");
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        sb.append(" and ");
        sb.append(strValueOf3);
        sb.append("=");
        sb.append(strValueOf4);
        return new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.libraries.places.internal.zzgn
    final zzgp<Map.Entry<K, V>> zza() {
        return new zzgv(this, this.zzc, 0, this.zzd);
    }
}
