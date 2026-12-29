package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzry {
    private static final zzrw<?> zza = new zzrv();
    private static final zzrw<?> zzb = zzc();

    static zzrw<?> zza() {
        return zza;
    }

    static zzrw<?> zzb() {
        zzrw<?> zzrwVar = zzb;
        if (zzrwVar != null) {
            return zzrwVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    private static zzrw<?> zzc() {
        try {
            return (zzrw) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
