package com.google.android.gms.cloudmessaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
final class h implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Messenger f4721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q f4722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Queue<r<?>> f4723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final SparseArray<r<?>> f4724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ g f4725f;

    private h(g gVar) {
        this.f4725f = gVar;
        this.f4720a = 0;
        this.f4721b = new Messenger(new b.d.a.c.d.e.e(Looper.getMainLooper(), new Handler.Callback(this) { // from class: com.google.android.gms.cloudmessaging.k

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h f4727a;

            {
                this.f4727a = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f4727a.d(message);
            }
        }));
        this.f4723d = new ArrayDeque();
        this.f4724e = new SparseArray<>();
    }

    final void a() {
        this.f4725f.f4717b.execute(new Runnable(this) { // from class: com.google.android.gms.cloudmessaging.l

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final h f4728f;

            {
                this.f4728f = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                final r<?> rVarPoll;
                final h hVar = this.f4728f;
                while (true) {
                    synchronized (hVar) {
                        if (hVar.f4720a != 2) {
                            return;
                        }
                        if (hVar.f4723d.isEmpty()) {
                            hVar.f();
                            return;
                        } else {
                            rVarPoll = hVar.f4723d.poll();
                            hVar.f4724e.put(rVarPoll.f4734a, rVarPoll);
                            hVar.f4725f.f4717b.schedule(new Runnable(hVar, rVarPoll) { // from class: com.google.android.gms.cloudmessaging.n

                                /* JADX INFO: renamed from: f, reason: collision with root package name */
                                private final h f4730f;
                                private final r g;

                                {
                                    this.f4730f = hVar;
                                    this.g = rVarPoll;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f4730f.b(this.g.f4734a);
                                }
                            }, 30L, TimeUnit.SECONDS);
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        String strValueOf = String.valueOf(rVarPoll);
                        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 8);
                        sb.append("Sending ");
                        sb.append(strValueOf);
                        Log.d("MessengerIpcClient", sb.toString());
                    }
                    Context context = hVar.f4725f.f4716a;
                    Messenger messenger = hVar.f4721b;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = rVarPoll.f4736c;
                    messageObtain.arg1 = rVarPoll.f4734a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", rVarPoll.d());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", rVarPoll.f4737d);
                    messageObtain.setData(bundle);
                    try {
                        hVar.f4722c.a(messageObtain);
                    } catch (RemoteException e2) {
                        hVar.c(2, e2.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void b(int i) {
        r<?> rVar = this.f4724e.get(i);
        if (rVar != null) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("Timing out request: ");
            sb.append(i);
            Log.w("MessengerIpcClient", sb.toString());
            this.f4724e.remove(i);
            rVar.b(new zzp(3, "Timed out waiting for response"));
            f();
        }
    }

    final synchronized void c(int i, String str) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(str);
            Log.d("MessengerIpcClient", strValueOf.length() != 0 ? "Disconnected: ".concat(strValueOf) : new String("Disconnected: "));
        }
        int i2 = this.f4720a;
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                this.f4720a = 4;
                return;
            } else {
                if (i2 == 4) {
                    return;
                }
                int i3 = this.f4720a;
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unknown state: ");
                sb.append(i3);
                throw new IllegalStateException(sb.toString());
            }
        }
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Unbinding service");
        }
        this.f4720a = 4;
        com.google.android.gms.common.l.a.b().c(this.f4725f.f4716a, this);
        zzp zzpVar = new zzp(i, str);
        Iterator<r<?>> it = this.f4723d.iterator();
        while (it.hasNext()) {
            it.next().b(zzpVar);
        }
        this.f4723d.clear();
        for (int i4 = 0; i4 < this.f4724e.size(); i4++) {
            this.f4724e.valueAt(i4).b(zzpVar);
        }
        this.f4724e.clear();
    }

    final boolean d(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        synchronized (this) {
            r<?> rVar = this.f4724e.get(i);
            if (rVar == null) {
                StringBuilder sb2 = new StringBuilder(50);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            this.f4724e.remove(i);
            f();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                rVar.b(new zzp(4, "Not supported by GmsCore"));
            } else {
                rVar.a(data);
            }
            return true;
        }
    }

    final synchronized boolean e(r<?> rVar) {
        int i = this.f4720a;
        if (i == 0) {
            this.f4723d.add(rVar);
            com.google.android.gms.common.internal.p.n(this.f4720a == 0);
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Starting bind to GmsCore");
            }
            this.f4720a = 1;
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            if (com.google.android.gms.common.l.a.b().a(this.f4725f.f4716a, intent, this, 1)) {
                this.f4725f.f4717b.schedule(new Runnable(this) { // from class: com.google.android.gms.cloudmessaging.j

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private final h f4726f;

                    {
                        this.f4726f = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4726f.g();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                c(0, "Unable to bind to service");
            }
            return true;
        }
        if (i == 1) {
            this.f4723d.add(rVar);
            return true;
        }
        if (i == 2) {
            this.f4723d.add(rVar);
            a();
            return true;
        }
        if (i != 3 && i != 4) {
            int i2 = this.f4720a;
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown state: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
        return false;
    }

    final synchronized void f() {
        if (this.f4720a == 2 && this.f4723d.isEmpty() && this.f4724e.size() == 0) {
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
            }
            this.f4720a = 3;
            com.google.android.gms.common.l.a.b().c(this.f4725f.f4716a, this);
        }
    }

    final synchronized void g() {
        if (this.f4720a == 1) {
            c(1, "Timed out while binding");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f4725f.f4717b.execute(new Runnable(this, iBinder) { // from class: com.google.android.gms.cloudmessaging.m

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final h f4729f;
            private final IBinder g;

            {
                this.f4729f = this;
                this.g = iBinder;
            }

            @Override // java.lang.Runnable
            public final void run() {
                h hVar = this.f4729f;
                IBinder iBinder2 = this.g;
                synchronized (hVar) {
                    try {
                        if (iBinder2 == null) {
                            hVar.c(0, "Null service connection");
                            return;
                        }
                        try {
                            hVar.f4722c = new q(iBinder2);
                            hVar.f4720a = 2;
                            hVar.a();
                        } catch (RemoteException e2) {
                            hVar.c(0, e2.getMessage());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f4725f.f4717b.execute(new Runnable(this) { // from class: com.google.android.gms.cloudmessaging.o

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final h f4731f;

            {
                this.f4731f = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f4731f.c(2, "Service disconnected");
            }
        });
    }
}
