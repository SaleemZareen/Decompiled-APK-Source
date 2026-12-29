package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class z9 implements y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6526a = new s3(k3.a("com.google.android.gms.measurement")).b("measurement.client.firebase_feature_rollout.v1.enable", true);

    @Override // com.google.android.gms.internal.measurement.y9
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.y9
    public final boolean zzb() {
        return f6526a.e().booleanValue();
    }
}
