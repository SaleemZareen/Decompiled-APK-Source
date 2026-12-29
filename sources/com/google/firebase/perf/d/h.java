package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends t<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static h f9358a;

    private h() {
    }

    public static synchronized h e() {
        if (f9358a == null) {
            f9358a = new h();
        }
        return f9358a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.TimeLimitSec";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_rl_time_limit_sec";
    }

    protected Long d() {
        return 600L;
    }
}
