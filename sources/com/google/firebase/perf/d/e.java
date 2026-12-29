package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static e f9355a;

    private e() {
    }

    public static synchronized e e() {
        if (f9355a == null) {
            f9355a = new e();
        }
        return f9355a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.NetworkEventCountBackground";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_rl_network_event_count_bg";
    }

    protected Long d() {
        return 70L;
    }
}
