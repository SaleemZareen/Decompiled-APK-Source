package com.google.firebase.perf.internal;

/* JADX INFO: compiled from: RemoteConfigManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class k implements com.google.android.gms.tasks.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RemoteConfigManager f9463a;

    private k(RemoteConfigManager remoteConfigManager) {
        this.f9463a = remoteConfigManager;
    }

    public static com.google.android.gms.tasks.g a(RemoteConfigManager remoteConfigManager) {
        return new k(remoteConfigManager);
    }

    @Override // com.google.android.gms.tasks.g
    public void b(Object obj) {
        RemoteConfigManager remoteConfigManager = this.f9463a;
        remoteConfigManager.syncConfigValues(remoteConfigManager.firebaseRemoteConfig.e());
    }
}
