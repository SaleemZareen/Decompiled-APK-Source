package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwt extends AbstractSafeParcelable implements bi {
    public static final Parcelable.Creator<zzwt> CREATOR = new lk();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6253f;
    private final long g;
    private final boolean h;
    private final String i;
    private final String j;
    private final String k;
    private final boolean l;
    private final String m;
    private jj n;

    public zzwt(String str, long j, boolean z, String str2, String str3, String str4, boolean z2, String str5) {
        p.g(str);
        this.f6253f = str;
        this.g = j;
        this.h = z;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = z2;
        this.m = str5;
    }

    public final String W1() {
        return this.f6253f;
    }

    public final long X1() {
        return this.g;
    }

    public final boolean Y1() {
        return this.h;
    }

    public final String Z1() {
        return this.i;
    }

    public final boolean a2() {
        return this.l;
    }

    public final void b2(jj jjVar) {
        this.n = jjVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 1, this.f6253f, false);
        a.q(parcel, 2, this.g);
        a.c(parcel, 3, this.h);
        a.t(parcel, 4, this.i, false);
        a.t(parcel, 5, this.j, false);
        a.t(parcel, 6, this.k, false);
        a.c(parcel, 7, this.l);
        a.t(parcel, 8, this.m, false);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("phoneNumber", this.f6253f);
        String str = this.j;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        String str2 = this.k;
        if (str2 != null) {
            jSONObject.put("recaptchaToken", str2);
        }
        jj jjVar = this.n;
        if (jjVar != null) {
            jSONObject.put("autoRetrievalInfo", jjVar.a());
        }
        String str3 = this.m;
        if (str3 != null) {
            jSONObject.put("safetyNetToken", str3);
        }
        return jSONObject.toString();
    }
}
