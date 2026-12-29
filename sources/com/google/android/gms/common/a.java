package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f4755a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue f4756b = new LinkedBlockingQueue();

    @ResultIgnorabilityUnspecified
    public IBinder a() throws InterruptedException {
        com.google.android.gms.common.internal.p.j("BlockingServiceConnection.getService() called on main thread");
        if (this.f4755a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f4755a = true;
        return (IBinder) this.f4756b.take();
    }

    @ResultIgnorabilityUnspecified
    public IBinder b(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        com.google.android.gms.common.internal.p.j("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f4755a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f4755a = true;
        IBinder iBinder = (IBinder) this.f4756b.poll(j, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f4756b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
