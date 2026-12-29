package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class q1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f4899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p1 f4900b;

    public q1(p1 p1Var) {
        this.f4900b = p1Var;
    }

    public final void a(Context context) {
        this.f4899a = context;
    }

    public final synchronized void b() {
        Context context = this.f4899a;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.f4899a = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f4900b.a();
            b();
        }
    }
}
