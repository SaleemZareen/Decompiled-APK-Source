package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class j0<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7216a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<i0<TResult>> f7217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7218c;

    j0() {
    }

    public final void a(i0<TResult> i0Var) {
        synchronized (this.f7216a) {
            if (this.f7217b == null) {
                this.f7217b = new ArrayDeque();
            }
            this.f7217b.add(i0Var);
        }
    }

    public final void b(j<TResult> jVar) {
        i0<TResult> i0VarPoll;
        synchronized (this.f7216a) {
            if (this.f7217b != null && !this.f7218c) {
                this.f7218c = true;
                while (true) {
                    synchronized (this.f7216a) {
                        i0VarPoll = this.f7217b.poll();
                        if (i0VarPoll == null) {
                            this.f7218c = false;
                            return;
                        }
                    }
                    i0VarPoll.a(jVar);
                }
            }
        }
    }
}
