package com.google.android.gms.common.api;

import android.util.Log;
import com.google.android.gms.common.api.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j<R extends h> implements i<R> {
    public abstract void a(Status status);

    public abstract void b(R r);

    @Override // com.google.android.gms.common.api.i
    public final void i(R r) {
        Status statusI0 = r.I0();
        if (statusI0.a2()) {
            b(r);
            return;
        }
        a(statusI0);
        if (r instanceof g) {
            try {
                ((g) r).b();
            } catch (RuntimeException e2) {
                Log.w("ResultCallbacks", "Unable to release ".concat(String.valueOf(String.valueOf(r))), e2);
            }
        }
    }
}
