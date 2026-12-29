package com.facebook.v.w;

import android.os.Bundle;
import android.view.View;
import com.facebook.GraphRequest;
import com.facebook.h;
import com.facebook.internal.x;
import com.facebook.v.m;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ViewOnClickListener.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements View.OnClickListener {
    private static final Set<Integer> j = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f4230f;
    private WeakReference<View> g;
    private WeakReference<View> h;
    private String i;

    /* JADX INFO: compiled from: ViewOnClickListener.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4231f;
        final /* synthetic */ String g;

        a(String str, String str2) {
            this.f4231f = str;
            this.g = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.f(this.f4231f, this.g, new float[0]);
        }
    }

    /* JADX INFO: compiled from: ViewOnClickListener.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ JSONObject f4232f;
        final /* synthetic */ String g;
        final /* synthetic */ String h;

        b(JSONObject jSONObject, String str, String str2) {
            this.f4232f = jSONObject;
            this.g = str;
            this.h = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strQ;
            try {
                String lowerCase = x.r(h.e()).toLowerCase();
                float[] fArrA = com.facebook.v.w.a.a(this.f4232f, lowerCase);
                String strC = com.facebook.v.w.a.c(this.g, f.this.i, lowerCase);
                if (fArrA == null || (strQ = com.facebook.v.u.b.q("SUGGEST_EVENT", fArrA, strC)) == null) {
                    return;
                }
                com.facebook.v.w.b.a(this.h, strQ);
                if (strQ.equals("other")) {
                    return;
                }
                f.f(strQ, this.g, fArrA);
            } catch (Exception unused) {
            }
        }
    }

    private f(View view, View view2, String str) {
        this.f4230f = com.facebook.v.r.g.f.f(view);
        this.h = new WeakReference<>(view);
        this.g = new WeakReference<>(view2);
        this.i = str.toLowerCase().replace("activity", BuildConfig.FLAVOR);
    }

    static void c(View view, View view2, String str) {
        int iHashCode = view.hashCode();
        Set<Integer> set = j;
        if (set.contains(Integer.valueOf(iHashCode))) {
            return;
        }
        com.facebook.v.r.g.f.q(view, new f(view, view2, str));
        set.add(Integer.valueOf(iHashCode));
    }

    private void d(String str, String str2, JSONObject jSONObject) {
        x.k0(new b(jSONObject, str2, str));
    }

    private void e() {
        View view = this.g.get();
        View view2 = this.h.get();
        if (view == null || view2 == null) {
            return;
        }
        try {
            String strB = com.facebook.v.w.b.b(view2);
            if (strB == null) {
                return;
            }
            String strJ = com.facebook.v.r.g.f.j(view2);
            if (g(strB, strJ)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("view", c.b(view, view2));
            jSONObject.put("screenname", this.i);
            d(strB, strJ, jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(String str, String str2, float[] fArr) {
        if (d.d(str)) {
            new m(h.e()).g(str, str2);
        } else if (d.c(str)) {
            h(str, str2, fArr);
        }
    }

    private static boolean g(String str, String str2) {
        String strD = com.facebook.v.w.b.d(str);
        if (strD == null) {
            return false;
        }
        if (strD.equals("other")) {
            return true;
        }
        x.k0(new a(strD, str2));
        return true;
    }

    private static void h(String str, String str2, float[] fArr) {
        Bundle bundle = new Bundle();
        try {
            bundle.putString("event_name", str);
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            for (float f2 : fArr) {
                sb.append(f2);
                sb.append(",");
            }
            jSONObject.put("dense", sb.toString());
            jSONObject.put("button_text", str2);
            bundle.putString("metadata", jSONObject.toString());
            GraphRequest graphRequestL = GraphRequest.L(null, String.format(Locale.US, "%s/suggested_events", h.f()), null, null);
            graphRequestL.a0(bundle);
            graphRequestL.g();
        } catch (JSONException unused) {
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f4230f;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        e();
    }
}
