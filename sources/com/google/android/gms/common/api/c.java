package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.internal.a0;
import com.google.android.gms.common.api.internal.j1;
import com.google.android.gms.common.api.internal.k2;
import com.google.android.gms.common.api.internal.o1;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.api.internal.t;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object<O>] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<O extends com.google.android.gms.common.api.a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.a<O> f4774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O f4775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.common.api.internal.b<O> f4776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f4777f;
    private final int g;

    @NotOnlyInitialized
    private final d h;
    private final r i;
    protected final com.google.android.gms.common.api.internal.g j;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f4778c = new C0177a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f4779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f4780b;

        /* JADX INFO: renamed from: com.google.android.gms.common.api.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
        public static class C0177a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private r f4781a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f4782b;

            /* JADX WARN: Multi-variable type inference failed */
            public a a() {
                if (this.f4781a == null) {
                    this.f4781a = new com.google.android.gms.common.api.internal.a();
                }
                if (this.f4782b == null) {
                    this.f4782b = Looper.getMainLooper();
                }
                return new a(this.f4781a, this.f4782b);
            }

            public C0177a b(Looper looper) {
                com.google.android.gms.common.internal.p.l(looper, "Looper must not be null.");
                this.f4782b = looper;
                return this;
            }

            public C0177a c(r rVar) {
                com.google.android.gms.common.internal.p.l(rVar, "StatusExceptionMapper must not be null.");
                this.f4781a = rVar;
                return this;
            }
        }

        private a(r rVar, Account account, Looper looper) {
            this.f4779a = rVar;
            this.f4780b = looper;
        }
    }

    public c(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        this(activity, activity, aVar, o, aVar2);
    }

    private final <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends h, A>> T w(int i, T t) {
        t.o();
        this.j.G(this, i, t);
        return t;
    }

    private final <TResult, A extends com.google.android.gms.common.api.a.b> com.google.android.gms.tasks.j<TResult> x(int i, t<A, TResult> tVar) {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        this.j.H(this, i, tVar, kVar, this.i);
        return kVar.a();
    }

    public d d() {
        return this.h;
    }

    protected com.google.android.gms.common.internal.d.a e() {
        Account accountN;
        GoogleSignInAccount googleSignInAccountN1;
        GoogleSignInAccount googleSignInAccountN2;
        com.google.android.gms.common.internal.d.a aVar = new com.google.android.gms.common.internal.d.a();
        O o = this.f4775d;
        if (!(o instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountN2 = ((com.google.android.gms.common.api.a.d.b) o).N1()) == null) {
            O o2 = this.f4775d;
            accountN = o2 instanceof com.google.android.gms.common.api.a.d.InterfaceC0176a ? ((com.google.android.gms.common.api.a.d.InterfaceC0176a) o2).N() : null;
        } else {
            accountN = googleSignInAccountN2.N();
        }
        aVar.d(accountN);
        O o3 = this.f4775d;
        Set<Scope> setEmptySet = (!(o3 instanceof com.google.android.gms.common.api.a.d.b) || (googleSignInAccountN1 = ((com.google.android.gms.common.api.a.d.b) o3).N1()) == null) ? Collections.emptySet() : googleSignInAccountN1.b2();
        aVar.c(setEmptySet);
        aVar.e(this.f4772a.getClass().getName());
        aVar.b(this.f4772a.getPackageName());
        return aVar;
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends h, A>> T f(T t) {
        w(2, t);
        return t;
    }

    public <TResult, A extends com.google.android.gms.common.api.a.b> com.google.android.gms.tasks.j<TResult> g(t<A, TResult> tVar) {
        return x(2, tVar);
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends h, A>> T h(T t) {
        w(0, t);
        return t;
    }

    public <TResult, A extends com.google.android.gms.common.api.a.b> com.google.android.gms.tasks.j<TResult> i(t<A, TResult> tVar) {
        return x(0, tVar);
    }

    public <A extends com.google.android.gms.common.api.a.b> com.google.android.gms.tasks.j<Void> j(com.google.android.gms.common.api.internal.o<A, ?> oVar) {
        com.google.android.gms.common.internal.p.k(oVar);
        com.google.android.gms.common.internal.p.l(oVar.f4886a.b(), "Listener has already been released.");
        com.google.android.gms.common.internal.p.l(oVar.f4887b.a(), "Listener has already been released.");
        return this.j.A(this, oVar.f4886a, oVar.f4887b, oVar.f4888c);
    }

    public com.google.android.gms.tasks.j<Boolean> k(com.google.android.gms.common.api.internal.j.a<?> aVar) {
        return l(aVar, 0);
    }

    public com.google.android.gms.tasks.j<Boolean> l(com.google.android.gms.common.api.internal.j.a<?> aVar, int i) {
        com.google.android.gms.common.internal.p.l(aVar, "Listener key cannot be null.");
        return this.j.B(this, aVar, i);
    }

    public <A extends com.google.android.gms.common.api.a.b, T extends com.google.android.gms.common.api.internal.d<? extends h, A>> T m(T t) {
        w(1, t);
        return t;
    }

    public <TResult, A extends com.google.android.gms.common.api.a.b> com.google.android.gms.tasks.j<TResult> n(t<A, TResult> tVar) {
        return x(1, tVar);
    }

    public final com.google.android.gms.common.api.internal.b<O> o() {
        return this.f4776e;
    }

    public O p() {
        return this.f4775d;
    }

    public Context q() {
        return this.f4772a;
    }

    protected String r() {
        return this.f4773b;
    }

    public Looper s() {
        return this.f4777f;
    }

    public final int t() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.a.f u(Looper looper, j1<O> j1Var) {
        com.google.android.gms.common.internal.d dVarA = e().a();
        com.google.android.gms.common.api.a.AbstractC0175a<?, O> abstractC0175aA = this.f4774c.a();
        com.google.android.gms.common.internal.p.k(abstractC0175aA);
        com.google.android.gms.common.api.a.f fVarC = abstractC0175aA.c(this.f4772a, looper, dVarA, this.f4775d, j1Var, j1Var);
        String strR = r();
        if (strR != null && (fVarC instanceof com.google.android.gms.common.internal.c)) {
            ((com.google.android.gms.common.internal.c) fVarC).V(strR);
        }
        if (strR != null && (fVarC instanceof com.google.android.gms.common.api.internal.l)) {
            ((com.google.android.gms.common.api.internal.l) fVarC).x(strR);
        }
        return fVarC;
    }

    public final k2 v(Context context, Handler handler) {
        return new k2(context, handler, e().a());
    }

    @Deprecated
    public c(Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, r rVar) {
        a.C0177a c0177a = new a.C0177a();
        c0177a.c(rVar);
        c0177a.b(activity.getMainLooper());
        this(activity, (com.google.android.gms.common.api.a) aVar, (com.google.android.gms.common.api.a.d) o, c0177a.a());
    }

    private c(Context context, Activity activity, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        com.google.android.gms.common.internal.p.l(context, "Null context is not permitted.");
        com.google.android.gms.common.internal.p.l(aVar, "Api must not be null.");
        com.google.android.gms.common.internal.p.l(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f4772a = context.getApplicationContext();
        String str = null;
        if (com.google.android.gms.common.util.m.k()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(context, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f4773b = str;
        this.f4774c = aVar;
        this.f4775d = o;
        this.f4777f = aVar2.f4780b;
        com.google.android.gms.common.api.internal.b<O> bVarA = com.google.android.gms.common.api.internal.b.a(aVar, o, str);
        this.f4776e = bVarA;
        this.h = new o1(this);
        com.google.android.gms.common.api.internal.g gVarY = com.google.android.gms.common.api.internal.g.y(this.f4772a);
        this.j = gVarY;
        this.g = gVarY.n();
        this.i = aVar2.f4779a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            a0.u(activity, gVarY, bVarA);
        }
        gVarY.c(this);
    }

    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o, a aVar2) {
        this(context, null, aVar, o, aVar2);
    }

    @Deprecated
    public c(Context context, com.google.android.gms.common.api.a<O> aVar, O o, r rVar) {
        a.C0177a c0177a = new a.C0177a();
        c0177a.c(rVar);
        this(context, aVar, o, c0177a.a());
    }
}
