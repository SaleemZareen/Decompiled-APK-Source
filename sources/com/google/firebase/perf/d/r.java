package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class r extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static r f9368a;

    private r() {
    }

    public static synchronized r e() {
        if (f9368a == null) {
            f9368a = new r();
        }
        return f9368a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.TraceEventCountForeground";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_rl_trace_event_count_fg";
    }

    protected Long d() {
        return 300L;
    }
}
