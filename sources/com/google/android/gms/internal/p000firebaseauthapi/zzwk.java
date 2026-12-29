package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzwk> CREATOR = new gk();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6249f;
    private final String g;
    private final String h;
    private final long i;

    public zzwk(String str, String str2, String str3, long j) {
        this.f6249f = str;
        p.g(str2);
        this.g = str2;
        this.h = str3;
        this.i = j;
    }

    public static zzwk Z1(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString = jSONObject.optString("phoneInfo", null);
        String strOptString2 = jSONObject.optString("mfaEnrollmentId", null);
        String strOptString3 = jSONObject.optString("displayName", null);
        long jOptLong = 0;
        if (jSONObject != null && jSONObject.has("enrolledAt") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("enrolledAt")) != null && jSONObjectOptJSONObject.has("seconds")) {
            jOptLong = jSONObjectOptJSONObject.optLong("seconds", 0L);
        }
        zzwk zzwkVar = new zzwk(strOptString, strOptString2, strOptString3, jOptLong);
        jSONObject.optString("unobfuscatedPhoneInfo");
        return zzwkVar;
    }

    public static List<zzwk> a2(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(Z1(jSONArray.getJSONObject(i)));
        }
        return arrayList;
    }

    public final String W1() {
        return this.g;
    }

    public final String X1() {
        return this.h;
    }

    public final long Y1() {
        return this.i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6249f, false);
        a.t(parcel, 2, this.g, false);
        a.t(parcel, 3, this.h, false);
        a.q(parcel, 4, this.i);
        a.b(parcel, iA);
    }

    public final String zza() {
        return this.f6249f;
    }
}
