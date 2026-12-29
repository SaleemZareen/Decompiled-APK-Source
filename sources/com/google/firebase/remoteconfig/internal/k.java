package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    public static final long j = TimeUnit.HOURS.toSeconds(12);
    static final int[] k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.installations.g f9561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a f9562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f9563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.util.f f9564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Random f9565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f9566f;
    private final ConfigFetchHttpClient g;
    private final n h;
    private final Map<String, String> i;

    /* JADX INFO: compiled from: ConfigFetchHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f9568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f9569c;

        private a(Date date, int i, f fVar, String str) {
            this.f9567a = i;
            this.f9568b = fVar;
            this.f9569c = str;
        }

        public static a a(Date date) {
            return new a(date, 1, null, null);
        }

        public static a b(f fVar, String str) {
            return new a(fVar.e(), 0, fVar, str);
        }

        public static a c(Date date) {
            return new a(date, 2, null, null);
        }

        public f d() {
            return this.f9568b;
        }

        String e() {
            return this.f9569c;
        }

        int f() {
            return this.f9567a;
        }
    }

    public k(com.google.firebase.installations.g gVar, com.google.firebase.analytics.a.a aVar, Executor executor, com.google.android.gms.common.util.f fVar, Random random, e eVar, ConfigFetchHttpClient configFetchHttpClient, n nVar, Map<String, String> map) {
        this.f9561a = gVar;
        this.f9562b = aVar;
        this.f9563c = executor;
        this.f9564d = fVar;
        this.f9565e = random;
        this.f9566f = eVar;
        this.g = configFetchHttpClient;
        this.h = nVar;
        this.i = map;
    }

    private boolean a(long j2, Date date) {
        Date dateE = this.h.e();
        if (dateE.equals(n.f9577d)) {
            return false;
        }
        return date.before(new Date(dateE.getTime() + TimeUnit.SECONDS.toMillis(j2)));
    }

    private FirebaseRemoteConfigServerException b(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iA = firebaseRemoteConfigServerException.a();
        if (iA == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iA == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iA == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iA != 500) {
                switch (iA) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.a(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    private String c(long j2) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j2)));
    }

    private a f(String str, String str2, Date date) throws FirebaseRemoteConfigException {
        try {
            a aVarFetch = this.g.fetch(this.g.c(), str, str2, k(), this.h.d(), this.i, date);
            if (aVarFetch.e() != null) {
                this.h.i(aVarFetch.e());
            }
            this.h.g();
            return aVarFetch;
        } catch (FirebaseRemoteConfigServerException e2) {
            n.a aVarR = r(e2.a(), date);
            if (q(aVarR, e2.a())) {
                throw new FirebaseRemoteConfigFetchThrottledException(aVarR.a().getTime());
            }
            throw b(e2);
        }
    }

    private com.google.android.gms.tasks.j<a> g(String str, String str2, Date date) {
        try {
            a aVarF = f(str, str2, date);
            return aVarF.f() != 0 ? com.google.android.gms.tasks.m.f(aVarF) : this.f9566f.i(aVarF.d()).u(this.f9563c, j.a(aVarF));
        } catch (FirebaseRemoteConfigException e2) {
            return com.google.android.gms.tasks.m.e(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.j<a> h(com.google.android.gms.tasks.j<f> jVar, long j2) {
        com.google.android.gms.tasks.j jVarM;
        Date date = new Date(this.f9564d.a());
        if (jVar.s() && a(j2, date)) {
            return com.google.android.gms.tasks.m.f(a.c(date));
        }
        Date dateI = i(date);
        if (dateI != null) {
            jVarM = com.google.android.gms.tasks.m.e(new FirebaseRemoteConfigFetchThrottledException(c(dateI.getTime() - date.getTime()), dateI.getTime()));
        } else {
            com.google.android.gms.tasks.j<String> jVarC = this.f9561a.c();
            com.google.android.gms.tasks.j<com.google.firebase.installations.k> jVarA = this.f9561a.a(false);
            jVarM = com.google.android.gms.tasks.m.j(jVarC, jVarA).m(this.f9563c, h.a(this, jVarC, jVarA, date));
        }
        return jVarM.m(this.f9563c, i.a(this, date));
    }

    private Date i(Date date) {
        Date dateA = this.h.a().a();
        if (date.before(dateA)) {
            return dateA;
        }
        return null;
    }

    private long j(int i) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = k;
        long millis = timeUnit.toMillis(iArr[Math.min(i, iArr.length) - 1]);
        return (millis / 2) + ((long) this.f9565e.nextInt((int) millis));
    }

    private Map<String, String> k() {
        HashMap map = new HashMap();
        com.google.firebase.analytics.a.a aVar = this.f9562b;
        if (aVar == null) {
            return map;
        }
        for (Map.Entry<String, Object> entry : aVar.a(false).entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    private boolean l(int i) {
        return i == 429 || i == 502 || i == 503 || i == 504;
    }

    static /* synthetic */ com.google.android.gms.tasks.j o(k kVar, com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.j jVar2, Date date, com.google.android.gms.tasks.j jVar3) throws Exception {
        if (jVar.s()) {
            return !jVar2.s() ? com.google.android.gms.tasks.m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", jVar2.n())) : kVar.g((String) jVar.o(), ((com.google.firebase.installations.k) jVar2.o()).b(), date);
        }
        return com.google.android.gms.tasks.m.e(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", jVar.n()));
    }

    static /* synthetic */ com.google.android.gms.tasks.j p(k kVar, Date date, com.google.android.gms.tasks.j jVar) throws Exception {
        kVar.t(jVar, date);
        return jVar;
    }

    private boolean q(n.a aVar, int i) {
        return aVar.b() > 1 || i == 429;
    }

    private n.a r(int i, Date date) {
        if (l(i)) {
            s(date);
        }
        return this.h.a();
    }

    private void s(Date date) {
        int iB = this.h.a().b() + 1;
        this.h.h(iB, new Date(date.getTime() + j(iB)));
    }

    private void t(com.google.android.gms.tasks.j<a> jVar, Date date) {
        if (jVar.s()) {
            this.h.k(date);
            return;
        }
        Exception excN = jVar.n();
        if (excN == null) {
            return;
        }
        if (excN instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.h.l();
        } else {
            this.h.j();
        }
    }

    public com.google.android.gms.tasks.j<a> d() {
        return e(this.h.f());
    }

    public com.google.android.gms.tasks.j<a> e(long j2) {
        return this.f9566f.c().m(this.f9563c, g.a(this, j2));
    }
}
