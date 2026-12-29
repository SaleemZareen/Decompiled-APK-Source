package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class ac implements zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6288a = new s3(k3.a("com.google.android.gms.measurement")).b("measurement.integration.disable_firebase_instance_id", false);

    @Override // com.google.android.gms.internal.measurement.zb
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zb
    public final boolean zzb() {
        return f6288a.e().booleanValue();
    }
}
