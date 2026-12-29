package com.google.firebase.n;

import android.content.Context;
import com.google.firebase.components.q;
import com.google.firebase.components.t;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DefaultHeartBeatInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadFactory f9328b = c.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.o.b<g> f9329a;

    private d(Context context, Set<e> set) {
        this(new t(a.a(context)), set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f9328b));
    }

    public static com.google.firebase.components.d<f> b() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(f.class);
        bVarA.b(q.i(Context.class));
        bVarA.b(q.k(e.class));
        bVarA.f(b.b());
        return bVarA.d();
    }

    static /* synthetic */ f c(com.google.firebase.components.e eVar) {
        return new d((Context) eVar.a(Context.class), eVar.b(e.class));
    }

    static /* synthetic */ Thread e(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    @Override // com.google.firebase.n.f
    public f.a a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zD = this.f9329a.get().d(str, jCurrentTimeMillis);
        boolean zC = this.f9329a.get().c(jCurrentTimeMillis);
        if (zD && zC) {
            return f.a.COMBINED;
        }
        if (zC) {
            return f.a.GLOBAL;
        }
        return zD ? f.a.SDK : f.a.NONE;
    }

    d(com.google.firebase.o.b<g> bVar, Set<e> set, Executor executor) {
        this.f9329a = bVar;
    }
}
