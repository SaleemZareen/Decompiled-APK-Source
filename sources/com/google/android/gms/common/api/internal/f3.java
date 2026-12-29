package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f3 extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean g;
    protected final AtomicReference<c3> h;
    private final Handler i;
    protected final com.google.android.gms.common.c j;

    f3(i iVar, com.google.android.gms.common.c cVar) {
        super(iVar);
        this.h = new AtomicReference<>(null);
        this.i = new b.d.a.c.d.d.j(Looper.getMainLooper());
        this.j = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(ConnectionResult connectionResult, int i) {
        this.h.set(null);
        m(connectionResult, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.h.set(null);
        n();
    }

    private static final int p(c3 c3Var) {
        if (c3Var == null) {
            return -1;
        }
        return c3Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i, int i2, Intent intent) {
        c3 c3Var = this.h.get();
        if (i != 1) {
            if (i == 2) {
                int i3 = this.j.i(b());
                if (i3 == 0) {
                    o();
                    return;
                } else {
                    if (c3Var == null) {
                        return;
                    }
                    if (c3Var.b().W1() == 18 && i3 == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            o();
            return;
        } else if (i2 == 0) {
            if (c3Var == null) {
                return;
            }
            l(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c3Var.b().toString()), p(c3Var));
            return;
        }
        if (c3Var != null) {
            l(c3Var.b(), c3Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.h.set(bundle.getBoolean("resolving_error", false) ? new c3(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        c3 c3Var = this.h.get();
        if (c3Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c3Var.a());
        bundle.putInt("failed_status", c3Var.b().W1());
        bundle.putParcelable("failed_resolution", c3Var.b().Y1());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.g = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.g = false;
    }

    protected abstract void m(ConnectionResult connectionResult, int i);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new ConnectionResult(13, null), p(this.h.get()));
    }

    public final void s(ConnectionResult connectionResult, int i) {
        c3 c3Var = new c3(connectionResult, i);
        if (this.h.compareAndSet(null, c3Var)) {
            this.i.post(new e3(this, c3Var));
        }
    }
}
