package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class n0 extends LifecycleCallback {
    private final List<WeakReference<i0<?>>> g;

    private n0(com.google.android.gms.common.api.internal.i iVar) {
        super(iVar);
        this.g = new ArrayList();
        this.f4796f.e("TaskOnStopCallback", this);
    }

    public static n0 l(Activity activity) {
        com.google.android.gms.common.api.internal.i iVarC = LifecycleCallback.c(activity);
        n0 n0Var = (n0) iVarC.t("TaskOnStopCallback", n0.class);
        return n0Var == null ? new n0(iVarC) : n0Var;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        synchronized (this.g) {
            Iterator<WeakReference<i0<?>>> it = this.g.iterator();
            while (it.hasNext()) {
                i0<?> i0Var = it.next().get();
                if (i0Var != null) {
                    i0Var.zzc();
                }
            }
            this.g.clear();
        }
    }

    public final <T> void m(i0<T> i0Var) {
        synchronized (this.g) {
            this.g.add(new WeakReference<>(i0Var));
        }
    }
}
