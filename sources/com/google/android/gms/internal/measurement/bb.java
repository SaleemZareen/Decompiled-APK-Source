package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class bb implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3<Boolean> f6295b;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        s3Var.a("measurement.id.lifecycle.app_in_background_parameter", 0L);
        f6294a = s3Var.b("measurement.lifecycle.app_backgrounded_engagement", false);
        s3Var.b("measurement.lifecycle.app_backgrounded_tracking", true);
        f6295b = s3Var.b("measurement.lifecycle.app_in_background_parameter", false);
        s3Var.a("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.ab
    public final boolean zza() {
        return f6294a.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ab
    public final boolean zzb() {
        return f6295b.e().booleanValue();
    }
}
