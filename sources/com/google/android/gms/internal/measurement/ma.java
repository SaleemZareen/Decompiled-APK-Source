package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class ma extends nc {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Bundle> f6392f = new AtomicReference<>();
    private boolean g;

    public static final <T> T A2(Bundle bundle, Class<T> cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e2) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", cls.getCanonicalName(), obj.getClass().getCanonicalName()), e2);
            throw e2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.oc
    public final void p0(Bundle bundle) {
        synchronized (this.f6392f) {
            try {
                this.f6392f.set(bundle);
                this.g = true;
                this.f6392f.notify();
            } catch (Throwable th) {
                this.f6392f.notify();
                throw th;
            }
        }
    }

    public final String y2(long j) {
        return (String) A2(z2(j), String.class);
    }

    public final Bundle z2(long j) {
        Bundle bundle;
        synchronized (this.f6392f) {
            if (!this.g) {
                try {
                    this.f6392f.wait(j);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f6392f.get();
        }
        return bundle;
    }
}
