package com.google.android.gms.common.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f5022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5023b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f5024c;

    public e1(c cVar, Object obj) {
        this.f5024c = cVar;
        this.f5022a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            obj = this.f5022a;
            if (this.f5023b) {
                Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
            }
        }
        if (obj != null) {
            try {
                a(obj);
            } catch (RuntimeException e2) {
                throw e2;
            }
        }
        synchronized (this) {
            this.f5023b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f5022a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f5024c.q) {
            this.f5024c.q.remove(this);
        }
    }
}
