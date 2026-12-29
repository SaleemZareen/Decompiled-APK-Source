package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class e3 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c3 f4827f;
    final /* synthetic */ f3 g;

    e3(f3 f3Var, c3 c3Var) {
        this.g = f3Var;
        this.f4827f = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.g.g) {
            ConnectionResult connectionResultB = this.f4827f.b();
            if (connectionResultB.Z1()) {
                f3 f3Var = this.g;
                i iVar = f3Var.f4796f;
                Activity activityB = f3Var.b();
                PendingIntent pendingIntentY1 = connectionResultB.Y1();
                com.google.android.gms.common.internal.p.k(pendingIntentY1);
                iVar.startActivityForResult(GoogleApiActivity.a(activityB, pendingIntentY1, this.f4827f.a(), false), 1);
                return;
            }
            f3 f3Var2 = this.g;
            if (f3Var2.j.d(f3Var2.b(), connectionResultB.W1(), null) != null) {
                f3 f3Var3 = this.g;
                f3Var3.j.z(f3Var3.b(), this.g.f4796f, connectionResultB.W1(), 2, this.g);
            } else {
                if (connectionResultB.W1() != 18) {
                    this.g.l(connectionResultB, this.f4827f.a());
                    return;
                }
                f3 f3Var4 = this.g;
                Dialog dialogU = f3Var4.j.u(f3Var4.b(), this.g);
                f3 f3Var5 = this.g;
                f3Var5.j.v(f3Var5.b().getApplicationContext(), new d3(this, dialogU));
            }
        }
    }
}
