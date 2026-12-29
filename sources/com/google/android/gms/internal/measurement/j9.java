package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class j9 implements i9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6357a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6357a = s3Var.b("measurement.service.directly_maybe_log_error_events", false);
        s3Var.a("measurement.id.service.directly_maybe_log_error_events", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.i9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.i9
    public final boolean zzb() {
        return f6357a.e().booleanValue();
    }
}
