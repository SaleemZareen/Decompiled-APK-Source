package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class ub implements tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3<Boolean> f6474a = new s3(k3.a("com.google.android.gms.measurement")).b("measurement.scheduler.task_thread.cleanup_on_exit", false);

    @Override // com.google.android.gms.internal.measurement.tb
    public final boolean zza() {
        return f6474a.e().booleanValue();
    }
}
