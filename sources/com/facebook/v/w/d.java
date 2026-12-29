package com.facebook.v.w;

import android.app.Activity;
import com.facebook.h;
import com.facebook.internal.l;
import com.facebook.internal.m;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: SuggestedEventsManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f4225a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f4226b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f4227c = new HashSet();

    public static synchronized void a() {
        AtomicBoolean atomicBoolean = f4225a;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        b();
    }

    private static void b() {
        String strM;
        File fileK;
        try {
            l lVarO = m.o(h.f(), false);
            if (lVarO == null || (strM = lVarO.m()) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM);
            if (jSONObject.has("production_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("production_events");
                for (int i = 0; i < jSONArray.length(); i++) {
                    f4226b.add(jSONArray.getString(i));
                }
            }
            if (jSONObject.has("eligible_for_prediction_events")) {
                JSONArray jSONArray2 = jSONObject.getJSONArray("eligible_for_prediction_events");
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    f4227c.add(jSONArray2.getString(i2));
                }
            }
            if ((f4226b.isEmpty() && f4227c.isEmpty()) || (fileK = com.facebook.v.u.b.k("SUGGEST_EVENT")) == null) {
                return;
            }
            a.d(fileK);
            Activity activityP = com.facebook.v.t.a.p();
            if (activityP != null) {
                e(activityP);
            }
        } catch (Exception unused) {
        }
    }

    static boolean c(String str) {
        return f4227c.contains(str);
    }

    static boolean d(String str) {
        return f4226b.contains(str);
    }

    public static void e(Activity activity) {
        try {
            if (f4225a.get() && a.f() && (!f4226b.isEmpty() || !f4227c.isEmpty())) {
                e.f(activity);
            } else {
                e.h(activity);
            }
        } catch (Exception unused) {
        }
    }
}
