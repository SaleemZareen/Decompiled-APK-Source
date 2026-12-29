package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class sa implements ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6458a = new s3(k3.a("com.google.android.gms.measurement")).b("measurement.collection.firebase_global_collection_flag_enabled", true);

    @Override // com.google.android.gms.internal.measurement.ra
    public final boolean zza() {
        return f6458a.e().booleanValue();
    }
}
