package com.google.firebase.crashlytics.d.e;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BreadcrumbAnalyticsEventReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements b, com.google.firebase.crashlytics.d.f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.crashlytics.d.f.a f8121a;

    private static String b(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // com.google.firebase.crashlytics.d.f.b
    public void a(com.google.firebase.crashlytics.d.f.a aVar) {
        this.f8121a = aVar;
        com.google.firebase.crashlytics.d.b.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.google.firebase.crashlytics.d.e.b
    public void y(String str, Bundle bundle) {
        com.google.firebase.crashlytics.d.f.a aVar = this.f8121a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                com.google.firebase.crashlytics.d.b.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
