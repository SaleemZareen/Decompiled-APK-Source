package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import b.d.a.c.d.d.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"HandlerLeak"})
final class n extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f5104b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(c cVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f5104b = cVar;
        this.f5103a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = this.f5104b.i(this.f5103a);
        if (this.f5104b.m(i2)) {
            this.f5104b.s(this.f5103a, i2);
        }
    }
}
