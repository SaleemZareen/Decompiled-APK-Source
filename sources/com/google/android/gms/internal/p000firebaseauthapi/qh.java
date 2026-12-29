package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public interface qh extends IInterface {
    void B1(zznq zznqVar) throws RemoteException;

    void F(zzwg zzwgVar) throws RemoteException;

    void G0(String str) throws RemoteException;

    void Q0(zzno zznoVar) throws RemoteException;

    void R(PhoneAuthCredential phoneAuthCredential) throws RemoteException;

    void S1(zzwr zzwrVar) throws RemoteException;

    void Z1(Status status) throws RemoteException;

    void a() throws RemoteException;

    void b() throws RemoteException;

    void c0(zzwg zzwgVar, zzvz zzvzVar) throws RemoteException;

    void e() throws RemoteException;

    void l2(zzvl zzvlVar) throws RemoteException;

    void p(String str) throws RemoteException;

    void s2(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException;

    void v(String str) throws RemoteException;
}
