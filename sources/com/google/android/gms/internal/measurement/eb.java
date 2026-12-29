package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class eb implements db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3<Boolean> f6313b;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6312a = s3Var.b("measurement.sdk.screen.manual_screen_view_logging", true);
        f6313b = s3Var.b("measurement.sdk.screen.disabling_automatic_reporting", true);
    }

    @Override // com.google.android.gms.internal.measurement.db
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.db
    public final boolean zzb() {
        return f6312a.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.db
    public final boolean zzc() {
        return f6313b.e().booleanValue();
    }
}
