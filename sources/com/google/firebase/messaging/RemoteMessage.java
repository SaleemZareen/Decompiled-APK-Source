package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Bundle f9271f;
    private Map<String, String> g;

    public RemoteMessage(Bundle bundle) {
        this.f9271f = bundle;
    }

    public Map<String, String> W1() {
        if (this.g == null) {
            this.g = b.a.a(this.f9271f);
        }
        return this.g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        u.c(this, parcel, i);
    }
}
