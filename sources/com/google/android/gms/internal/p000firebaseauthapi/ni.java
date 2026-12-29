package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.p;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.internal.g;
import com.google.firebase.auth.internal.k;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ni extends ph {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ qi f6011f;

    ni(qi qiVar) {
        this.f6011f = qiVar;
    }

    private final void y2(Status status, AuthCredential authCredential, String str, String str2) {
        qi.j(this.f6011f, status);
        qi qiVar = this.f6011f;
        qiVar.o = authCredential;
        qiVar.p = str;
        qiVar.q = str2;
        k kVar = qiVar.f6056f;
        if (kVar != null) {
            kVar.j(status);
        }
        this.f6011f.g(status);
    }

    private final void z2(oi oiVar) {
        this.f6011f.h.execute(new mi(this, oiVar));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void B1(zznq zznqVar) {
        qi qiVar = this.f6011f;
        qiVar.r = zznqVar;
        qiVar.g(g.a("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void F(zzwg zzwgVar) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 1;
        StringBuilder sb = new StringBuilder(37);
        sb.append("Unexpected response type: ");
        sb.append(i);
        p.o(z, sb.toString());
        qi qiVar = this.f6011f;
        qiVar.i = zzwgVar;
        qi.h(qiVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void G0(String str) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 7;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi qiVar = this.f6011f;
        qiVar.m = str;
        qi.h(qiVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void Q0(zzno zznoVar) {
        y2(zznoVar.W1(), zznoVar.X1(), zznoVar.Y1(), zznoVar.Z1());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void R(PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 8;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi.i(this.f6011f, true);
        z2(new ji(this, phoneAuthCredential));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void S1(zzwr zzwrVar) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 4;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi qiVar = this.f6011f;
        qiVar.l = zzwrVar;
        qi.h(qiVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void Z1(Status status) throws RemoteException {
        String strY1 = status.Y1();
        if (strY1 != null) {
            if (strY1.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081);
            } else if (strY1.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082);
            } else if (strY1.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083);
            } else if (strY1.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084);
            } else if (strY1.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085);
            } else if (strY1.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086);
            } else if (strY1.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087);
            } else if (strY1.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088);
            } else if (strY1.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089);
            } else if (strY1.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090);
            }
        }
        qi qiVar = this.f6011f;
        if (qiVar.f6051a == 8) {
            qi.i(qiVar, true);
            z2(new li(this, status));
        } else {
            qi.j(qiVar, status);
            this.f6011f.g(status);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void a() throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 5;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi.h(this.f6011f);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void b() throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 6;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi.h(this.f6011f);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void c0(zzwg zzwgVar, zzvz zzvzVar) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 2;
        StringBuilder sb = new StringBuilder(37);
        sb.append("Unexpected response type: ");
        sb.append(i);
        p.o(z, sb.toString());
        qi qiVar = this.f6011f;
        qiVar.i = zzwgVar;
        qiVar.j = zzvzVar;
        qi.h(qiVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void e() throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 9;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi.h(this.f6011f);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void l2(zzvl zzvlVar) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 3;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi qiVar = this.f6011f;
        qiVar.k = zzvlVar;
        qi.h(qiVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void p(String str) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 8;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        this.f6011f.n = str;
        z2(new ii(this, str));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void s2(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 2;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        y2(status, phoneAuthCredential, null, null);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void v(String str) throws RemoteException {
        int i = this.f6011f.f6051a;
        boolean z = i == 8;
        StringBuilder sb = new StringBuilder(36);
        sb.append("Unexpected response type ");
        sb.append(i);
        p.o(z, sb.toString());
        qi qiVar = this.f6011f;
        qiVar.n = str;
        qi.i(qiVar, true);
        z2(new ki(this, str));
    }
}
