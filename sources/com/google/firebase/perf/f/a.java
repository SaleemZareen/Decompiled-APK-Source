package com.google.firebase.perf.f;

import com.google.firebase.perf.h.k;
import com.google.firebase.perf.i.h;
import com.google.firebase.perf.internal.GaugeManager;
import com.google.firebase.perf.internal.PerfSession;
import com.google.firebase.perf.internal.SessionManager;
import com.google.firebase.perf.internal.b;
import com.google.firebase.perf.internal.m;
import com.google.firebase.perf.util.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NetworkRequestMetricBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b implements m {
    private static final com.google.firebase.perf.g.a n = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<PerfSession> f9389f;
    private final GaugeManager g;
    private final k h;
    private final h.b i;
    private String j;
    private boolean k;
    private boolean l;
    private final WeakReference<m> m;

    private a(k kVar) {
        this(kVar, com.google.firebase.perf.internal.a.b(), GaugeManager.getInstance());
    }

    public static a c(k kVar) {
        return new a(kVar);
    }

    private boolean g() {
        return this.i.P();
    }

    private boolean h() {
        return this.i.S();
    }

    private static boolean i(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.firebase.perf.internal.m
    public void a(PerfSession perfSession) {
        if (perfSession == null) {
            n.f("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!g() || h()) {
                return;
            }
            this.f9389f.add(perfSession);
        }
    }

    public h b() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.m);
        unregisterForAppState();
        com.google.firebase.perf.i.k[] kVarArrB = PerfSession.b(d());
        if (kVarArrB != null) {
            this.i.L(Arrays.asList(kVarArrB));
        }
        h hVarB = this.i.b();
        if (!com.google.firebase.perf.network.h.c(this.j)) {
            n.a("Dropping network request from a 'User-Agent' that is not allowed");
            return hVarB;
        }
        if (this.k) {
            if (this.l) {
                n.f("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return hVarB;
        }
        this.h.v(hVarB, getAppState());
        this.k = true;
        return hVarB;
    }

    List<PerfSession> d() {
        List<PerfSession> listUnmodifiableList;
        synchronized (this.f9389f) {
            ArrayList arrayList = new ArrayList();
            for (PerfSession perfSession : this.f9389f) {
                if (perfSession != null) {
                    arrayList.add(perfSession);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }

    public long e() {
        return this.i.O();
    }

    public boolean f() {
        return this.i.Q();
    }

    public a j(String str) {
        if (str != null) {
            h.d dVar = h.d.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.hashCode();
            switch (upperCase) {
                case "OPTIONS":
                    dVar = h.d.OPTIONS;
                    break;
                case "GET":
                    dVar = h.d.GET;
                    break;
                case "PUT":
                    dVar = h.d.PUT;
                    break;
                case "HEAD":
                    dVar = h.d.HEAD;
                    break;
                case "POST":
                    dVar = h.d.POST;
                    break;
                case "PATCH":
                    dVar = h.d.PATCH;
                    break;
                case "TRACE":
                    dVar = h.d.TRACE;
                    break;
                case "CONNECT":
                    dVar = h.d.CONNECT;
                    break;
                case "DELETE":
                    dVar = h.d.DELETE;
                    break;
            }
            this.i.U(dVar);
        }
        return this;
    }

    public a k(int i) {
        this.i.V(i);
        return this;
    }

    public a l() {
        this.i.X(h.e.GENERIC_CLIENT_ERROR);
        return this;
    }

    public a m(long j) {
        this.i.Y(j);
        return this;
    }

    public a n(long j) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.m);
        this.i.T(j);
        a(perfSession);
        if (perfSession.f()) {
            this.g.collectGaugeMetricOnce(perfSession.d());
        }
        return this;
    }

    public a o(String str) {
        if (str == null) {
            this.i.N();
            return this;
        }
        if (i(str)) {
            this.i.Z(str);
        } else {
            n.f("The content type of the response is not a valid content-type:" + str);
        }
        return this;
    }

    public a p(long j) {
        this.i.a0(j);
        return this;
    }

    public a q(long j) {
        this.i.b0(j);
        return this;
    }

    public a r(long j) {
        this.i.d0(j);
        if (SessionManager.getInstance().perfSession().f()) {
            this.g.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().d());
        }
        return this;
    }

    public a s(long j) {
        this.i.e0(j);
        return this;
    }

    public a t(String str) {
        if (str != null) {
            this.i.f0(i.e(i.d(str), 2000));
        }
        return this;
    }

    public a u(String str) {
        this.j = str;
        return this;
    }

    public a(k kVar, com.google.firebase.perf.internal.a aVar, GaugeManager gaugeManager) {
        super(aVar);
        this.i = h.C0();
        this.m = new WeakReference<>(this);
        this.h = kVar;
        this.g = gaugeManager;
        this.f9389f = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
