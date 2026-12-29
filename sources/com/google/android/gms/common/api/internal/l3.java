package com.google.android.gms.common.api.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class l3 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ w f4870f;

    l3(w wVar) {
        this.f4870f = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4870f.r.lock();
        try {
            w.y(this.f4870f);
        } finally {
            this.f4870f.r.unlock();
        }
    }
}
