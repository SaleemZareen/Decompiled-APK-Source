package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class g extends t<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g f9357a;

    private g() {
    }

    protected static synchronized g e() {
        if (f9357a == null) {
            f9357a = new g();
        }
        return f9357a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.NetworkRequestSamplingRate";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_vc_network_request_sampling_rate";
    }

    protected Float d() {
        return Float.valueOf(1.0f);
    }
}
