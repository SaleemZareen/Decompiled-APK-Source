package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.p;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.g;
import com.google.firebase.auth.zze;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class rf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ti f6066a;

    public rf(ti tiVar) {
        p.k(tiVar);
        this.f6066a = tiVar;
    }

    static /* synthetic */ void h(rf rfVar, yk ykVar, eh ehVar, ri riVar) {
        if (!ykVar.j()) {
            rfVar.o(new zzwg(ykVar.f(), ykVar.b(), Long.valueOf(ykVar.g()), "Bearer"), ykVar.e(), ykVar.d(), Boolean.valueOf(ykVar.h()), ykVar.o(), ehVar, riVar);
            return;
        }
        ehVar.n(new zzno(ykVar.a() ? new Status(17012) : g.a(ykVar.i()), ykVar.o(), ykVar.c(), ykVar.k()));
    }

    static /* synthetic */ void i(rf rfVar, eh ehVar, zzwg zzwgVar, nk nkVar, ri riVar) {
        p.k(ehVar);
        p.k(zzwgVar);
        p.k(nkVar);
        p.k(riVar);
        rfVar.f6066a.g(new wj(zzwgVar.Z1()), new ce(rfVar, riVar, ehVar, zzwgVar, nkVar));
    }

    static /* synthetic */ void k(rf rfVar, eh ehVar, zzwg zzwgVar, zzvz zzvzVar, nk nkVar, ri riVar) {
        p.k(ehVar);
        p.k(zzwgVar);
        p.k(zzvzVar);
        p.k(nkVar);
        p.k(riVar);
        rfVar.f6066a.h(nkVar, new de(rfVar, nkVar, zzvzVar, ehVar, zzwgVar, riVar));
    }

    private final void m(String str, si<zzwg> siVar) {
        p.k(siVar);
        p.g(str);
        zzwg zzwgVarE2 = zzwg.e2(str);
        if (zzwgVarE2.W1()) {
            siVar.zzb(zzwgVarE2);
        } else {
            this.f6066a.a(new vj(zzwgVarE2.Y1()), new qf(this, siVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(oj ojVar, eh ehVar) {
        p.k(ojVar);
        p.k(ehVar);
        this.f6066a.o(ojVar, new be(this, ehVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(zzwg zzwgVar, String str, String str2, Boolean bool, zze zzeVar, eh ehVar, ri riVar) {
        p.k(zzwgVar);
        p.k(riVar);
        p.k(ehVar);
        this.f6066a.g(new wj(zzwgVar.Z1()), new ee(this, riVar, str2, str, bool, zzeVar, ehVar, zzwgVar));
    }

    private final void p(ak akVar, eh ehVar) {
        p.k(akVar);
        p.k(ehVar);
        this.f6066a.j(akVar, new jf(this, ehVar));
    }

    public final void A(EmailAuthCredential emailAuthCredential, eh ehVar) {
        p.k(emailAuthCredential);
        p.k(ehVar);
        if (emailAuthCredential.d2()) {
            m(emailAuthCredential.c2(), new ae(this, emailAuthCredential, ehVar));
        } else {
            n(new oj(emailAuthCredential, null), ehVar);
        }
    }

    public final void B(String str, String str2, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        this.f6066a.i(new lj(str, str2), new fe(this, ehVar));
    }

    public final void C(String str, ActionCodeSettings actionCodeSettings, String str2, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        ak akVar = new ak(actionCodeSettings.e2());
        akVar.b(str);
        akVar.d(actionCodeSettings);
        akVar.e(str2);
        this.f6066a.j(akVar, new he(this, ehVar));
    }

    public final void D(String str, ActionCodeSettings actionCodeSettings, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        ak akVar = new ak(4);
        akVar.c(str);
        if (actionCodeSettings != null) {
            akVar.d(actionCodeSettings);
        }
        p(akVar, ehVar);
    }

    public final void E(String str, String str2, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        this.f6066a.f(new jk(str, null, str2), new ie(this, ehVar));
    }

    public final void F(String str, String str2, String str3, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        this.f6066a.f(new jk(str, str2, str3), new ke(this, ehVar));
    }

    public final void G(zzwt zzwtVar, eh ehVar) {
        p.g(zzwtVar.W1());
        p.k(ehVar);
        this.f6066a.k(zzwtVar, new le(this, ehVar));
    }

    public final void H(Context context, dl dlVar, eh ehVar) {
        p.k(dlVar);
        p.k(ehVar);
        this.f6066a.l(null, dlVar, new me(this, ehVar));
    }

    public final void I(String str, String str2, String str3, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.g(str3);
        p.k(ehVar);
        m(str3, new ne(this, str, str2, ehVar));
    }

    public final void J(Context context, String str, dl dlVar, eh ehVar) {
        p.g(str);
        p.k(dlVar);
        p.k(ehVar);
        m(str, new pe(this, dlVar, null, ehVar));
    }

    public final void K(String str, zzxg zzxgVar, eh ehVar) {
        p.g(str);
        p.k(zzxgVar);
        p.k(ehVar);
        m(str, new re(this, zzxgVar, ehVar));
    }

    public final void L(String str, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        m(str, new se(this, ehVar));
    }

    public final void M(String str, String str2, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        m(str2, new ue(this, str, ehVar));
    }

    public final void N(String str, String str2, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        m(str, new we(this, str2, ehVar));
    }

    public final void O(sk skVar, eh ehVar) {
        p.k(skVar);
        p.k(ehVar);
        this.f6066a.p(skVar, new xe(this, ehVar));
    }

    public final void P(Context context, qj qjVar, String str, eh ehVar) {
        p.k(qjVar);
        p.k(ehVar);
        m(str, new af(this, qjVar, null, ehVar));
    }

    public final void a(Context context, sj sjVar, eh ehVar) {
        p.k(sjVar);
        p.k(ehVar);
        this.f6066a.t(null, sjVar, new bf(this, ehVar));
    }

    public final void b(uk ukVar, eh ehVar) {
        p.k(ukVar);
        p.k(ehVar);
        this.f6066a.s(ukVar, new cf(this, ehVar));
    }

    public final void c(ak akVar, eh ehVar) {
        p(akVar, ehVar);
    }

    public final void d(String str, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        m(str, new ef(this, ehVar));
    }

    public final void e(String str, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        m(str, new gf(this, ehVar));
    }

    public final void f(String str, eh ehVar) {
        p.k(ehVar);
        this.f6066a.n(str, new Cif(this, ehVar));
    }

    public final void q(String str, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        this.f6066a.a(new vj(str), new je(this, ehVar));
    }

    public final void r(zk zkVar, eh ehVar) {
        p.k(zkVar);
        p.k(ehVar);
        this.f6066a.b(zkVar, new ye(this, ehVar));
    }

    public final void s(Context context, zzxg zzxgVar, eh ehVar) {
        p.k(zzxgVar);
        p.k(ehVar);
        zzxgVar.a2(true);
        this.f6066a.c(null, zzxgVar, new kf(this, ehVar));
    }

    public final void t(String str, eh ehVar) {
        p.k(ehVar);
        this.f6066a.d(new pk(str), new lf(this, ehVar));
    }

    public final void u(String str, UserProfileChangeRequest userProfileChangeRequest, eh ehVar) {
        p.g(str);
        p.k(userProfileChangeRequest);
        p.k(ehVar);
        m(str, new mf(this, userProfileChangeRequest, ehVar));
    }

    public final void v(String str, String str2, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        m(str, new nf(this, str2, ehVar));
    }

    public final void w(String str, String str2, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        m(str, new of(this, str2, ehVar));
    }

    public final void x(String str, String str2, eh ehVar) {
        p.g(str);
        p.k(ehVar);
        nk nkVar = new nk();
        nkVar.l(str);
        nkVar.m(str2);
        this.f6066a.h(nkVar, new pf(this, ehVar));
    }

    public final void y(String str, String str2, String str3, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        this.f6066a.d(new pk(str, str2, null, str3), new yd(this, ehVar));
    }

    public final void z(Context context, String str, String str2, String str3, eh ehVar) {
        p.g(str);
        p.g(str2);
        p.k(ehVar);
        this.f6066a.e(null, new bl(str, str2, str3), new zd(this, ehVar));
    }
}
