package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.backends.e f4611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.x.j.c f4612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f4613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f4614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.synchronization.a f4615f;
    private final b.d.a.a.i.y.a g;

    public m(Context context, com.google.android.datatransport.runtime.backends.e eVar, b.d.a.a.i.x.j.c cVar, s sVar, Executor executor, com.google.android.datatransport.runtime.synchronization.a aVar, b.d.a.a.i.y.a aVar2) {
        this.f4610a = context;
        this.f4611b = eVar;
        this.f4612c = cVar;
        this.f4613d = sVar;
        this.f4614e = executor;
        this.f4615f = aVar;
        this.g = aVar2;
    }

    static /* synthetic */ Object c(m mVar, com.google.android.datatransport.runtime.backends.g gVar, Iterable iterable, b.d.a.a.i.m mVar2, int i) {
        if (gVar.c() == com.google.android.datatransport.runtime.backends.g.a.TRANSIENT_ERROR) {
            mVar.f4612c.t1(iterable);
            mVar.f4613d.a(mVar2, i + 1);
            return null;
        }
        mVar.f4612c.G(iterable);
        if (gVar.c() == com.google.android.datatransport.runtime.backends.g.a.OK) {
            mVar.f4612c.u0(mVar2, mVar.g.a() + gVar.b());
        }
        if (!mVar.f4612c.l1(mVar2)) {
            return null;
        }
        mVar.f4613d.b(mVar2, 1, true);
        return null;
    }

    static /* synthetic */ Object d(m mVar, b.d.a.a.i.m mVar2, int i) {
        mVar.f4613d.a(mVar2, i + 1);
        return null;
    }

    static /* synthetic */ void e(m mVar, b.d.a.a.i.m mVar2, int i, Runnable runnable) {
        try {
            try {
                com.google.android.datatransport.runtime.synchronization.a aVar = mVar.f4615f;
                b.d.a.a.i.x.j.c cVar = mVar.f4612c;
                cVar.getClass();
                aVar.a(k.a(cVar));
                if (mVar.a()) {
                    mVar.f(mVar2, i);
                } else {
                    mVar.f4615f.a(l.a(mVar, mVar2, i));
                }
            } catch (SynchronizationException unused) {
                mVar.f4613d.a(mVar2, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    boolean a() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4610a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    void f(b.d.a.a.i.m mVar, int i) {
        com.google.android.datatransport.runtime.backends.g gVarB;
        com.google.android.datatransport.runtime.backends.m mVarB = this.f4611b.b(mVar.b());
        Iterable iterable = (Iterable) this.f4615f.a(i.a(this, mVar));
        if (iterable.iterator().hasNext()) {
            if (mVarB == null) {
                b.d.a.a.i.v.a.a("Uploader", "Unknown backend for %s, deleting event batch for it...", mVar);
                gVarB = com.google.android.datatransport.runtime.backends.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((b.d.a.a.i.x.j.i) it.next()).b());
                }
                com.google.android.datatransport.runtime.backends.f.a aVarA = com.google.android.datatransport.runtime.backends.f.a();
                aVarA.b(arrayList);
                aVarA.c(mVar.c());
                gVarB = mVarB.b(aVarA.a());
            }
            this.f4615f.a(j.a(this, gVarB, iterable, mVar, i));
        }
    }

    public void g(b.d.a.a.i.m mVar, int i, Runnable runnable) {
        this.f4614e.execute(h.a(this, mVar, i, runnable));
    }
}
