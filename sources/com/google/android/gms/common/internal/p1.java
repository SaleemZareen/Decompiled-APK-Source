package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class p1 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q1 f5066a;

    /* synthetic */ p1(q1 q1Var, o1 o1Var) {
        this.f5066a = q1Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.f5066a.f5070f) {
                m1 m1Var = (m1) message.obj;
                n1 n1Var = (n1) this.f5066a.f5070f.get(m1Var);
                if (n1Var != null && n1Var.i()) {
                    if (n1Var.j()) {
                        n1Var.g("GmsClientSupervisor");
                    }
                    this.f5066a.f5070f.remove(m1Var);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.f5066a.f5070f) {
            m1 m1Var2 = (m1) message.obj;
            n1 n1Var2 = (n1) this.f5066a.f5070f.get(m1Var2);
            if (n1Var2 != null && n1Var2.a() == 3) {
                Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(m1Var2), new Exception());
                ComponentName componentNameB = n1Var2.b();
                if (componentNameB == null) {
                    componentNameB = m1Var2.a();
                }
                if (componentNameB == null) {
                    String strC = m1Var2.c();
                    p.k(strC);
                    componentNameB = new ComponentName(strC, "unknown");
                }
                n1Var2.onServiceDisconnected(componentNameB);
            }
        }
        return true;
    }
}
