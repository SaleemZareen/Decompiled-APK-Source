package com.google.android.gms.tasks;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7234a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0<Void> f7236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7239f;
    private Exception g;
    private boolean h;

    public s(int i, o0<Void> o0Var) {
        this.f7235b = i;
        this.f7236c = o0Var;
    }

    private final void a() {
        if (this.f7237d + this.f7238e + this.f7239f == this.f7235b) {
            if (this.g == null) {
                if (this.h) {
                    this.f7236c.x();
                    return;
                } else {
                    this.f7236c.w(null);
                    return;
                }
            }
            o0<Void> o0Var = this.f7236c;
            int i = this.f7238e;
            int i2 = this.f7235b;
            StringBuilder sb = new StringBuilder(54);
            sb.append(i);
            sb.append(" out of ");
            sb.append(i2);
            sb.append(" underlying tasks failed");
            o0Var.v(new ExecutionException(sb.toString(), this.g));
        }
    }

    @Override // com.google.android.gms.tasks.g
    public final void b(Object obj) {
        synchronized (this.f7234a) {
            this.f7237d++;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        synchronized (this.f7234a) {
            this.f7238e++;
            this.g = exc;
            a();
        }
    }

    @Override // com.google.android.gms.tasks.d
    public final void onCanceled() {
        synchronized (this.f7234a) {
            this.f7239f++;
            this.h = true;
            a();
        }
    }
}
