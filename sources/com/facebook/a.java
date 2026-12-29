package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.internal.y;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccessTokenCache.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f3697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0135a f3698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f3699c;

    /* JADX INFO: renamed from: com.facebook.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessTokenCache.java */
    static class C0135a {
        C0135a() {
        }

        public m a() {
            return new m(h.e());
        }
    }

    a(SharedPreferences sharedPreferences, C0135a c0135a) {
        this.f3697a = sharedPreferences;
        this.f3698b = c0135a;
    }

    private AccessToken b() {
        String string = this.f3697a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string != null) {
            try {
                return AccessToken.c(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    private AccessToken c() {
        Bundle bundleH = d().h();
        if (bundleH == null || !m.g(bundleH)) {
            return null;
        }
        return AccessToken.d(bundleH);
    }

    private m d() {
        if (this.f3699c == null) {
            synchronized (this) {
                if (this.f3699c == null) {
                    this.f3699c = this.f3698b.a();
                }
            }
        }
        return this.f3699c;
    }

    private boolean e() {
        return this.f3697a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    private boolean h() {
        return h.v();
    }

    public void a() {
        this.f3697a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (h()) {
            d().a();
        }
    }

    public AccessToken f() {
        if (e()) {
            return b();
        }
        if (!h()) {
            return null;
        }
        AccessToken accessTokenC = c();
        if (accessTokenC == null) {
            return accessTokenC;
        }
        g(accessTokenC);
        d().a();
        return accessTokenC;
    }

    public void g(AccessToken accessToken) {
        y.i(accessToken, "accessToken");
        try {
            this.f3697a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.v().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    public a() {
        this(h.e().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0), new C0135a());
    }
}
