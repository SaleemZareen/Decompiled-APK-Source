package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class s extends t<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f9369a;

    private s() {
    }

    protected static synchronized s e() {
        if (f9369a == null) {
            f9369a = new s();
        }
        return f9369a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.TraceSamplingRate";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_vc_trace_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(1.0f);
    }
}
