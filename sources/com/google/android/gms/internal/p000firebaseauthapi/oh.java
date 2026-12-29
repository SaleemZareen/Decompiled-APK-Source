package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class oh extends a implements qh {
    oh(IBinder iBinder) {
        super(iBinder, "com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void B1(zznq zznqVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zznqVar);
        y2(15, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void F(zzwg zzwgVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzwgVar);
        y2(1, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void G0(String str) throws RemoteException {
        Parcel parcelZ2 = z2();
        parcelZ2.writeString(str);
        y2(8, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void Q0(zzno zznoVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zznoVar);
        y2(14, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void R(PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, phoneAuthCredential);
        y2(10, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void S1(zzwr zzwrVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzwrVar);
        y2(4, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void Z1(Status status) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, status);
        y2(5, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void a() throws RemoteException {
        y2(6, z2());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void b() throws RemoteException {
        y2(7, z2());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void c0(zzwg zzwgVar, zzvz zzvzVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzwgVar);
        m3.b(parcelZ2, zzvzVar);
        y2(2, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void e() throws RemoteException {
        y2(13, z2());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void l2(zzvl zzvlVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzvlVar);
        y2(3, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void p(String str) throws RemoteException {
        Parcel parcelZ2 = z2();
        parcelZ2.writeString(str);
        y2(9, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void s2(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, status);
        m3.b(parcelZ2, phoneAuthCredential);
        y2(12, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.qh
    public final void v(String str) throws RemoteException {
        Parcel parcelZ2 = z2();
        parcelZ2.writeString(str);
        y2(11, parcelZ2);
    }
}
