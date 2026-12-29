package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zztn {
    private static final zztl zza = zzc();
    private static final zztl zzb = new zztk();

    static zztl zza() {
        return zza;
    }

    static zztl zzb() {
        return zzb;
    }

    private static zztl zzc() {
        try {
            return (zztl) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
