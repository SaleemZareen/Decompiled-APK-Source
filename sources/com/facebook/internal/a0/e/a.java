package com.facebook.internal.a0.e;

import com.facebook.internal.a0.c;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ErrorReportData.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f3789c;

    public a(String str) {
        this.f3789c = Long.valueOf(System.currentTimeMillis() / 1000);
        this.f3788b = str;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("error_log_");
        stringBuffer.append(this.f3789c);
        stringBuffer.append(".json");
        this.f3787a = stringBuffer.toString();
    }

    public void a() {
        c.a(this.f3787a);
    }

    public int b(a aVar) {
        Long l = this.f3789c;
        if (l == null) {
            return -1;
        }
        Long l2 = aVar.f3789c;
        if (l2 == null) {
            return 1;
        }
        return l2.compareTo(l);
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l = this.f3789c;
            if (l != null) {
                jSONObject.put("timestamp", l);
            }
            jSONObject.put("error_message", this.f3788b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean d() {
        return (this.f3788b == null || this.f3789c == null) ? false : true;
    }

    public void e() {
        if (d()) {
            c.i(this.f3787a, toString());
        }
    }

    public String toString() {
        JSONObject jSONObjectC = c();
        if (jSONObjectC == null) {
            return null;
        }
        return jSONObjectC.toString();
    }

    public a(File file) {
        String name = file.getName();
        this.f3787a = name;
        JSONObject jSONObjectG = c.g(name, true);
        if (jSONObjectG != null) {
            this.f3789c = Long.valueOf(jSONObjectG.optLong("timestamp", 0L));
            this.f3788b = jSONObjectG.optString("error_message", null);
        }
    }
}
