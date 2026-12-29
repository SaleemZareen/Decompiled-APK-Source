package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class pa implements oa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6416a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        s3Var.b("measurement.collection.efficient_engagement_reporting_enabled_2", true);
        f6416a = s3Var.b("measurement.collection.redundant_engagement_removal_enabled", false);
        s3Var.a("measurement.id.collection.redundant_engagement_removal_enabled", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.oa
    public final boolean zza() {
        return f6416a.e().booleanValue();
    }
}
