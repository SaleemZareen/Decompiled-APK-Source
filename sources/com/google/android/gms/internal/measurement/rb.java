package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class rb implements qb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6434a = new s3(k3.a("com.google.android.gms.measurement")).b("measurement.client.safer_resources", true);

    @Override // com.google.android.gms.internal.measurement.qb
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.qb
    public final boolean zzb() {
        return f6434a.e().booleanValue();
    }
}
