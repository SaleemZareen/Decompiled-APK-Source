package com.google.firebase.perf.util;

import android.os.Bundle;

/* JADX INFO: compiled from: ImmutableBundle.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9492b = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f9493a;

    public d() {
        this(new Bundle());
    }

    private e<Integer> d(String str) {
        if (!a(str)) {
            return e.a();
        }
        try {
            return e.b((Integer) this.f9493a.get(str));
        } catch (ClassCastException e2) {
            f9492b.b("Metadata key %s contains type other than int: %s", str, e2.getMessage());
            return e.a();
        }
    }

    public boolean a(String str) {
        return str != null && this.f9493a.containsKey(str);
    }

    public e<Boolean> b(String str) {
        if (!a(str)) {
            return e.a();
        }
        try {
            return e.b((Boolean) this.f9493a.get(str));
        } catch (ClassCastException e2) {
            f9492b.b("Metadata key %s contains type other than boolean: %s", str, e2.getMessage());
            return e.a();
        }
    }

    public e<Float> c(String str) {
        if (!a(str)) {
            return e.a();
        }
        try {
            return e.b((Float) this.f9493a.get(str));
        } catch (ClassCastException e2) {
            f9492b.b("Metadata key %s contains type other than float: %s", str, e2.getMessage());
            return e.a();
        }
    }

    public e<Long> e(String str) {
        e<Integer> eVarD = d(str);
        return eVarD.d() ? e.e(Long.valueOf(eVarD.c().intValue())) : e.a();
    }

    public d(Bundle bundle) {
        this.f9493a = (Bundle) bundle.clone();
    }
}
