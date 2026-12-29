package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class rh extends a implements th {
    rh(IBinder iBinder) {
        super(iBinder, "com.google.firebase.auth.api.internal.IFirebaseAuthService");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void B(zzma zzmaVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzmaVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_tooltipForegroundColor, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void H(zzmw zzmwVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzmwVar);
        m3.c(parcelZ2, qhVar);
        d2(129, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void K1(zzmu zzmuVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzmuVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_textColorAlertDialogListItem, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void N0(zzmq zzmqVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzmqVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_textAppearanceListItemSmall, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void U(zzmc zzmcVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzmcVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_windowNoTitle, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void X1(zzly zzlyVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzlyVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_toolbarStyle, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void c2(zzmy zzmyVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzmyVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_windowMinWidthMinor, parcelZ2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.th
    public final void n1(zzlu zzluVar, qh qhVar) throws RemoteException {
        Parcel parcelZ2 = z2();
        m3.b(parcelZ2, zzluVar);
        m3.c(parcelZ2, qhVar);
        d2(R.styleable.AppCompatTheme_textAppearanceListItem, parcelZ2);
    }
}
