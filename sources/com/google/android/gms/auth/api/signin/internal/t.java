package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t extends b.d.a.c.d.c.a implements IInterface {
    t(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void A2(s sVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.c.d.d(parcelD2, sVar);
        b.d.a.c.d.c.d.c(parcelD2, googleSignInOptions);
        y2(R.styleable.AppCompatTheme_textAppearanceListItemSecondary, parcelD2);
    }

    public final void z2(s sVar, GoogleSignInOptions googleSignInOptions) throws RemoteException {
        Parcel parcelD2 = d2();
        b.d.a.c.d.c.d.d(parcelD2, sVar);
        b.d.a.c.d.c.d.c(parcelD2, googleSignInOptions);
        y2(R.styleable.AppCompatTheme_textAppearanceListItemSmall, parcelD2);
    }
}
