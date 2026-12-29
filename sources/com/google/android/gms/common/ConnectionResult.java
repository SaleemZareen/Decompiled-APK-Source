package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4751f;
    private final int g;
    private final PendingIntent h;
    private final String i;
    public static final ConnectionResult j = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new o();

    public ConnectionResult(int i) {
        this(i, null, null);
    }

    ConnectionResult(int i, int i2, PendingIntent pendingIntent, String str) {
        this.f4751f = i;
        this.g = i2;
        this.h = pendingIntent;
        this.i = str;
    }

    static String c2(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case com.google.android.gms.common.api.b.SUCCESS_CACHE /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i + ")";
                }
        }
    }

    public int W1() {
        return this.g;
    }

    public String X1() {
        return this.i;
    }

    public PendingIntent Y1() {
        return this.h;
    }

    public boolean Z1() {
        return (this.g == 0 || this.h == null) ? false : true;
    }

    public boolean a2() {
        return this.g == 0;
    }

    public void b2(Activity activity, int i) throws IntentSender.SendIntentException {
        if (Z1()) {
            PendingIntent pendingIntent = this.h;
            com.google.android.gms.common.internal.p.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.g == connectionResult.g && com.google.android.gms.common.internal.n.b(this.h, connectionResult.h) && com.google.android.gms.common.internal.n.b(this.i, connectionResult.i);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.n.c(Integer.valueOf(this.g), this.h, this.i);
    }

    public String toString() {
        com.google.android.gms.common.internal.n.a aVarD = com.google.android.gms.common.internal.n.d(this);
        aVarD.a("statusCode", c2(this.g));
        aVarD.a("resolution", this.h);
        aVarD.a("message", this.i);
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4751f);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 2, W1());
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, Y1(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, X1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }
}
