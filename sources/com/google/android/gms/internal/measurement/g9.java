package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class g9 implements f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6328a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6328a = s3Var.b("measurement.androidId.delete_feature", true);
        s3Var.b("measurement.log_androidId_enabled", false);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    public final boolean zza() {
        return f6328a.e().booleanValue();
    }
}
