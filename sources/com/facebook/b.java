package com.facebook;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.internal.x;
import com.facebook.internal.y;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccessTokenManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile b f3700f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.p.a.a f3701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.a f3702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessToken f3703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f3704d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f3705e = new Date(0);

    /* JADX INFO: compiled from: AccessTokenManager.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AccessToken.b f3706f;

        a(AccessToken.b bVar) {
            this.f3706f = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.k(this.f3706f);
        }
    }

    /* JADX INFO: renamed from: com.facebook.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessTokenManager.java */
    class C0136b implements GraphRequest.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f3707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f3708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Set f3709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set f3710d;

        C0136b(b bVar, AtomicBoolean atomicBoolean, Set set, Set set2, Set set3) {
            this.f3707a = atomicBoolean;
            this.f3708b = set;
            this.f3709c = set2;
            this.f3710d = set3;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(k kVar) {
            JSONArray jSONArrayOptJSONArray;
            JSONObject jSONObjectH = kVar.h();
            if (jSONObjectH == null || (jSONArrayOptJSONArray = jSONObjectH.optJSONArray("data")) == null) {
                return;
            }
            this.f3707a.set(true);
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("permission");
                    String strOptString2 = jSONObjectOptJSONObject.optString("status");
                    if (!x.O(strOptString) && !x.O(strOptString2)) {
                        String lowerCase = strOptString2.toLowerCase(Locale.US);
                        if (lowerCase.equals("granted")) {
                            this.f3708b.add(strOptString);
                        } else if (lowerCase.equals("declined")) {
                            this.f3709c.add(strOptString);
                        } else if (lowerCase.equals("expired")) {
                            this.f3710d.add(strOptString);
                        } else {
                            Log.w("AccessTokenManager", "Unexpected status: " + lowerCase);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.java */
    class c implements GraphRequest.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f3711a;

        c(b bVar, e eVar) {
            this.f3711a = eVar;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(k kVar) {
            JSONObject jSONObjectH = kVar.h();
            if (jSONObjectH == null) {
                return;
            }
            this.f3711a.f3718a = jSONObjectH.optString("access_token");
            this.f3711a.f3719b = jSONObjectH.optInt("expires_at");
            this.f3711a.f3720c = Long.valueOf(jSONObjectH.optLong("data_access_expiration_time"));
            this.f3711a.f3721d = jSONObjectH.optString("graph_domain", null);
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.java */
    class d implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AccessToken f3712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AccessToken.b f3713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f3714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f3715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Set f3716e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Set f3717f;
        final /* synthetic */ Set g;

        d(AccessToken accessToken, AccessToken.b bVar, AtomicBoolean atomicBoolean, e eVar, Set set, Set set2, Set set3) {
            this.f3712a = accessToken;
            this.f3713b = bVar;
            this.f3714c = atomicBoolean;
            this.f3715d = eVar;
            this.f3716e = set;
            this.f3717f = set2;
            this.g = set3;
        }

        @Override // com.facebook.j.a
        public void a(j jVar) throws Throwable {
            AccessToken accessToken;
            try {
                if (b.h().g() != null && b.h().g().r() == this.f3712a.r()) {
                    if (!this.f3714c.get()) {
                        e eVar = this.f3715d;
                        if (eVar.f3718a == null && eVar.f3719b == 0) {
                            AccessToken.b bVar = this.f3713b;
                            if (bVar != null) {
                                bVar.a(new FacebookException("Failed to refresh access token"));
                            }
                            b.this.f3704d.set(false);
                            AccessToken.b bVar2 = this.f3713b;
                            return;
                        }
                    }
                    String strQ = this.f3715d.f3718a;
                    if (strQ == null) {
                        strQ = this.f3712a.q();
                    }
                    accessToken = accessToken;
                    AccessToken accessToken2 = new AccessToken(strQ, this.f3712a.f(), this.f3712a.r(), this.f3714c.get() ? this.f3716e : this.f3712a.n(), this.f3714c.get() ? this.f3717f : this.f3712a.i(), this.f3714c.get() ? this.g : this.f3712a.j(), this.f3712a.p(), this.f3715d.f3719b != 0 ? new Date(((long) this.f3715d.f3719b) * 1000) : this.f3712a.k(), new Date(), this.f3715d.f3720c != null ? new Date(1000 * this.f3715d.f3720c.longValue()) : this.f3712a.h(), this.f3715d.f3721d);
                    try {
                        b.h().m(accessToken);
                        b.this.f3704d.set(false);
                        AccessToken.b bVar3 = this.f3713b;
                        if (bVar3 != null) {
                            bVar3.b(accessToken);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        b.this.f3704d.set(false);
                        AccessToken.b bVar4 = this.f3713b;
                        if (bVar4 != null && accessToken != null) {
                            bVar4.b(accessToken);
                        }
                        throw th;
                    }
                }
                AccessToken.b bVar5 = this.f3713b;
                if (bVar5 != null) {
                    bVar5.a(new FacebookException("No current access token to refresh"));
                }
                b.this.f3704d.set(false);
                AccessToken.b bVar6 = this.f3713b;
            } catch (Throwable th2) {
                th = th2;
                accessToken = null;
            }
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f3720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f3721d;

        private e() {
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    b(a.p.a.a aVar, com.facebook.a aVar2) {
        y.i(aVar, "localBroadcastManager");
        y.i(aVar2, "accessTokenCache");
        this.f3701a = aVar;
        this.f3702b = aVar2;
    }

    private static GraphRequest c(AccessToken accessToken, GraphRequest.f fVar) {
        Bundle bundle = new Bundle();
        bundle.putString("grant_type", "fb_extend_sso_token");
        bundle.putString("client_id", accessToken.f());
        return new GraphRequest(accessToken, "oauth/access_token", bundle, l.GET, fVar);
    }

    private static GraphRequest d(AccessToken accessToken, GraphRequest.f fVar) {
        return new GraphRequest(accessToken, "me/permissions", new Bundle(), l.GET, fVar);
    }

    static b h() {
        if (f3700f == null) {
            synchronized (b.class) {
                if (f3700f == null) {
                    f3700f = new b(a.p.a.a.b(h.e()), new com.facebook.a());
                }
            }
        }
        return f3700f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(AccessToken.b bVar) {
        AccessToken accessToken = this.f3703c;
        if (accessToken == null) {
            if (bVar != null) {
                bVar.a(new FacebookException("No current access token to refresh"));
            }
        } else {
            if (!this.f3704d.compareAndSet(false, true)) {
                if (bVar != null) {
                    bVar.a(new FacebookException("Refresh already in progress"));
                    return;
                }
                return;
            }
            this.f3705e = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            e eVar = new e(null);
            j jVar = new j(d(accessToken, new C0136b(this, atomicBoolean, hashSet, hashSet2, hashSet3)), c(accessToken, new c(this, eVar)));
            jVar.d(new d(accessToken, bVar, atomicBoolean, eVar, hashSet, hashSet2, hashSet3));
            jVar.j();
        }
    }

    private void l(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(h.e(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.f3701a.d(intent);
    }

    private void n(AccessToken accessToken, boolean z) {
        AccessToken accessToken2 = this.f3703c;
        this.f3703c = accessToken;
        this.f3704d.set(false);
        this.f3705e = new Date(0L);
        if (z) {
            if (accessToken != null) {
                this.f3702b.g(accessToken);
            } else {
                this.f3702b.a();
                x.g(h.e());
            }
        }
        if (x.b(accessToken2, accessToken)) {
            return;
        }
        l(accessToken2, accessToken);
        o();
    }

    private void o() {
        Context contextE = h.e();
        AccessToken accessTokenG = AccessToken.g();
        AlarmManager alarmManager = (AlarmManager) contextE.getSystemService("alarm");
        if (!AccessToken.s() || accessTokenG.k() == null || alarmManager == null) {
            return;
        }
        Intent intent = new Intent(contextE, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        try {
            alarmManager.set(1, accessTokenG.k().getTime(), PendingIntent.getBroadcast(contextE, 0, intent, 0));
        } catch (Exception unused) {
        }
    }

    private boolean p() {
        if (this.f3703c == null) {
            return false;
        }
        Long lValueOf = Long.valueOf(new Date().getTime());
        return this.f3703c.p().a() && lValueOf.longValue() - this.f3705e.getTime() > 3600000 && lValueOf.longValue() - this.f3703c.m().getTime() > 86400000;
    }

    void e() {
        AccessToken accessToken = this.f3703c;
        l(accessToken, accessToken);
    }

    void f() {
        if (p()) {
            j(null);
        }
    }

    AccessToken g() {
        return this.f3703c;
    }

    boolean i() {
        AccessToken accessTokenF = this.f3702b.f();
        if (accessTokenF == null) {
            return false;
        }
        n(accessTokenF, false);
        return true;
    }

    void j(AccessToken.b bVar) {
        if (Looper.getMainLooper().equals(Looper.myLooper())) {
            k(bVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new a(bVar));
        }
    }

    void m(AccessToken accessToken) {
        n(accessToken, true);
    }
}
