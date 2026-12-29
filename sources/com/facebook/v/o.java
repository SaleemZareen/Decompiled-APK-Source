package com.facebook.v;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionEventsState.java */
/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<c> f4077a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<c> f4078b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.facebook.internal.a f4080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4081e;

    public o(com.facebook.internal.a aVar, String str) {
        this.f4080d = aVar;
        this.f4081e = str;
    }

    private void f(GraphRequest graphRequest, Context context, int i, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject;
        try {
            jSONObject = com.facebook.v.t.c.a(com.facebook.v.t.c.b.CUSTOM_APP_EVENTS, this.f4080d, this.f4081e, z, context);
            if (this.f4079c > 0) {
                jSONObject.put("num_skipped_events", i);
            }
        } catch (JSONException unused) {
            jSONObject = new JSONObject();
        }
        graphRequest.Y(jSONObject);
        Bundle bundleY = graphRequest.y();
        if (bundleY == null) {
            bundleY = new Bundle();
        }
        String string = jSONArray.toString();
        if (string != null) {
            bundleY.putString("custom_events", string);
            graphRequest.c0(string);
        }
        graphRequest.a0(bundleY);
    }

    public synchronized void a(c cVar) {
        if (this.f4077a.size() + this.f4078b.size() >= 1000) {
            this.f4079c++;
        } else {
            this.f4077a.add(cVar);
        }
    }

    public synchronized void b(boolean z) {
        if (z) {
            this.f4077a.addAll(this.f4078b);
        }
        this.f4078b.clear();
        this.f4079c = 0;
    }

    public synchronized int c() {
        return this.f4077a.size();
    }

    public synchronized List<c> d() {
        List<c> list;
        list = this.f4077a;
        this.f4077a = new ArrayList();
        return list;
    }

    public int e(GraphRequest graphRequest, Context context, boolean z, boolean z2) {
        synchronized (this) {
            int i = this.f4079c;
            com.facebook.v.s.a.d(this.f4078b);
            this.f4078b.addAll(this.f4077a);
            this.f4077a.clear();
            JSONArray jSONArray = new JSONArray();
            for (c cVar : this.f4078b) {
                if (!cVar.f()) {
                    x.T("Event with invalid checksum: %s", cVar.toString());
                } else if (z || !cVar.b()) {
                    jSONArray.put(cVar.c());
                }
            }
            if (jSONArray.length() == 0) {
                return 0;
            }
            f(graphRequest, context, i, jSONArray, z2);
            return jSONArray.length();
        }
    }
}
