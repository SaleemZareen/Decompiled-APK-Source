package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class j4<V> extends FutureTask<V> implements Comparable<j4<V>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f6915f;
    final boolean g;
    private final String h;
    final /* synthetic */ l4 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j4(l4 l4Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.i = l4Var;
        com.google.android.gms.common.internal.p.k(str);
        long andIncrement = l4.l.getAndIncrement();
        this.f6915f = andIncrement;
        this.h = str;
        this.g = z;
        if (andIncrement == Long.MAX_VALUE) {
            l4Var.f6902a.a().o().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        j4 j4Var = (j4) obj;
        boolean z = this.g;
        if (z != j4Var.g) {
            return !z ? 1 : -1;
        }
        long j = this.f6915f;
        long j2 = j4Var.f6915f;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        this.i.f6902a.a().p().b("Two tasks share the same index. index", Long.valueOf(this.f6915f));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.i.f6902a.a().o().b(this.h, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j4(l4 l4Var, Callable<V> callable, boolean z, String str) {
        super(callable);
        this.i = l4Var;
        com.google.android.gms.common.internal.p.k("Task exception on worker thread");
        long andIncrement = l4.l.getAndIncrement();
        this.f6915f = andIncrement;
        this.h = "Task exception on worker thread";
        this.g = z;
        if (andIncrement == Long.MAX_VALUE) {
            l4Var.f6902a.a().o().a("Tasks index overflow");
        }
    }
}
