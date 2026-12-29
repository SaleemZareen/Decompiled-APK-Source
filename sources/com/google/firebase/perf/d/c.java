package com.google.firebase.perf.d;

/* JADX INFO: compiled from: ConfigurationConstants.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends t<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f9352a;

    private c() {
    }

    protected static synchronized c d() {
        if (f9352a == null) {
            f9352a = new c();
        }
        return f9352a;
    }

    @Override // com.google.firebase.perf.d.t
    protected String a() {
        return "isEnabled";
    }

    @Override // com.google.firebase.perf.d.t
    protected String b() {
        return "firebase_performance_collection_enabled";
    }
}
