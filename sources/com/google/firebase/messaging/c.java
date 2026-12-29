package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f9286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f9288c;

    public c(Context context, t tVar, Executor executor) {
        this.f9286a = executor;
        this.f9287b = context;
        this.f9288c = tVar;
    }

    private boolean b() {
        if (((KeyguardManager) this.f9287b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!com.google.android.gms.common.util.m.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f9287b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(a.C0280a c0280a) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f9287b.getSystemService("notification")).notify(c0280a.f9274b, c0280a.f9275c, c0280a.f9273a.b());
    }

    private q d() {
        q qVarD = q.d(this.f9288c.p("gcm.n.image"));
        if (qVarD != null) {
            qVarD.g(this.f9286a);
        }
        return qVarD;
    }

    private void e(androidx.core.app.i.e eVar, q qVar) {
        if (qVar == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) com.google.android.gms.tasks.m.b(qVar.f(), 5L, TimeUnit.SECONDS);
            eVar.o(bitmap);
            androidx.core.app.i.b bVar = new androidx.core.app.i.b();
            bVar.h(bitmap);
            bVar.g(null);
            eVar.w(bVar);
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            qVar.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            String strValueOf = String.valueOf(e2.getCause());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 26);
            sb.append("Failed to download image: ");
            sb.append(strValueOf);
            Log.w("FirebaseMessaging", sb.toString());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            qVar.close();
        }
    }

    boolean a() {
        if (this.f9288c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        q qVarD = d();
        a.C0280a c0280aD = a.d(this.f9287b, this.f9288c);
        e(c0280aD.f9273a, qVarD);
        c(c0280aD);
        return true;
    }
}
