package com.google.firebase.crashlytics.d.m.j;

import android.text.TextUtils;
import com.google.firebase.crashlytics.d.g.l;
import com.google.firebase.crashlytics.d.j.c;
import com.google.firebase.crashlytics.d.m.i.f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsSpiCall.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.j.b f8545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.b f8546c;

    public a(String str, com.google.firebase.crashlytics.d.j.b bVar) {
        this(str, bVar, com.google.firebase.crashlytics.d.b.f());
    }

    private com.google.firebase.crashlytics.d.j.a b(com.google.firebase.crashlytics.d.j.a aVar, f fVar) {
        c(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", fVar.f8538a);
        c(aVar, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(aVar, "X-CRASHLYTICS-API-CLIENT-VERSION", l.i());
        c(aVar, "Accept", "application/json");
        c(aVar, "X-CRASHLYTICS-DEVICE-MODEL", fVar.f8539b);
        c(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", fVar.f8540c);
        c(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", fVar.f8541d);
        c(aVar, "X-CRASHLYTICS-INSTALLATION-ID", fVar.f8542e.a());
        return aVar;
    }

    private void c(com.google.firebase.crashlytics.d.j.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e2) {
            this.f8546c.c("Failed to parse settings JSON from " + this.f8544a, e2);
            this.f8546c.b("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> f(f fVar) {
        HashMap map = new HashMap();
        map.put("build_version", fVar.h);
        map.put("display_version", fVar.g);
        map.put("source", Integer.toString(fVar.i));
        String str = fVar.f8543f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // com.google.firebase.crashlytics.d.m.j.b
    public JSONObject a(f fVar, boolean z) {
        if (!z) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapF = f(fVar);
            com.google.firebase.crashlytics.d.j.a aVarD = d(mapF);
            b(aVarD, fVar);
            this.f8546c.b("Requesting settings from " + this.f8544a);
            this.f8546c.b("Settings query params were: " + mapF);
            return g(aVarD.c());
        } catch (IOException e2) {
            this.f8546c.e("Settings request failed.", e2);
            return null;
        }
    }

    protected com.google.firebase.crashlytics.d.j.a d(Map<String, String> map) {
        com.google.firebase.crashlytics.d.j.a aVarA = this.f8545b.a(this.f8544a, map);
        aVarA.d("User-Agent", "Crashlytics Android SDK/" + l.i());
        aVarA.d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
        return aVarA;
    }

    JSONObject g(c cVar) {
        int iB = cVar.b();
        this.f8546c.b("Settings result was: " + iB);
        if (h(iB)) {
            return e(cVar.a());
        }
        this.f8546c.d("Failed to retrieve settings from " + this.f8544a);
        return null;
    }

    boolean h(int i) {
        return i == 200 || i == 201 || i == 202 || i == 203;
    }

    a(String str, com.google.firebase.crashlytics.d.j.b bVar, com.google.firebase.crashlytics.d.b bVar2) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f8546c = bVar2;
        this.f8545b = bVar;
        this.f8544a = str;
    }
}
