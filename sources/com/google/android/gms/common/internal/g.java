package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f5027a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q1 f5028b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static HandlerThread f5029c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f5030d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f5031e = false;

    public static int b() {
        return 4225;
    }

    public static g c(Context context) {
        synchronized (f5027a) {
            if (f5028b == null) {
                f5028b = new q1(context.getApplicationContext(), f5031e ? d().getLooper() : context.getMainLooper(), f5030d);
            }
        }
        return f5028b;
    }

    public static HandlerThread d() {
        synchronized (f5027a) {
            HandlerThread handlerThread = f5029c;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            f5029c = handlerThread2;
            handlerThread2.start();
            return f5029c;
        }
    }

    public boolean a(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return h(new m1(componentName, 4225), serviceConnection, str, null);
    }

    public void e(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        f(new m1(componentName, 4225), serviceConnection, str);
    }

    protected abstract void f(m1 m1Var, ServiceConnection serviceConnection, String str);

    public final void g(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        f(new m1(str, str2, 4225, z), serviceConnection, str3);
    }

    protected abstract boolean h(m1 m1Var, ServiceConnection serviceConnection, String str, Executor executor);
}
