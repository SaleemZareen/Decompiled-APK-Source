package com.facebook.v.t;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4173a = "com.facebook.v.t.g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f4174b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f4175c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f4176d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ServiceConnection f4177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f4178f;
    private static Intent g;
    private static Object h;

    /* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.java */
    static class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Object unused = g.h = h.a(com.facebook.h.e(), iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.java */
    static class b implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.java */
        class a implements Runnable {
            a(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                Context contextE = com.facebook.h.e();
                g.f(contextE, h.i(contextE, g.h), false);
                g.f(contextE, h.j(contextE, g.h), true);
            }
        }

        /* JADX INFO: renamed from: com.facebook.v.t.g$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: InAppPurchaseActivityLifecycleTracker.java */
        class RunnableC0160b implements Runnable {
            RunnableC0160b(b bVar) {
            }

            @Override // java.lang.Runnable
            public void run() {
                Context contextE = com.facebook.h.e();
                ArrayList<String> arrayListI = h.i(contextE, g.h);
                if (arrayListI.isEmpty()) {
                    arrayListI = h.g(contextE, g.h);
                }
                g.f(contextE, arrayListI, false);
            }
        }

        b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            try {
                com.facebook.h.m().execute(new a(this));
            } catch (Exception unused) {
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            try {
                if (g.f4176d.booleanValue() && activity.getLocalClassName().equals("com.android.billingclient.api.ProxyBillingActivity")) {
                    com.facebook.h.m().execute(new RunnableC0160b(this));
                }
            } catch (Exception unused) {
            }
        }
    }

    private static void e() {
        if (f4175c != null) {
            return;
        }
        try {
            Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
            Boolean bool = Boolean.TRUE;
            f4175c = bool;
            try {
                Class.forName("com.android.billingclient.api.ProxyBillingActivity");
                f4176d = bool;
            } catch (ClassNotFoundException unused) {
                f4176d = Boolean.FALSE;
            }
            h.b();
            g = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
            f4177e = new a();
            f4178f = new b();
        } catch (ClassNotFoundException unused2) {
            f4175c = Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Context context, ArrayList<String> arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            try {
                String string = new JSONObject(str).getString("productId");
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e2) {
                Log.e(f4173a, "Error parsing in-app purchase data.", e2);
            }
        }
        for (Map.Entry<String, String> entry : h.k(context, arrayList2, h, z).entrySet()) {
            d.f((String) map.get(entry.getKey()), entry.getValue(), z);
        }
    }

    private static void g() {
        if (f4174b.compareAndSet(false, true)) {
            Context contextE = com.facebook.h.e();
            if (contextE instanceof Application) {
                ((Application) contextE).registerActivityLifecycleCallbacks(f4178f);
                contextE.bindService(g, f4177e, 1);
            }
        }
    }

    public static void h() {
        e();
        if (f4175c.booleanValue() && d.c()) {
            g();
        }
    }
}
