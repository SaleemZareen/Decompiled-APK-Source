package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class ia implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6350a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        s3Var.a("measurement.id.service.use_appinfo_modified", 0L);
        f6350a = s3Var.b("measurement.service.use_appinfo_modified", false);
    }

    @Override // com.google.android.gms.internal.measurement.ha
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.ha
    public final boolean zzb() {
        return f6350a.e().booleanValue();
    }
}
