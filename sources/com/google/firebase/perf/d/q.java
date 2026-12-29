package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class q extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static q f9367a;

    private q() {
    }

    public static synchronized q e() {
        if (f9367a == null) {
            f9367a = new q();
        }
        return f9367a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.TraceEventCountBackground";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_rl_trace_event_count_bg";
    }

    protected Long d() {
        return 30L;
    }
}
