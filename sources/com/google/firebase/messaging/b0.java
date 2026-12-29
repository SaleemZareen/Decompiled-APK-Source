package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
class b0 implements Runnable {
    private static final Object k = new Object();
    private static Boolean l;
    private static Boolean m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f9283f;
    private final com.google.firebase.iid.r g;
    private final PowerManager.WakeLock h;
    private final a0 i;
    private final long j;

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b0 f9284a;

        public a(b0 b0Var) {
            this.f9284a = b0Var;
        }

        public void a() {
            if (b0.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            b0.this.f9283f.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            b0 b0Var = this.f9284a;
            if (b0Var == null) {
                return;
            }
            if (b0Var.i()) {
                if (b0.j()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.f9284a.i.l(this.f9284a, 0L);
                context.unregisterReceiver(this);
                this.f9284a = null;
            }
        }
    }

    b0(a0 a0Var, Context context, com.google.firebase.iid.r rVar, long j) {
        this.i = a0Var;
        this.f9283f = context;
        this.j = j;
        this.g = rVar;
        this.h = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 142);
        sb.append("Missing Permission: ");
        sb.append(str);
        sb.append(". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        return sb.toString();
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (k) {
            Boolean bool = m;
            Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
            m = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (z || !Log.isLoggable("FirebaseMessaging", 3)) {
            return z;
        }
        Log.d("FirebaseMessaging", e(str));
        return false;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (k) {
            Boolean bool = l;
            Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
            l = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f9283f.getSystemService("connectivity");
        activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        if (h(this.f9283f)) {
            this.h.acquire(b.f9282a);
        }
        try {
            this.i.m(true);
            if (!this.g.g()) {
                this.i.m(false);
            } else if (f(this.f9283f) && !i()) {
                new a(this).a();
            } else {
                if (this.i.p()) {
                    this.i.m(false);
                } else {
                    this.i.q(this.j);
                }
            }
        } catch (IOException e2) {
            String strValueOf = String.valueOf(e2.getMessage());
            Log.e("FirebaseMessaging", strValueOf.length() != 0 ? "Failed to sync topics. Won't retry sync. ".concat(strValueOf) : new String("Failed to sync topics. Won't retry sync. "));
            this.i.m(false);
        } finally {
            if (h(this.f9283f)) {
                try {
                    this.h.release();
                } catch (RuntimeException unused) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
        }
    }
}
