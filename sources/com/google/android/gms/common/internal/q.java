package com.google.android.gms.common.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q f5067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final RootTelemetryConfiguration f5068c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RootTelemetryConfiguration f5069a;

    private q() {
    }

    public static synchronized q b() {
        if (f5067b == null) {
            f5067b = new q();
        }
        return f5067b;
    }

    public RootTelemetryConfiguration a() {
        return this.f5069a;
    }

    public final synchronized void c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        try {
            if (rootTelemetryConfiguration == null) {
                this.f5069a = f5068c;
                return;
            }
            RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f5069a;
            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.a2() < rootTelemetryConfiguration.a2()) {
                this.f5069a = rootTelemetryConfiguration;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
