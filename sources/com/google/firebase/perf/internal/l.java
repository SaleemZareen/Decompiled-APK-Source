package com.google.firebase.perf.internal;

/* JADX INFO: compiled from: RemoteConfigManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class l implements com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RemoteConfigManager f9464a;

    private l(RemoteConfigManager remoteConfigManager) {
        this.f9464a = remoteConfigManager;
    }

    public static com.google.android.gms.tasks.f a(RemoteConfigManager remoteConfigManager) {
        return new l(remoteConfigManager);
    }

    @Override // com.google.android.gms.tasks.f
    public void c(Exception exc) {
        this.f9464a.firebaseRemoteConfigLastFetchTimestampMs = RemoteConfigManager.FETCH_NEVER_HAPPENED_TIMESTAMP_MS;
    }
}
