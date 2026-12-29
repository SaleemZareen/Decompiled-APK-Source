package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile L f4852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile a<L> f4853c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final L f4854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4855b;

        a(L l, String str) {
            this.f4854a = l;
            this.f4855b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4854a == aVar.f4854a && this.f4855b.equals(aVar.f4855b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f4854a) * 31) + this.f4855b.hashCode();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface b<L> {
        void a(L l);

        void b();
    }

    j(Looper looper, L l, String str) {
        this.f4851a = new com.google.android.gms.common.util.r.a(looper);
        com.google.android.gms.common.internal.p.l(l, "Listener must not be null");
        this.f4852b = l;
        com.google.android.gms.common.internal.p.g(str);
        this.f4853c = new a<>(l, str);
    }

    public void a() {
        this.f4852b = null;
        this.f4853c = null;
    }

    public a<L> b() {
        return this.f4853c;
    }

    public void c(final b<? super L> bVar) {
        com.google.android.gms.common.internal.p.l(bVar, "Notifier must not be null");
        this.f4851a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.u1
            @Override // java.lang.Runnable
            public final void run() {
                this.f4927f.d(bVar);
            }
        });
    }

    final void d(b<? super L> bVar) {
        L l = this.f4852b;
        if (l == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(l);
        } catch (RuntimeException e2) {
            bVar.b();
            throw e2;
        }
    }
}
