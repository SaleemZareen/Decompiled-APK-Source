package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class d1 extends b.d.a.c.d.f.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f5021a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(c cVar, Looper looper) {
        super(looper);
        this.f5021a = cVar;
    }

    private static final void a(Message message) {
        e1 e1Var = (e1) message.obj;
        e1Var.b();
        e1Var.e();
    }

    private static final boolean b(Message message) {
        int i = message.what;
        return i == 2 || i == 1 || i == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f5021a.B.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i = message.what;
        if ((i == 1 || i == 7 || ((i == 4 && !this.f5021a.z()) || message.what == 5)) && !this.f5021a.l()) {
            a(message);
            return;
        }
        int i2 = message.what;
        if (i2 == 4) {
            this.f5021a.y = new ConnectionResult(message.arg2);
            if (c.n0(this.f5021a)) {
                c cVar = this.f5021a;
                if (!cVar.z) {
                    cVar.o0(3, null);
                    return;
                }
            }
            c cVar2 = this.f5021a;
            ConnectionResult connectionResult = cVar2.y != null ? cVar2.y : new ConnectionResult(8);
            this.f5021a.o.a(connectionResult);
            this.f5021a.R(connectionResult);
            return;
        }
        if (i2 == 5) {
            c cVar3 = this.f5021a;
            ConnectionResult connectionResult2 = cVar3.y != null ? cVar3.y : new ConnectionResult(8);
            this.f5021a.o.a(connectionResult2);
            this.f5021a.R(connectionResult2);
            return;
        }
        if (i2 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f5021a.o.a(connectionResult3);
            this.f5021a.R(connectionResult3);
            return;
        }
        if (i2 == 6) {
            this.f5021a.o0(5, null);
            c cVar4 = this.f5021a;
            if (cVar4.t != null) {
                cVar4.t.onConnectionSuspended(message.arg2);
            }
            this.f5021a.S(message.arg2);
            c.m0(this.f5021a, 5, 1, null);
            return;
        }
        if (i2 == 2 && !this.f5021a.a()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((e1) message.obj).c();
            return;
        }
        Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
    }
}
