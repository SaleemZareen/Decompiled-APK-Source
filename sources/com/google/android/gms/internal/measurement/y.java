package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class y extends w {
    final /* synthetic */ Bundle j;
    final /* synthetic */ Activity k;
    final /* synthetic */ f0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    y(f0 f0Var, Bundle bundle, Activity activity) {
        super(f0Var.f6315f, true);
        this.l = f0Var;
        this.j = bundle;
        this.k = activity;
    }

    @Override // com.google.android.gms.internal.measurement.w
    final void a() throws RemoteException {
        Bundle bundle;
        if (this.j != null) {
            bundle = new Bundle();
            if (this.j.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.j.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        this.l.f6315f.h.onActivityCreated(com.google.android.gms.dynamic.d.A2(this.k), bundle, this.g);
    }
}
