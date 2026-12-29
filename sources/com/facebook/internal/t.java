package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;

/* JADX INFO: compiled from: PlatformServiceClient.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class t implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f3859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f3860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Messenger f3862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3863f;
    private int g;
    private final String h;
    private final int i;

    /* JADX INFO: compiled from: PlatformServiceClient.java */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            t.this.c(message);
        }
    }

    /* JADX INFO: compiled from: PlatformServiceClient.java */
    public interface b {
        void a(Bundle bundle);
    }

    public t(Context context, int i, int i2, int i3, String str) {
        Context applicationContext = context.getApplicationContext();
        this.f3858a = applicationContext != null ? applicationContext : context;
        this.f3863f = i;
        this.g = i2;
        this.h = str;
        this.i = i3;
        this.f3859b = new a();
    }

    private void a(Bundle bundle) {
        if (this.f3861d) {
            this.f3861d = false;
            b bVar = this.f3860c;
            if (bVar != null) {
                bVar.a(bundle);
            }
        }
    }

    private void e() {
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.h);
        d(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f3863f);
        messageObtain.arg1 = this.i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f3859b);
        try {
            this.f3862e.send(messageObtain);
        } catch (RemoteException unused) {
            a(null);
        }
    }

    public void b() {
        this.f3861d = false;
    }

    protected void c(Message message) {
        if (message.what == this.g) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                a(null);
            } else {
                a(data);
            }
            try {
                this.f3858a.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    protected abstract void d(Bundle bundle);

    public void f(b bVar) {
        this.f3860c = bVar;
    }

    public boolean g() {
        Intent intentL;
        if (this.f3861d || s.s(this.i) == -1 || (intentL = s.l(this.f3858a)) == null) {
            return false;
        }
        this.f3861d = true;
        this.f3858a.bindService(intentL, this, 1);
        return true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f3862e = new Messenger(iBinder);
        e();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f3862e = null;
        try {
            this.f3858a.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        a(null);
    }
}
