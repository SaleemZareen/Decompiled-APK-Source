package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r extends b.d.a.c.d.c.b implements s {
    public r() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // b.d.a.c.d.c.b
    protected final boolean d2(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case R.styleable.AppCompatTheme_textAppearanceListItem /* 101 */:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) b.d.a.c.d.c.d.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) b.d.a.c.d.c.d.a(parcel, Status.CREATOR);
                b.d.a.c.d.c.d.b(parcel);
                q2(googleSignInAccount, status);
                throw null;
            case R.styleable.AppCompatTheme_textAppearanceListItemSecondary /* 102 */:
                Status status2 = (Status) b.d.a.c.d.c.d.a(parcel, Status.CREATOR);
                b.d.a.c.d.c.d.b(parcel);
                O(status2);
                break;
            case R.styleable.AppCompatTheme_textAppearanceListItemSmall /* 103 */:
                Status status3 = (Status) b.d.a.c.d.c.d.a(parcel, Status.CREATOR);
                b.d.a.c.d.c.d.b(parcel);
                g2(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
