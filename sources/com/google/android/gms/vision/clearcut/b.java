package com.google.android.gms.vision.clearcut;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7255b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7256c = Long.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f7254a = Math.round(30000.0d);

    public b(double d2) {
    }

    public final boolean a() {
        synchronized (this.f7255b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f7256c + this.f7254a > jCurrentTimeMillis) {
                return false;
            }
            this.f7256c = jCurrentTimeMillis;
            return true;
        }
    }
}
