package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class cj extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ej f5788b;

    public cj(ej ejVar, String str) {
        this.f5788b = ejVar;
        this.f5787a = str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
            Bundle extras = intent.getExtras();
            if (((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).X1() == 0) {
                String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                dj djVar = (dj) this.f5788b.f5841c.get(this.f5787a);
                if (djVar == null) {
                    ej.f5838d.c("Verification code received with no active retrieval session.", new Object[0]);
                } else {
                    String strF = ej.f(str);
                    djVar.f5811e = strF;
                    if (strF == null) {
                        ej.f5838d.c("Unable to extract verification code.", new Object[0]);
                    } else if (!q1.b(djVar.f5810d)) {
                        ej.j(this.f5788b, this.f5787a);
                    }
                }
            }
            context.getApplicationContext().unregisterReceiver(this);
        }
    }
}
