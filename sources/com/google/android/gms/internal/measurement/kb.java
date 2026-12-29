package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class kb implements jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u3<Double> f6366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u3<Long> f6367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u3<Long> f6368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u3<String> f6369e;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6365a = s3Var.b("measurement.test.boolean_flag", false);
        f6366b = s3Var.c("measurement.test.double_flag", -3.0d);
        f6367c = s3Var.a("measurement.test.int_flag", -2L);
        f6368d = s3Var.a("measurement.test.long_flag", -1L);
        f6369e = s3Var.d("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.jb
    public final boolean zza() {
        return f6365a.e().booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.jb
    public final double zzb() {
        return f6366b.e().doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.jb
    public final long zzc() {
        return f6367c.e().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.jb
    public final long zzd() {
        return f6368d.e().longValue();
    }

    @Override // com.google.android.gms.internal.measurement.jb
    public final String zze() {
        return f6369e.e();
    }
}
