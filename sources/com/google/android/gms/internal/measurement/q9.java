package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class q9 implements p9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3<Boolean> f6423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u3<Boolean> f6424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u3<Long> f6425d;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6422a = s3Var.b("measurement.client.consent_state_v1", true);
        f6423b = s3Var.b("measurement.client.3p_consent_state_v1", false);
        f6424c = s3Var.b("measurement.service.consent_state_v1_W36", true);
        s3Var.a("measurement.id.service.consent_state_v1_W36", 0L);
        f6425d = s3Var.a("measurement.service.storage_consent_support_version", 203590L);
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final boolean zzb() {
        return f6422a.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final boolean zzc() {
        return f6423b.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final boolean zzd() {
        return f6424c.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.p9
    public final long zze() {
        return f6425d.e().longValue();
    }
}
