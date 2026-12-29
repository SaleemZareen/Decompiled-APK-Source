package com.google.firebase.perf.internal;

import android.content.Context;
import java.net.URI;

/* JADX INFO: compiled from: FirebasePerfNetworkValidator.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9450c = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.perf.i.h f9451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9452b;

    e(com.google.firebase.perf.i.h hVar, Context context) {
        this.f9452b = context;
        this.f9451a = hVar;
    }

    private URI g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e2) {
            f9450c.j("getResultUrl throws exception %s", e2.getMessage());
            return null;
        }
    }

    private boolean h(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return com.google.firebase.perf.util.g.a(uri, context);
    }

    private boolean i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    private boolean j(String str) {
        return i(str);
    }

    private boolean k(String str) {
        return (str == null || i(str) || str.length() > 255) ? false : true;
    }

    private boolean m(int i) {
        return i > 0;
    }

    private boolean n(long j) {
        return j >= 0;
    }

    private boolean o(int i) {
        return i == -1 || i > 0;
    }

    private boolean p(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || "https".equalsIgnoreCase(str);
    }

    private boolean q(long j) {
        return j >= 0;
    }

    private boolean r(String str) {
        return str == null;
    }

    @Override // com.google.firebase.perf.internal.j
    public boolean c() {
        if (j(this.f9451a.t0())) {
            f9450c.f("URL is missing:" + this.f9451a.t0());
            return false;
        }
        URI uriG = g(this.f9451a.t0());
        if (uriG == null) {
            f9450c.f("URL cannot be parsed");
            return false;
        }
        if (!h(uriG, this.f9452b)) {
            f9450c.f("URL fails allowlist rule: " + uriG);
            return false;
        }
        if (!k(uriG.getHost())) {
            f9450c.f("URL host is null or invalid");
            return false;
        }
        if (!p(uriG.getScheme())) {
            f9450c.f("URL scheme is null or invalid");
            return false;
        }
        if (!r(uriG.getUserInfo())) {
            f9450c.f("URL user info is null");
            return false;
        }
        if (!o(uriG.getPort())) {
            f9450c.f("URL port is less than or equal to 0");
            return false;
        }
        if (!l(this.f9451a.v0() ? this.f9451a.j0() : null)) {
            f9450c.f("HTTP Method is null or invalid: " + this.f9451a.j0());
            return false;
        }
        if (this.f9451a.w0() && !m(this.f9451a.k0())) {
            f9450c.f("HTTP ResponseCode is a negative value:" + this.f9451a.k0());
            return false;
        }
        if (this.f9451a.x0() && !n(this.f9451a.n0())) {
            f9450c.f("Request Payload is a negative value:" + this.f9451a.n0());
            return false;
        }
        if (this.f9451a.y0() && !n(this.f9451a.p0())) {
            f9450c.f("Response Payload is a negative value:" + this.f9451a.p0());
            return false;
        }
        if (!this.f9451a.u0() || this.f9451a.h0() <= 0) {
            f9450c.f("Start time of the request is null, or zero, or a negative value:" + this.f9451a.h0());
            return false;
        }
        if (this.f9451a.z0() && !q(this.f9451a.q0())) {
            f9450c.f("Time to complete the request is a negative value:" + this.f9451a.q0());
            return false;
        }
        if (this.f9451a.B0() && !q(this.f9451a.s0())) {
            f9450c.f("Time from the start of the request to the start of the response is null or a negative value:" + this.f9451a.s0());
            return false;
        }
        if (this.f9451a.A0() && this.f9451a.r0() > 0) {
            if (this.f9451a.w0()) {
                return true;
            }
            f9450c.f("Did not receive a HTTP Response Code");
            return false;
        }
        f9450c.f("Time from the start of the request to the end of the response is null, negative or zero:" + this.f9451a.r0());
        return false;
    }

    boolean l(com.google.firebase.perf.i.h.d dVar) {
        return (dVar == null || dVar == com.google.firebase.perf.i.h.d.HTTP_METHOD_UNKNOWN) ? false : true;
    }
}
