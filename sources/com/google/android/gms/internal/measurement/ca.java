package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class ca implements ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3<Boolean> f6300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u3<Boolean> f6301c;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        s3Var.b("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f6299a = s3Var.b("measurement.audience.refresh_event_count_filters_timestamp", false);
        f6300b = s3Var.b("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f6301c = s3Var.b("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.ba
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.ba
    public final boolean zzb() {
        return f6299a.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ba
    public final boolean zzc() {
        return f6300b.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ba
    public final boolean zzd() {
        return f6301c.e().booleanValue();
    }
}
