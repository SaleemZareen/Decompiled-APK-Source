package com.google.firebase.perf.metrics;

import com.google.firebase.perf.i.k;
import com.google.firebase.perf.i.m;
import com.google.firebase.perf.internal.PerfSession;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: TraceMetricBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Trace f9469a;

    a(Trace trace) {
        this.f9469a = trace;
    }

    m a() {
        m.b bVarW0 = m.w0();
        bVarW0.X(this.f9469a.e());
        bVarW0.U(this.f9469a.g().d());
        bVarW0.V(this.f9469a.g().c(this.f9469a.d()));
        for (Counter counter : this.f9469a.c().values()) {
            bVarW0.T(counter.b(), counter.a());
        }
        List<Trace> listH = this.f9469a.h();
        if (!listH.isEmpty()) {
            Iterator<Trace> it = listH.iterator();
            while (it.hasNext()) {
                bVarW0.P(new a(it.next()).a());
            }
        }
        bVarW0.S(this.f9469a.getAttributes());
        k[] kVarArrB = PerfSession.b(this.f9469a.f());
        if (kVarArrB != null) {
            bVarW0.L(Arrays.asList(kVarArrB));
        }
        return bVarW0.b();
    }
}
