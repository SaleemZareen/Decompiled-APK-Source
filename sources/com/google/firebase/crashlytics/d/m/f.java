package com.google.firebase.crashlytics.d.m;

import com.google.firebase.crashlytics.d.g.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsJsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f8530a;

    f(q qVar) {
        this.f8530a = qVar;
    }

    private static g a(int i) {
        return i != 3 ? new b() : new h();
    }

    public com.google.firebase.crashlytics.d.m.i.e b(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.f8530a, jSONObject);
    }
}
