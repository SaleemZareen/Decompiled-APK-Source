package com.google.firebase.perf.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: FirebasePerfTraceValidator.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9453b = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.perf.i.m f9454a;

    f(com.google.firebase.perf.i.m mVar) {
        this.f9454a = mVar;
    }

    private boolean g(com.google.firebase.perf.i.m mVar) {
        return h(mVar, 0);
    }

    private boolean h(com.google.firebase.perf.i.m mVar, int i) {
        if (mVar == null) {
            return false;
        }
        if (i > 1) {
            f9453b.i("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry<String, Long> entry : mVar.h0().entrySet()) {
            if (!k(entry.getKey())) {
                f9453b.i("invalid CounterId:" + entry.getKey());
                return false;
            }
            if (!l(entry.getValue())) {
                f9453b.i("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator<com.google.firebase.perf.i.m> it = mVar.q0().iterator();
        while (it.hasNext()) {
            if (!h(it.next(), i + 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean i(com.google.firebase.perf.i.m mVar) {
        if (mVar.g0() > 0) {
            return true;
        }
        Iterator<com.google.firebase.perf.i.m> it = mVar.q0().iterator();
        while (it.hasNext()) {
            if (it.next().g0() > 0) {
                return true;
            }
        }
        return false;
    }

    private boolean j(Map<String, String> map) {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String strD = j.d(it.next());
            if (strD != null) {
                f9453b.i(strD);
                return false;
            }
        }
        return true;
    }

    private boolean k(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f9453b.i("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f9453b.i("counterId exceeded max length 100");
        return false;
    }

    private boolean l(Long l) {
        return l != null;
    }

    private boolean m(com.google.firebase.perf.i.m mVar, int i) {
        if (mVar == null) {
            f9453b.i("TraceMetric is null");
            return false;
        }
        if (i > 1) {
            f9453b.i("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!o(mVar.o0())) {
            f9453b.i("invalid TraceId:" + mVar.o0());
            return false;
        }
        if (!n(mVar)) {
            f9453b.i("invalid TraceDuration:" + mVar.k0());
            return false;
        }
        if (!mVar.r0()) {
            f9453b.i("clientStartTimeUs is null.");
            return false;
        }
        Iterator<com.google.firebase.perf.i.m> it = mVar.q0().iterator();
        while (it.hasNext()) {
            if (!m(it.next(), i + 1)) {
                return false;
            }
        }
        return j(mVar.i0());
    }

    private boolean n(com.google.firebase.perf.i.m mVar) {
        return mVar != null && mVar.k0() > 0;
    }

    private boolean o(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    @Override // com.google.firebase.perf.internal.j
    public boolean c() {
        if (!m(this.f9454a, 0)) {
            f9453b.i("Invalid Trace:" + this.f9454a.o0());
            return false;
        }
        if (!i(this.f9454a) || g(this.f9454a)) {
            return true;
        }
        f9453b.i("Invalid Counters for Trace:" + this.f9454a.o0());
        return false;
    }
}
