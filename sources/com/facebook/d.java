package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.x;
import com.facebook.internal.y;

/* JADX INFO: compiled from: AccessTokenTracker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3745d = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BroadcastReceiver f3746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.p.a.a f3747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3748c = false;

    /* JADX INFO: compiled from: AccessTokenTracker.java */
    private class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED".equals(intent.getAction())) {
                x.T(d.f3745d, "AccessTokenChanged");
                d.this.d((AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN"), (AccessToken) intent.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN"));
            }
        }
    }

    public d() {
        y.k();
        this.f3746a = new b();
        this.f3747b = a.p.a.a.b(h.e());
        e();
    }

    private void b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        this.f3747b.c(this.f3746a, intentFilter);
    }

    public boolean c() {
        return this.f3748c;
    }

    protected abstract void d(AccessToken accessToken, AccessToken accessToken2);

    public void e() {
        if (this.f3748c) {
            return;
        }
        b();
        this.f3748c = true;
    }

    public void f() {
        if (this.f3748c) {
            this.f3747b.e(this.f3746a);
            this.f3748c = false;
        }
    }
}
