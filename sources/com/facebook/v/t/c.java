package com.facebook.v.t;

import android.content.Context;
import com.facebook.internal.r;
import com.facebook.internal.x;
import com.facebook.n;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppEventsLoggerUtility.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<b, String> f4166a = new a();

    /* JADX INFO: compiled from: AppEventsLoggerUtility.java */
    static class a extends HashMap<b, String> {
        a() {
            put(b.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL");
            put(b.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS");
        }
    }

    /* JADX INFO: compiled from: AppEventsLoggerUtility.java */
    public enum b {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS
    }

    public static JSONObject a(b bVar, com.facebook.internal.a aVar, String str, boolean z, Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f4166a.get(bVar));
        String strE = com.facebook.v.g.e();
        if (strE != null) {
            jSONObject.put("app_user_id", strE);
        }
        x.l0(jSONObject, aVar, str, z);
        try {
            x.m0(jSONObject, context);
        } catch (Exception e2) {
            r.h(n.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e2.toString());
        }
        jSONObject.put("application_package_name", context.getPackageName());
        return jSONObject;
    }
}
