package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class ya implements xa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3<Boolean> f6515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u3<Boolean> f6516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u3<Boolean> f6517d;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6514a = s3Var.b("measurement.sdk.collection.enable_extend_user_property_size", true);
        f6515b = s3Var.b("measurement.sdk.collection.last_deep_link_referrer2", true);
        f6516c = s3Var.b("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        f6517d = s3Var.b("measurement.sdk.collection.last_gclid_from_referrer2", false);
        s3Var.a("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.xa
    public final boolean zza() {
        return f6514a.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xa
    public final boolean zzb() {
        return f6515b.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xa
    public final boolean zzc() {
        return f6516c.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.xa
    public final boolean zzd() {
        return f6517d.e().booleanValue();
    }
}
