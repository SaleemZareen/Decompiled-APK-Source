package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
interface o5 {
    void a(int i, x0 x0Var) throws IOException;

    <K, V> void b(int i, e3<K, V> e3Var, Map<K, V> map) throws IOException;

    @Deprecated
    void c(int i, List<?> list, b4 b4Var) throws IOException;

    void d(int i, Object obj, b4 b4Var) throws IOException;

    @Deprecated
    void e(int i, Object obj, b4 b4Var) throws IOException;

    void f(int i, List<?> list, b4 b4Var) throws IOException;

    int zza();

    @Deprecated
    void zza(int i) throws IOException;

    void zza(int i, double d2) throws IOException;

    void zza(int i, float f2) throws IOException;

    void zza(int i, int i2) throws IOException;

    void zza(int i, long j) throws IOException;

    void zza(int i, Object obj) throws IOException;

    void zza(int i, String str) throws IOException;

    void zza(int i, List<String> list) throws IOException;

    void zza(int i, List<Integer> list, boolean z) throws IOException;

    void zza(int i, boolean z) throws IOException;

    @Deprecated
    void zzb(int i) throws IOException;

    void zzb(int i, int i2) throws IOException;

    void zzb(int i, long j) throws IOException;

    void zzb(int i, List<x0> list) throws IOException;

    void zzb(int i, List<Integer> list, boolean z) throws IOException;

    void zzc(int i, int i2) throws IOException;

    void zzc(int i, long j) throws IOException;

    void zzc(int i, List<Long> list, boolean z) throws IOException;

    void zzd(int i, int i2) throws IOException;

    void zzd(int i, long j) throws IOException;

    void zzd(int i, List<Long> list, boolean z) throws IOException;

    void zze(int i, int i2) throws IOException;

    void zze(int i, long j) throws IOException;

    void zze(int i, List<Long> list, boolean z) throws IOException;

    void zzf(int i, int i2) throws IOException;

    void zzf(int i, List<Float> list, boolean z) throws IOException;

    void zzg(int i, List<Double> list, boolean z) throws IOException;

    void zzh(int i, List<Integer> list, boolean z) throws IOException;

    void zzi(int i, List<Boolean> list, boolean z) throws IOException;

    void zzj(int i, List<Integer> list, boolean z) throws IOException;

    void zzk(int i, List<Integer> list, boolean z) throws IOException;

    void zzl(int i, List<Long> list, boolean z) throws IOException;

    void zzm(int i, List<Integer> list, boolean z) throws IOException;

    void zzn(int i, List<Long> list, boolean z) throws IOException;
}
