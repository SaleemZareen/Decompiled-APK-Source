package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.api.internal.a3;
import com.google.android.gms.common.api.internal.j3;
import com.google.android.gms.common.api.internal.r2;
import com.google.android.gms.common.api.internal.x0;
import com.google.android.gms.common.internal.a0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<d> f4783a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f4784a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4787d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f4788e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f4789f;
        private String g;
        private final Context i;
        private com.google.android.gms.common.api.internal.h k;
        private c m;
        private Looper n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<Scope> f4785b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set<Scope> f4786c = new HashSet();
        private final Map<com.google.android.gms.common.api.a<?>, a0> h = new a.e.a();
        private final Map<com.google.android.gms.common.api.a<?>, com.google.android.gms.common.api.a.d> j = new a.e.a();
        private int l = -1;
        private com.google.android.gms.common.c o = com.google.android.gms.common.c.q();
        private com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> p = b.d.a.c.e.e.f2484c;
        private final ArrayList<b> q = new ArrayList<>();
        private final ArrayList<c> r = new ArrayList<>();

        public a(Context context) {
            this.i = context;
            this.n = context.getMainLooper();
            this.f4789f = context.getPackageName();
            this.g = context.getClass().getName();
        }

        public a a(com.google.android.gms.common.api.a<? extends Object> aVar) {
            com.google.android.gms.common.internal.p.l(aVar, "Api must not be null");
            this.j.put(aVar, null);
            com.google.android.gms.common.api.a.e eVarC = aVar.c();
            com.google.android.gms.common.internal.p.l(eVarC, "Base client builder must not be null");
            List<Scope> listA = eVarC.a(null);
            this.f4786c.addAll(listA);
            this.f4785b.addAll(listA);
            return this;
        }

        public a b(b bVar) {
            com.google.android.gms.common.internal.p.l(bVar, "Listener must not be null");
            this.q.add(bVar);
            return this;
        }

        public a c(c cVar) {
            com.google.android.gms.common.internal.p.l(cVar, "Listener must not be null");
            this.r.add(cVar);
            return this;
        }

        public a d(Scope scope) {
            com.google.android.gms.common.internal.p.l(scope, "Scope must not be null");
            this.f4785b.add(scope);
            return this;
        }

        public d e() {
            com.google.android.gms.common.internal.p.b(!this.j.isEmpty(), "must call addApi() to add at least one API");
            com.google.android.gms.common.internal.d dVarF = f();
            Map<com.google.android.gms.common.api.a<?>, a0> mapK = dVarF.k();
            a.e.a aVar = new a.e.a();
            a.e.a aVar2 = new a.e.a();
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.common.api.a<?> aVar3 = null;
            boolean z = false;
            for (com.google.android.gms.common.api.a<?> aVar4 : this.j.keySet()) {
                com.google.android.gms.common.api.a.d dVar = this.j.get(aVar4);
                boolean z2 = mapK.get(aVar4) != null;
                aVar.put(aVar4, Boolean.valueOf(z2));
                j3 j3Var = new j3(aVar4, z2);
                arrayList.add(j3Var);
                com.google.android.gms.common.api.a.AbstractC0175a abstractC0175aA = aVar4.a();
                com.google.android.gms.common.internal.p.k(abstractC0175aA);
                com.google.android.gms.common.api.a.AbstractC0175a abstractC0175a = abstractC0175aA;
                com.google.android.gms.common.api.a.f fVarC = abstractC0175a.c(this.i, this.n, dVarF, dVar, j3Var, j3Var);
                aVar2.put(aVar4.b(), fVarC);
                if (abstractC0175a.b() == 1) {
                    z = dVar != null;
                }
                if (fVarC.d()) {
                    if (aVar3 != null) {
                        String strD = aVar4.d();
                        String strD2 = aVar3.d();
                        StringBuilder sb = new StringBuilder(String.valueOf(strD).length() + 21 + String.valueOf(strD2).length());
                        sb.append(strD);
                        sb.append(" cannot be used with ");
                        sb.append(strD2);
                        throw new IllegalStateException(sb.toString());
                    }
                    aVar3 = aVar4;
                }
            }
            if (aVar3 != null) {
                if (z) {
                    String strD3 = aVar3.d();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strD3).length() + 82);
                    sb2.append("With using ");
                    sb2.append(strD3);
                    sb2.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb2.toString());
                }
                com.google.android.gms.common.internal.p.p(this.f4784a == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", aVar3.d());
                com.google.android.gms.common.internal.p.p(this.f4785b.equals(this.f4786c), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", aVar3.d());
            }
            x0 x0Var = new x0(this.i, new ReentrantLock(), this.n, dVarF, this.o, this.p, aVar, this.q, this.r, aVar2, this.l, x0.v(aVar2.values(), true), arrayList);
            synchronized (d.f4783a) {
                d.f4783a.add(x0Var);
            }
            if (this.l >= 0) {
                a3.t(this.k).u(this.l, x0Var, this.m);
            }
            return x0Var;
        }

        public final com.google.android.gms.common.internal.d f() {
            b.d.a.c.e.a aVar = b.d.a.c.e.a.o;
            Map<com.google.android.gms.common.api.a<?>, com.google.android.gms.common.api.a.d> map = this.j;
            com.google.android.gms.common.api.a<b.d.a.c.e.a> aVar2 = b.d.a.c.e.e.f2486e;
            if (map.containsKey(aVar2)) {
                aVar = (b.d.a.c.e.a) this.j.get(aVar2);
            }
            return new com.google.android.gms.common.internal.d(this.f4784a, this.f4785b, this.h, this.f4787d, this.f4788e, this.f4789f, this.g, aVar, false);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    @Deprecated
    public interface b extends com.google.android.gms.common.api.internal.f {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    @Deprecated
    public interface c extends com.google.android.gms.common.api.internal.m {
    }

    public static Set<d> i() {
        Set<d> set = f4783a;
        synchronized (set) {
        }
        return set;
    }

    public abstract void d();

    public abstract void e();

    public abstract void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public <A extends com.google.android.gms.common.api.a.b, R extends h, T extends com.google.android.gms.common.api.internal.d<R, A>> T g(T t) {
        throw new UnsupportedOperationException();
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends h, A>> T h(T t) {
        throw new UnsupportedOperationException();
    }

    public <C extends com.google.android.gms.common.api.a.f> C j(com.google.android.gms.common.api.a.c<C> cVar) {
        throw new UnsupportedOperationException();
    }

    public Context k() {
        throw new UnsupportedOperationException();
    }

    public Looper l() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean m();

    public boolean n(com.google.android.gms.common.api.internal.q qVar) {
        throw new UnsupportedOperationException();
    }

    public void o() {
        throw new UnsupportedOperationException();
    }

    public abstract void p(c cVar);

    public <L> com.google.android.gms.common.api.internal.j<L> q(L l) {
        throw new UnsupportedOperationException();
    }

    public abstract void r(androidx.fragment.app.c cVar);

    public abstract void s(c cVar);

    public void t(r2 r2Var) {
        throw new UnsupportedOperationException();
    }
}
