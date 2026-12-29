package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: ConfigGetParameterHandler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.common.util.d f9570f;
    private final String g;
    private final f h;

    private l(com.google.android.gms.common.util.d dVar, String str, f fVar) {
        this.f9570f = dVar;
        this.g = str;
        this.h = fVar;
    }

    public static Runnable a(com.google.android.gms.common.util.d dVar, String str, f fVar) {
        return new l(dVar, str, fVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9570f.a(this.g, this.h);
    }
}
