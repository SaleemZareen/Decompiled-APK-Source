package com.google.firebase.auth;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000firebaseauthapi.ah;
import com.google.android.gms.internal.p000firebaseauthapi.dh;
import com.google.android.gms.internal.p000firebaseauthapi.hh;
import com.google.android.gms.internal.p000firebaseauthapi.xh;
import com.google.android.gms.internal.p000firebaseauthapi.zh;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import com.google.firebase.auth.internal.b0;
import com.google.firebase.auth.internal.e0;
import com.google.firebase.auth.internal.f0;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FirebaseAuth implements com.google.firebase.auth.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.c f7930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<b> f7931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.google.firebase.auth.internal.a> f7932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a> f7933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ah f7934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FirebaseUser f7935f;
    private final Object g;
    private String h;
    private final Object i;
    private String j;
    private final com.google.firebase.auth.internal.y k;
    private final e0 l;
    private com.google.firebase.auth.internal.a0 m;
    private b0 n;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
    public interface a {
        void a(FirebaseAuth firebaseAuth);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
    public interface b {
        void a(FirebaseAuth firebaseAuth);
    }

    public FirebaseAuth(com.google.firebase.c cVar) {
        zzwg zzwgVarD;
        String strB = cVar.m().b();
        com.google.android.gms.common.internal.p.g(strB);
        ah ahVarA = zh.a(cVar.i(), xh.a(strB));
        com.google.firebase.auth.internal.y yVar = new com.google.firebase.auth.internal.y(cVar.i(), cVar.n());
        e0 e0VarA = e0.a();
        f0 f0VarA = f0.a();
        this.g = new Object();
        this.i = new Object();
        com.google.android.gms.common.internal.p.k(cVar);
        this.f7930a = cVar;
        com.google.android.gms.common.internal.p.k(ahVarA);
        this.f7934e = ahVarA;
        com.google.android.gms.common.internal.p.k(yVar);
        com.google.firebase.auth.internal.y yVar2 = yVar;
        this.k = yVar2;
        com.google.android.gms.common.internal.p.k(e0VarA);
        e0 e0Var = e0VarA;
        this.l = e0Var;
        com.google.android.gms.common.internal.p.k(f0VarA);
        this.f7931b = new CopyOnWriteArrayList();
        this.f7932c = new CopyOnWriteArrayList();
        this.f7933d = new CopyOnWriteArrayList();
        this.n = b0.a();
        FirebaseUser firebaseUserB = yVar2.b();
        this.f7935f = firebaseUserB;
        if (firebaseUserB != null && (zzwgVarD = yVar2.d(firebaseUserB)) != null) {
            o(this.f7935f, zzwgVarD, false, false);
        }
        e0Var.d(this);
    }

    @Keep
    public static FirebaseAuth getInstance() {
        return (FirebaseAuth) com.google.firebase.c.j().g(FirebaseAuth.class);
    }

    private final boolean n(String str) {
        com.google.firebase.auth.a aVarB = com.google.firebase.auth.a.b(str);
        return (aVarB == null || TextUtils.equals(this.j, aVarB.c())) ? false : true;
    }

    @Override // com.google.firebase.auth.internal.b
    public void a(com.google.firebase.auth.internal.a aVar) {
        com.google.android.gms.common.internal.p.k(aVar);
        this.f7932c.add(aVar);
        r().a(this.f7932c.size());
    }

    @Override // com.google.firebase.auth.internal.b
    public final com.google.android.gms.tasks.j<c> b(boolean z) {
        return v(this.f7935f, z);
    }

    public FirebaseUser c() {
        return this.f7935f;
    }

    public String d() {
        String str;
        synchronized (this.g) {
            str = this.h;
        }
        return str;
    }

    public com.google.android.gms.tasks.j<AuthResult> e() {
        return this.l.c();
    }

    public String f() {
        String str;
        synchronized (this.i) {
            str = this.j;
        }
        return str;
    }

    public void g(String str) {
        com.google.android.gms.common.internal.p.g(str);
        synchronized (this.i) {
            this.j = str;
        }
    }

    public com.google.android.gms.tasks.j<AuthResult> h(AuthCredential authCredential) {
        com.google.android.gms.common.internal.p.k(authCredential);
        AuthCredential authCredentialX1 = authCredential.X1();
        if (!(authCredentialX1 instanceof EmailAuthCredential)) {
            if (authCredentialX1 instanceof PhoneAuthCredential) {
                return this.f7934e.n(this.f7930a, (PhoneAuthCredential) authCredentialX1, this.j, new x(this));
            }
            return this.f7934e.h(this.f7930a, authCredentialX1, this.j, new x(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialX1;
        if (emailAuthCredential.f2()) {
            return n(emailAuthCredential.b2()) ? com.google.android.gms.tasks.m.e(hh.a(new Status(17072))) : this.f7934e.k(this.f7930a, emailAuthCredential, new x(this));
        }
        return this.f7934e.j(this.f7930a, emailAuthCredential.Z1(), emailAuthCredential.a2(), this.j, new x(this));
    }

    public void i() {
        p();
        com.google.firebase.auth.internal.a0 a0Var = this.m;
        if (a0Var != null) {
            a0Var.c();
        }
    }

    public com.google.android.gms.tasks.j<AuthResult> j(Activity activity, com.google.firebase.auth.b bVar) {
        com.google.android.gms.common.internal.p.k(bVar);
        com.google.android.gms.common.internal.p.k(activity);
        if (!dh.a()) {
            return com.google.android.gms.tasks.m.e(hh.a(new Status(17063)));
        }
        com.google.android.gms.tasks.k<AuthResult> kVar = new com.google.android.gms.tasks.k<>();
        if (!this.l.g(activity, kVar, this)) {
            return com.google.android.gms.tasks.m.e(hh.a(new Status(17057)));
        }
        this.l.b(activity.getApplicationContext(), this);
        bVar.a(activity);
        return kVar.a();
    }

    final void o(FirebaseUser firebaseUser, zzwg zzwgVar, boolean z, boolean z2) {
        boolean z3;
        com.google.android.gms.common.internal.p.k(firebaseUser);
        com.google.android.gms.common.internal.p.k(zzwgVar);
        boolean z4 = true;
        boolean z5 = this.f7935f != null && firebaseUser.V().equals(this.f7935f.V());
        if (z5 || !z2) {
            FirebaseUser firebaseUser2 = this.f7935f;
            if (firebaseUser2 == null) {
                z3 = true;
            } else {
                boolean z6 = !z5 || (firebaseUser2.g2().Z1().equals(zzwgVar.Z1()) ^ true);
                z3 = true ^ z5;
                z4 = z6;
            }
            com.google.android.gms.common.internal.p.k(firebaseUser);
            FirebaseUser firebaseUser3 = this.f7935f;
            if (firebaseUser3 == null) {
                this.f7935f = firebaseUser;
            } else {
                firebaseUser3.d2(firebaseUser.X1());
                if (!firebaseUser.Z1()) {
                    this.f7935f.e2();
                }
                this.f7935f.k2(firebaseUser.W1().a());
            }
            if (z) {
                this.k.a(this.f7935f);
            }
            if (z4) {
                FirebaseUser firebaseUser4 = this.f7935f;
                if (firebaseUser4 != null) {
                    firebaseUser4.h2(zzwgVar);
                }
                t(this.f7935f);
            }
            if (z3) {
                u(this.f7935f);
            }
            if (z) {
                this.k.c(firebaseUser, zzwgVar);
            }
            r().b(this.f7935f.g2());
        }
    }

    public final void p() {
        FirebaseUser firebaseUser = this.f7935f;
        if (firebaseUser != null) {
            com.google.firebase.auth.internal.y yVar = this.k;
            com.google.android.gms.common.internal.p.k(firebaseUser);
            yVar.e(String.format("com.google.firebase.auth.GET_TOKEN_RESPONSE.%s", firebaseUser.V()));
            this.f7935f = null;
        }
        this.k.e("com.google.firebase.auth.FIREBASE_USER");
        t(null);
        u(null);
    }

    public final synchronized void q(com.google.firebase.auth.internal.a0 a0Var) {
        this.m = a0Var;
    }

    public final synchronized com.google.firebase.auth.internal.a0 r() {
        if (this.m == null) {
            q(new com.google.firebase.auth.internal.a0(this.f7930a));
        }
        return this.m;
    }

    public final com.google.firebase.c s() {
        return this.f7930a;
    }

    public final void t(FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            String strV = firebaseUser.V();
            StringBuilder sb = new StringBuilder(String.valueOf(strV).length() + 45);
            sb.append("Notifying id token listeners about user ( ");
            sb.append(strV);
            sb.append(" ).");
            Log.d("FirebaseAuth", sb.toString());
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        this.n.execute(new u(this, new com.google.firebase.p.b(firebaseUser != null ? firebaseUser.j2() : null)));
    }

    public final void u(FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            String strV = firebaseUser.V();
            StringBuilder sb = new StringBuilder(String.valueOf(strV).length() + 47);
            sb.append("Notifying auth state listeners about user ( ");
            sb.append(strV);
            sb.append(" ).");
            Log.d("FirebaseAuth", sb.toString());
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        this.n.execute(new v(this));
    }

    public final com.google.android.gms.tasks.j<c> v(FirebaseUser firebaseUser, boolean z) {
        if (firebaseUser == null) {
            return com.google.android.gms.tasks.m.e(hh.a(new Status(17495)));
        }
        zzwg zzwgVarG2 = firebaseUser.g2();
        return (!zzwgVarG2.W1() || z) ? this.f7934e.g(this.f7930a, firebaseUser, zzwgVarG2.Y1(), new w(this)) : com.google.android.gms.tasks.m.f(com.google.firebase.auth.internal.t.a(zzwgVarG2.Z1()));
    }

    public final com.google.android.gms.tasks.j<AuthResult> w(FirebaseUser firebaseUser, AuthCredential authCredential) {
        com.google.android.gms.common.internal.p.k(firebaseUser);
        com.google.android.gms.common.internal.p.k(authCredential);
        AuthCredential authCredentialX1 = authCredential.X1();
        if (!(authCredentialX1 instanceof EmailAuthCredential)) {
            return authCredentialX1 instanceof PhoneAuthCredential ? this.f7934e.o(this.f7930a, firebaseUser, (PhoneAuthCredential) authCredentialX1, this.j, new y(this)) : this.f7934e.i(this.f7930a, firebaseUser, authCredentialX1, firebaseUser.Y1(), new y(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialX1;
        if ("password".equals(emailAuthCredential.Y1())) {
            return this.f7934e.l(this.f7930a, firebaseUser, emailAuthCredential.Z1(), emailAuthCredential.a2(), firebaseUser.Y1(), new y(this));
        }
        return n(emailAuthCredential.b2()) ? com.google.android.gms.tasks.m.e(hh.a(new Status(17072))) : this.f7934e.m(this.f7930a, firebaseUser, emailAuthCredential, new y(this));
    }

    public final com.google.android.gms.tasks.j<AuthResult> x(FirebaseUser firebaseUser, AuthCredential authCredential) {
        com.google.android.gms.common.internal.p.k(authCredential);
        com.google.android.gms.common.internal.p.k(firebaseUser);
        return this.f7934e.e(this.f7930a, firebaseUser, authCredential.X1(), new y(this));
    }

    @Keep
    public static FirebaseAuth getInstance(com.google.firebase.c cVar) {
        return (FirebaseAuth) cVar.g(FirebaseAuth.class);
    }
}
