package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class j extends t<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static j f9360a;

    protected j() {
    }

    protected static synchronized j e() {
        if (f9360a == null) {
            f9360a = new j();
        }
        return f9360a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "com.google.firebase.perf.SdkEnabled";
    }

    @Override // com.google.firebase.perf.d.t
    protected String c() {
        return "fpr_enabled";
    }

    protected Boolean d() {
        return Boolean.TRUE;
    }
}
