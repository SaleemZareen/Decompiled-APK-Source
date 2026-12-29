package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zztz {
    private static final zztx zza = zzc();
    private static final zztx zzb = new zztw();

    static zztx zza() {
        return zza;
    }

    static zztx zzb() {
        return zzb;
    }

    private static zztx zzc() {
        try {
            return (zztx) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
