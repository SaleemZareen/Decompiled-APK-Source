package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.p;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.f;
import com.google.firebase.auth.internal.k;
import com.google.firebase.c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class qi<ResultT, CallbackT> implements vf<fh, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f6051a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f6053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected FirebaseUser f6054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected CallbackT f6055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected k f6056f;
    protected Executor h;
    protected zzwg i;
    protected zzvz j;
    protected zzvl k;
    protected zzwr l;
    protected String m;
    protected String n;
    protected AuthCredential o;
    protected String p;
    protected String q;
    protected zznq r;
    private boolean s;
    ResultT t;
    protected pi u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ni f6052b = new ni(this);
    protected final List<f> g = new ArrayList();

    public qi(int i) {
        this.f6051a = i;
    }

    static /* synthetic */ void h(qi qiVar) {
        qiVar.a();
        p.o(qiVar.s, "no success or failure set on method implementation");
    }

    static /* synthetic */ boolean i(qi qiVar, boolean z) {
        qiVar.s = true;
        return true;
    }

    static /* synthetic */ void j(qi qiVar, Status status) {
        k kVar = qiVar.f6056f;
        if (kVar != null) {
            kVar.j(status);
        }
    }

    public abstract void a();

    public final qi<ResultT, CallbackT> b(c cVar) {
        p.l(cVar, "firebaseApp cannot be null");
        this.f6053c = cVar;
        return this;
    }

    public final qi<ResultT, CallbackT> c(FirebaseUser firebaseUser) {
        p.l(firebaseUser, "firebaseUser cannot be null");
        this.f6054d = firebaseUser;
        return this;
    }

    public final qi<ResultT, CallbackT> d(CallbackT callbackt) {
        p.l(callbackt, "external callback cannot be null");
        this.f6055e = callbackt;
        return this;
    }

    public final qi<ResultT, CallbackT> e(k kVar) {
        p.l(kVar, "external failure callback cannot be null");
        this.f6056f = kVar;
        return this;
    }

    public final void f(ResultT resultt) {
        this.s = true;
        this.t = resultt;
        this.u.a(resultt, null);
    }

    public final void g(Status status) {
        this.s = true;
        this.u.a(null, status);
    }
}
