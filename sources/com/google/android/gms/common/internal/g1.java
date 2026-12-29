package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f5034b;

    public g1(c cVar, int i) {
        this.f5034b = cVar;
        this.f5033a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar = this.f5034b;
        if (iBinder == null) {
            c.j0(cVar, 16);
            return;
        }
        synchronized (cVar.m) {
            c cVar2 = this.f5034b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            cVar2.n = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof l)) ? new v0(iBinder) : (l) iInterfaceQueryLocalInterface;
        }
        this.f5034b.k0(0, null, this.f5033a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f5034b.m) {
            this.f5034b.n = null;
        }
        Handler handler = this.f5034b.k;
        handler.sendMessage(handler.obtainMessage(6, this.f5033a, 1));
    }
}
