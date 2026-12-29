package com.google.firebase.auth;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.p000firebaseauthapi.zzlb;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class PhoneMultiFactorInfo extends MultiFactorInfo {
    public static final Parcelable.Creator<PhoneMultiFactorInfo> CREATOR = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7939f;
    private final String g;
    private final long h;
    private final String i;

    public PhoneMultiFactorInfo(String str, String str2, long j, String str3) {
        com.google.android.gms.common.internal.p.g(str);
        this.f7939f = str;
        this.g = str2;
        this.h = j;
        com.google.android.gms.common.internal.p.g(str3);
        this.i = str3;
    }

    public String A1() {
        return this.g;
    }

    public String V() {
        return this.f7939f;
    }

    @Override // com.google.firebase.auth.MultiFactorInfo
    public JSONObject W1() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("factorIdKey", "phone");
            jSONObject.putOpt("uid", this.f7939f);
            jSONObject.putOpt("displayName", this.g);
            jSONObject.putOpt("enrollmentTimestamp", Long.valueOf(this.h));
            jSONObject.putOpt("phoneNumber", this.i);
            return jSONObject;
        } catch (JSONException e2) {
            Log.d("PhoneMultiFactorInfo", "Failed to jsonify this object");
            throw new zzlb(e2);
        }
    }

    public long X1() {
        return this.h;
    }

    public String Y1() {
        return this.i;
    }

    @Override // android.os.Parcelable
    @SuppressLint({"FirebaseUnknownNullness"})
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, V(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, A1(), false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, X1());
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
