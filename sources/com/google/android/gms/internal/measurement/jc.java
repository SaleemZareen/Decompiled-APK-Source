package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class jc implements ic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6359a;

    static {
        s3 s3Var = new s3(k3.a("com.google.android.gms.measurement"));
        f6359a = s3Var.b("measurement.upload.file_lock_state_check", false);
        s3Var.a("measurement.id.upload.file_lock_state_check", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.ic
    public final boolean zza() {
        return f6359a.e().booleanValue();
    }
}
