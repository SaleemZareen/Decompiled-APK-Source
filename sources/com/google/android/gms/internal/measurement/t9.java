package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class t9 implements s9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6465a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6465a = s3Var.b("measurement.sdk.dynamite.allow_remote_dynamite3", true);
        s3Var.b("measurement.collection.init_params_control_enabled", true);
        s3Var.b("measurement.sdk.dynamite.use_dynamite3", true);
        s3Var.a("measurement.id.sdk.dynamite.use_dynamite", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.s9
    public final boolean zza() {
        return f6465a.e().booleanValue();
    }
}
