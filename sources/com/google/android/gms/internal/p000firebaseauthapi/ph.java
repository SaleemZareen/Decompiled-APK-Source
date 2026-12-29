package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.PhoneAuthCredential;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ph extends l2 implements qh {
    public ph() {
        super("com.google.firebase.auth.api.internal.IFirebaseAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                F((zzwg) m3.a(parcel, zzwg.CREATOR));
                return true;
            case 2:
                c0((zzwg) m3.a(parcel, zzwg.CREATOR), (zzvz) m3.a(parcel, zzvz.CREATOR));
                return true;
            case 3:
                l2((zzvl) m3.a(parcel, zzvl.CREATOR));
                return true;
            case 4:
                S1((zzwr) m3.a(parcel, zzwr.CREATOR));
                return true;
            case 5:
                Z1((Status) m3.a(parcel, Status.CREATOR));
                return true;
            case 6:
                a();
                return true;
            case 7:
                b();
                return true;
            case 8:
                G0(parcel.readString());
                return true;
            case 9:
                p(parcel.readString());
                return true;
            case 10:
                R((PhoneAuthCredential) m3.a(parcel, PhoneAuthCredential.CREATOR));
                return true;
            case 11:
                v(parcel.readString());
                return true;
            case 12:
                s2((Status) m3.a(parcel, Status.CREATOR), (PhoneAuthCredential) m3.a(parcel, PhoneAuthCredential.CREATOR));
                return true;
            case 13:
                e();
                return true;
            case 14:
                Q0((zzno) m3.a(parcel, zzno.CREATOR));
                return true;
            case 15:
                B1((zznq) m3.a(parcel, zznq.CREATOR));
                return true;
            default:
                return false;
        }
    }
}
