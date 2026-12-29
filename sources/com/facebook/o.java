package com.facebook;

import android.content.SharedPreferences;
import com.facebook.internal.y;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProfileCache.java */
/* JADX INFO: loaded from: classes.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f4001a = h.e().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);

    o() {
    }

    void a() {
        this.f4001a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }

    Profile b() {
        String string = this.f4001a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string != null) {
            try {
                return new Profile(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    void c(Profile profile) {
        y.i(profile, "profile");
        JSONObject jSONObjectF = profile.f();
        if (jSONObjectF != null) {
            this.f4001a.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObjectF.toString()).apply();
        }
    }
}
