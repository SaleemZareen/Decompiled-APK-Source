package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.j.a;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qh f5835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f5836b;

    public eh(eh ehVar) {
        this(ehVar.f5835a, ehVar.f5836b);
    }

    public final void a(zzwg zzwgVar) {
        try {
            this.f5835a.F(zzwgVar);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending token result.", e2, new Object[0]);
        }
    }

    public final void b(zzwg zzwgVar, zzvz zzvzVar) {
        try {
            this.f5835a.c0(zzwgVar, zzvzVar);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending get token and account info user response", e2, new Object[0]);
        }
    }

    public final void c(zzvl zzvlVar) {
        try {
            this.f5835a.l2(zzvlVar);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending create auth uri response.", e2, new Object[0]);
        }
    }

    public final void d(zzwr zzwrVar) {
        try {
            this.f5835a.S1(zzwrVar);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending password reset response.", e2, new Object[0]);
        }
    }

    public final void e() {
        try {
            this.f5835a.a();
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending delete account response.", e2, new Object[0]);
        }
    }

    public final void f() {
        try {
            this.f5835a.b();
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending email verification response.", e2, new Object[0]);
        }
    }

    public final void g(String str) {
        try {
            this.f5835a.G0(str);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending set account info response.", e2, new Object[0]);
        }
    }

    public void h(String str) {
        try {
            this.f5835a.p(str);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending send verification code response.", e2, new Object[0]);
        }
    }

    public final void i(PhoneAuthCredential phoneAuthCredential) {
        try {
            this.f5835a.R(phoneAuthCredential);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending verification completed response.", e2, new Object[0]);
        }
    }

    public final void j(String str) {
        try {
            this.f5835a.v(str);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending auto retrieval timeout response.", e2, new Object[0]);
        }
    }

    public void k(Status status) {
        try {
            this.f5835a.Z1(status);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending failure result.", e2, new Object[0]);
        }
    }

    public final void l(Status status, PhoneAuthCredential phoneAuthCredential) {
        try {
            this.f5835a.s2(status, phoneAuthCredential);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending failure result.", e2, new Object[0]);
        }
    }

    public final void m() {
        try {
            this.f5835a.e();
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when setting FirebaseUI Version", e2, new Object[0]);
        }
    }

    public final void n(zzno zznoVar) {
        try {
            this.f5835a.Q0(zznoVar);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending failure result with credential", e2, new Object[0]);
        }
    }

    public final void o(zznq zznqVar) {
        try {
            this.f5835a.B1(zznqVar);
        } catch (RemoteException e2) {
            this.f5836b.b("RemoteException when sending failure result for mfa", e2, new Object[0]);
        }
    }

    public eh(qh qhVar, a aVar) {
        p.k(qhVar);
        this.f5835a = qhVar;
        p.k(aVar);
        this.f5836b = aVar;
    }
}
