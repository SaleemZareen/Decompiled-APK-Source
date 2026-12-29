package com.facebook.v;

import android.os.Build;
import android.os.Bundle;
import com.facebook.FacebookException;
import com.facebook.internal.r;
import com.facebook.internal.x;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppEvent.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Serializable {
    private static final HashSet<String> k = new HashSet<>();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final JSONObject f4044f;
    private final boolean g;
    private final boolean h;
    private final String i;
    private final String j;

    /* JADX INFO: compiled from: AppEvent.java */
    static class b implements Serializable {
        private static final long serialVersionUID = -2488473066578201069L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f4045f;
        private final boolean g;
        private final boolean h;

        private Object readResolve() throws JSONException {
            return new c(this.f4045f, this.g, this.h, null);
        }
    }

    /* JADX INFO: renamed from: com.facebook.v.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppEvent.java */
    static class C0148c implements Serializable {
        private static final long serialVersionUID = 20160803001L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f4046f;
        private final boolean g;
        private final boolean h;
        private final String i;

        private Object readResolve() throws JSONException {
            return new c(this.f4046f, this.g, this.h, this.i);
        }

        private C0148c(String str, boolean z, boolean z2, String str2) {
            this.f4046f = str;
            this.g = z;
            this.h = z2;
            this.i = str2;
        }
    }

    private String a() {
        if (Build.VERSION.SDK_INT > 19) {
            return g(this.f4044f.toString());
        }
        ArrayList<String> arrayList = new ArrayList();
        Iterator<String> itKeys = this.f4044f.keys();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            sb.append(str);
            sb.append(" = ");
            sb.append(this.f4044f.optString(str));
            sb.append('\n');
        }
        return g(sb.toString());
    }

    private JSONObject d(String str, String str2, Double d2, Bundle bundle, UUID uuid) throws JSONException {
        h(str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_eventName", str2);
        jSONObject.put("_eventName_md5", g(str2));
        jSONObject.put("_logTime", System.currentTimeMillis() / 1000);
        jSONObject.put("_ui", str);
        if (uuid != null) {
            jSONObject.put("_session_id", uuid);
        }
        if (bundle != null) {
            Map<String, String> mapI = i(bundle);
            for (String str3 : mapI.keySet()) {
                jSONObject.put(str3, mapI.get(str3));
            }
        }
        if (d2 != null) {
            jSONObject.put("_valueToSum", d2.doubleValue());
        }
        if (this.h) {
            jSONObject.put("_inBackground", "1");
        }
        if (this.g) {
            jSONObject.put("_implicitlyLogged", "1");
        } else {
            r.h(com.facebook.n.APP_EVENTS, "AppEvents", "Created app event '%s'", jSONObject.toString());
        }
        return jSONObject;
    }

    private static String g(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes("UTF-8");
            messageDigest.update(bytes, 0, bytes.length);
            return com.facebook.v.t.b.c(messageDigest.digest());
        } catch (UnsupportedEncodingException e2) {
            x.S("Failed to generate checksum: ", e2);
            return "1";
        } catch (NoSuchAlgorithmException e3) {
            x.S("Failed to generate checksum: ", e3);
            return "0";
        }
    }

    private static void h(String str) throws FacebookException {
        boolean zContains;
        if (str == null || str.length() == 0 || str.length() > 40) {
            if (str == null) {
                str = "<None Provided>";
            }
            throw new FacebookException(String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", str, 40));
        }
        HashSet<String> hashSet = k;
        synchronized (hashSet) {
            zContains = hashSet.contains(str);
        }
        if (zContains) {
            return;
        }
        if (!str.matches("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$")) {
            throw new FacebookException(String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", str));
        }
        synchronized (hashSet) {
            hashSet.add(str);
        }
    }

    private Map<String, String> i(Bundle bundle) throws FacebookException {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            h(str);
            Object obj = bundle.get(str);
            if (!(obj instanceof String) && !(obj instanceof Number)) {
                throw new FacebookException(String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", obj, str));
            }
            map.put(str, obj.toString());
        }
        com.facebook.v.v.a.b(map);
        com.facebook.v.v.b.d(map, this.i);
        com.facebook.v.s.a.c(map, this.i);
        return map;
    }

    private Object writeReplace() {
        return new C0148c(this.f4044f.toString(), this.g, this.h, this.j);
    }

    public boolean b() {
        return this.g;
    }

    public JSONObject c() {
        return this.f4044f;
    }

    public String e() {
        return this.i;
    }

    public boolean f() {
        if (this.j == null) {
            return true;
        }
        return a().equals(this.j);
    }

    public String toString() {
        return String.format("\"%s\", implicit: %b, json: %s", this.f4044f.optString("_eventName"), Boolean.valueOf(this.g), this.f4044f.toString());
    }

    public c(String str, String str2, Double d2, Bundle bundle, boolean z, boolean z2, UUID uuid) throws JSONException, FacebookException {
        this.g = z;
        this.h = z2;
        this.i = str2;
        this.f4044f = d(str, str2, d2, bundle, uuid);
        this.j = a();
    }

    private c(String str, boolean z, boolean z2, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        this.f4044f = jSONObject;
        this.g = z;
        this.i = jSONObject.optString("_eventName");
        this.j = str2;
        this.h = z2;
    }
}
