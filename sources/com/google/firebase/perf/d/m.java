package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class m extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f9363a;

    private m() {
    }

    public static synchronized m e() {
        if (f9363a == null) {
            f9363a = new m();
        }
        return f9363a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.SessionsMaxDurationMinutes";
    }

    @Override // com.google.firebase.perf.d.t
    protected String b() {
        return "sessions_max_length_minutes";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_session_max_duration_min";
    }

    protected Long d() {
        return 240L;
    }
}
