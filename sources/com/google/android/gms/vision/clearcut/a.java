package com.google.android.gms.vision.clearcut;

import com.google.android.gms.internal.vision.v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ int f7253f;
    private final /* synthetic */ v g;
    private final /* synthetic */ DynamiteClearcutLogger h;

    a(DynamiteClearcutLogger dynamiteClearcutLogger, int i, v vVar) {
        this.h = dynamiteClearcutLogger;
        this.f7253f = i;
        this.g = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.h.zzc.zza(this.f7253f, this.g);
    }
}
