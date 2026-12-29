package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.m;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.internal.c0;
import com.google.firebase.auth.internal.g0;
import com.google.firebase.auth.internal.v;
import com.google.firebase.auth.internal.zzt;
import com.google.firebase.auth.internal.zzx;
import com.google.firebase.auth.internal.zzz;
import com.google.firebase.c;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ah extends wf<yh> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final yh f5750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Future<sf<yh>> f5751d = a();

    ah(Context context, yh yhVar) {
        this.f5749b = context;
        this.f5750c = yhVar;
    }

    static zzx f(c cVar, zzvz zzvzVar) {
        p.k(cVar);
        p.k(zzvzVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzt(zzvzVar, "firebase"));
        List<zzwm> listK2 = zzvzVar.k2();
        if (listK2 != null && !listK2.isEmpty()) {
            for (int i = 0; i < listK2.size(); i++) {
                arrayList.add(new zzt(listK2.get(i)));
            }
        }
        zzx zzxVar = new zzx(cVar, arrayList);
        zzxVar.p2(new zzz(zzvzVar.c2(), zzvzVar.b2()));
        zzxVar.q2(zzvzVar.d2());
        zzxVar.s2(zzvzVar.m2());
        zzxVar.k2(v.b(zzvzVar.o2()));
        return zzxVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.wf
    final Future<sf<yh>> a() {
        Future<sf<yh>> future = this.f5751d;
        if (future != null) {
            return future;
        }
        return o8.a().zza(2).submit(new bh(this.f5750c, this.f5749b));
    }

    public final j<AuthResult> e(c cVar, FirebaseUser firebaseUser, AuthCredential authCredential, c0 c0Var) {
        p.k(cVar);
        p.k(authCredential);
        p.k(firebaseUser);
        p.k(c0Var);
        List<String> listC2 = firebaseUser.c2();
        if (listC2 != null && listC2.contains(authCredential.W1())) {
            return m.e(hh.a(new Status(17015)));
        }
        if (authCredential instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredential;
            if (emailAuthCredential.f2()) {
                hg hgVar = new hg(emailAuthCredential);
                hgVar.b(cVar);
                hgVar.c(firebaseUser);
                hgVar.d(c0Var);
                hgVar.e(c0Var);
                return c(hgVar);
            }
            bg bgVar = new bg(emailAuthCredential);
            bgVar.b(cVar);
            bgVar.c(firebaseUser);
            bgVar.d(c0Var);
            bgVar.e(c0Var);
            return c(bgVar);
        }
        if (authCredential instanceof PhoneAuthCredential) {
            yi.a();
            fg fgVar = new fg((PhoneAuthCredential) authCredential);
            fgVar.b(cVar);
            fgVar.c(firebaseUser);
            fgVar.d(c0Var);
            fgVar.e(c0Var);
            return c(fgVar);
        }
        p.k(cVar);
        p.k(authCredential);
        p.k(firebaseUser);
        p.k(c0Var);
        dg dgVar = new dg(authCredential);
        dgVar.b(cVar);
        dgVar.c(firebaseUser);
        dgVar.d(c0Var);
        dgVar.e(c0Var);
        return c(dgVar);
    }

    public final j<com.google.firebase.auth.c> g(c cVar, FirebaseUser firebaseUser, String str, c0 c0Var) {
        zf zfVar = new zf(str);
        zfVar.b(cVar);
        zfVar.c(firebaseUser);
        zfVar.d(c0Var);
        zfVar.e(c0Var);
        return b(zfVar);
    }

    public final j<AuthResult> h(c cVar, AuthCredential authCredential, String str, g0 g0Var) {
        sg sgVar = new sg(authCredential, str);
        sgVar.b(cVar);
        sgVar.d(g0Var);
        return c(sgVar);
    }

    public final j<AuthResult> i(c cVar, FirebaseUser firebaseUser, AuthCredential authCredential, String str, c0 c0Var) {
        jg jgVar = new jg(authCredential, str);
        jgVar.b(cVar);
        jgVar.c(firebaseUser);
        jgVar.d(c0Var);
        jgVar.e(c0Var);
        return c(jgVar);
    }

    public final j<AuthResult> j(c cVar, String str, String str2, String str3, g0 g0Var) {
        ug ugVar = new ug(str, str2, str3);
        ugVar.b(cVar);
        ugVar.d(g0Var);
        return c(ugVar);
    }

    public final j<AuthResult> k(c cVar, EmailAuthCredential emailAuthCredential, g0 g0Var) {
        wg wgVar = new wg(emailAuthCredential);
        wgVar.b(cVar);
        wgVar.d(g0Var);
        return c(wgVar);
    }

    public final j<AuthResult> l(c cVar, FirebaseUser firebaseUser, String str, String str2, String str3, c0 c0Var) {
        og ogVar = new og(str, str2, str3);
        ogVar.b(cVar);
        ogVar.c(firebaseUser);
        ogVar.d(c0Var);
        ogVar.e(c0Var);
        return c(ogVar);
    }

    public final j<AuthResult> m(c cVar, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, c0 c0Var) {
        lg lgVar = new lg(emailAuthCredential);
        lgVar.b(cVar);
        lgVar.c(firebaseUser);
        lgVar.d(c0Var);
        lgVar.e(c0Var);
        return c(lgVar);
    }

    public final j<AuthResult> n(c cVar, PhoneAuthCredential phoneAuthCredential, String str, g0 g0Var) {
        yi.a();
        yg ygVar = new yg(phoneAuthCredential, str);
        ygVar.b(cVar);
        ygVar.d(g0Var);
        return c(ygVar);
    }

    public final j<AuthResult> o(c cVar, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, c0 c0Var) {
        yi.a();
        qg qgVar = new qg(phoneAuthCredential, str);
        qgVar.b(cVar);
        qgVar.c(firebaseUser);
        qgVar.d(c0Var);
        qgVar.e(c0Var);
        return c(qgVar);
    }
}
