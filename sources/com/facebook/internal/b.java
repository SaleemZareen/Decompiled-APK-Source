package com.facebook.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: BoltsMeasurementEventListener.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f3791b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3792a;

    private b(Context context) {
        this.f3792a = context.getApplicationContext();
    }

    private void a() {
        a.p.a.a.b(this.f3792a).e(this);
    }

    public static b b(Context context) {
        b bVar = f3791b;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(context);
        f3791b = bVar2;
        bVar2.c();
        return f3791b;
    }

    private void c() {
        a.p.a.a.b(this.f3792a).c(this, new IntentFilter("com.parse.bolts.measurement_event"));
    }

    protected void finalize() throws Throwable {
        try {
            a();
        } finally {
            super.finalize();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.facebook.v.m mVar = new com.facebook.v.m(context);
        String str = "bf_" + intent.getStringExtra("event_name");
        Bundle bundleExtra = intent.getBundleExtra("event_args");
        Bundle bundle = new Bundle();
        for (String str2 : bundleExtra.keySet()) {
            bundle.putString(str2.replaceAll("[^0-9a-zA-Z _-]", "-").replaceAll("^[ -]*", BuildConfig.FLAVOR).replaceAll("[ -]*$", BuildConfig.FLAVOR), (String) bundleExtra.get(str2));
        }
        mVar.f(str, bundle);
    }
}
