package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class p extends t<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static p f9366a;

    private p() {
    }

    public static synchronized p e() {
        if (f9366a == null) {
            f9366a = new p();
        }
        return f9366a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.SessionSamplingRate";
    }

    @Override // com.google.firebase.perf.d.t
    protected String b() {
        return "sessions_sampling_percentage";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_vc_session_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(0.01f);
    }
}
