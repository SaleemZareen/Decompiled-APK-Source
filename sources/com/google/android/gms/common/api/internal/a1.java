package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class a1 extends b.d.a.c.d.d.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b1 f4797a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    a1(b1 b1Var, Looper looper) {
        super(looper);
        this.f4797a = b1Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            ((z0) message.obj).b(this.f4797a);
        } else {
            if (i == 2) {
                throw ((RuntimeException) message.obj);
            }
            StringBuilder sb = new StringBuilder(31);
            sb.append("Unknown message id: ");
            sb.append(i);
            Log.w("GACStateManager", sb.toString());
        }
    }
}
