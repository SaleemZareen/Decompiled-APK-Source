package com.bumptech.glide.m;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c.a f3564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f3565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f3567e = new a();

    /* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.f3565c;
            eVar.f3565c = eVar.l(context);
            if (z != e.this.f3565c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f3565c);
                }
                e eVar2 = e.this;
                eVar2.f3564b.a(eVar2.f3565c);
            }
        }
    }

    e(Context context, c.a aVar) {
        this.f3563a = context.getApplicationContext();
        this.f3564b = aVar;
    }

    private void m() {
        if (this.f3566d) {
            return;
        }
        this.f3565c = l(this.f3563a);
        try {
            this.f3563a.registerReceiver(this.f3567e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f3566d = true;
        } catch (SecurityException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e2);
            }
        }
    }

    private void n() {
        if (this.f3566d) {
            this.f3563a.unregisterReceiver(this.f3567e);
            this.f3566d = false;
        }
    }

    @Override // com.bumptech.glide.m.i
    public void d() {
        m();
    }

    @Override // com.bumptech.glide.m.i
    public void f() {
        n();
    }

    @Override // com.bumptech.glide.m.i
    public void i() {
    }

    @SuppressLint({"MissingPermission"})
    boolean l(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        com.bumptech.glide.r.j.d(connectivityManager);
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e2);
            }
            return true;
        }
    }
}
