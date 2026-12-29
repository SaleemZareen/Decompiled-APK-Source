package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class la implements ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6381a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6381a = s3Var.b("measurement.client.sessions.check_on_reset_and_enable2", true);
        s3Var.b("measurement.client.sessions.check_on_startup", true);
        s3Var.b("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.ka
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.ka
    public final boolean zzb() {
        return f6381a.e().booleanValue();
    }
}
