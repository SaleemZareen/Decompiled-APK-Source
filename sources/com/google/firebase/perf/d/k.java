package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class k extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f9361a;

    private k() {
    }

    public static synchronized k e() {
        if (f9361a == null) {
            f9361a = new k();
        }
        return f9361a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // com.google.firebase.perf.d.t
    protected String b() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
    }

    protected Long d() {
        return 0L;
    }
}
