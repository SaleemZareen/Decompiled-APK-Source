package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzud {
    private static final zzud zza = new zzud();
    private final ConcurrentMap<Class<?>, zzue<?>> zzc = new ConcurrentHashMap();
    private final zzuh zzb = new zztf();

    private zzud() {
    }

    public static zzud zza() {
        return zza;
    }

    public final <T> zzue<T> zza(Class<T> cls) {
        zzsg.zza(cls, "messageType");
        zzue<T> zzueVar = (zzue) this.zzc.get(cls);
        if (zzueVar != null) {
            return zzueVar;
        }
        zzue<T> zzueVarZza = this.zzb.zza(cls);
        zzsg.zza(cls, "messageType");
        zzsg.zza(zzueVarZza, "schema");
        zzue<T> zzueVar2 = (zzue) this.zzc.putIfAbsent(cls, zzueVarZza);
        return zzueVar2 != null ? zzueVar2 : zzueVarZza;
    }

    public final <T> zzue<T> zza(T t) {
        return zza((Class) t.getClass());
    }
}
