package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class fa implements ea {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6319a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6319a = s3Var.b("measurement.sdk.referrer.delayed_install_referrer_api", false);
        s3Var.a("measurement.id.sdk.referrer.delayed_install_referrer_api", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.ea
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.ea
    public final boolean zzb() {
        return f6319a.e().booleanValue();
    }
}
