package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zztf implements zzuh {
    private static final zztp zzb = new zzte();
    private final zztp zza;

    public zztf() {
        this(new zzth(zzsd.zza(), zza()));
    }

    @Override // com.google.android.libraries.places.internal.zzuh
    public final <T> zzue<T> zza(Class<T> cls) {
        zzug.zza((Class<?>) cls);
        zztm zztmVarZzb = this.zza.zzb(cls);
        if (zztmVarZzb.zzb()) {
            return zzsf.class.isAssignableFrom(cls) ? zztv.zza(zzug.zzc(), zzry.zza(), zztmVarZzb.zzc()) : zztv.zza(zzug.zza(), zzry.zzb(), zztmVarZzb.zzc());
        }
        if (zzsf.class.isAssignableFrom(cls)) {
            return zza(zztmVarZzb) ? zzts.zza(cls, zztmVarZzb, zztz.zzb(), zzsy.zzb(), zzug.zzc(), zzry.zza(), zztn.zzb()) : zzts.zza(cls, zztmVarZzb, zztz.zzb(), zzsy.zzb(), zzug.zzc(), null, zztn.zzb());
        }
        return zza(zztmVarZzb) ? zzts.zza(cls, zztmVarZzb, zztz.zza(), zzsy.zza(), zzug.zza(), zzry.zzb(), zztn.zza()) : zzts.zza(cls, zztmVarZzb, zztz.zza(), zzsy.zza(), zzug.zzb(), null, zztn.zza());
    }

    private zztf(zztp zztpVar) {
        this.zza = (zztp) zzsg.zza(zztpVar, "messageInfoFactory");
    }

    private static boolean zza(zztm zztmVar) {
        return zztmVar.zza() == zzua.zza;
    }

    private static zztp zza() {
        try {
            return (zztp) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
