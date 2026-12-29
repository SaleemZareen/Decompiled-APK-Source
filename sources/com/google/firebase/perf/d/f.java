package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f9356a;

    private f() {
    }

    public static synchronized f e() {
        if (f9356a == null) {
            f9356a = new f();
        }
        return f9356a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.NetworkEventCountForeground";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_rl_network_event_count_fg";
    }

    protected Long d() {
        return 700L;
    }
}
