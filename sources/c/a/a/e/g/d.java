package c.a.a.e.g;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: NewThreadScheduler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends c.a.a.b.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f2905b = new f("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ThreadFactory f2906a;

    public d() {
        this(f2905b);
    }

    @Override // c.a.a.b.h
    public c.a.a.b.h.b a() {
        return new e(this.f2906a);
    }

    public d(ThreadFactory threadFactory) {
        this.f2906a = threadFactory;
    }
}
