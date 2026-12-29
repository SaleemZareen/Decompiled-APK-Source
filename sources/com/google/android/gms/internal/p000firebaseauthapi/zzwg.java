package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.util.i;
import com.google.android.gms.common.util.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwg extends AbstractSafeParcelable implements ci<zzwg> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6248f;
    private String g;
    private Long h;
    private String i;
    private Long j;
    private static final String k = zzwg.class.getSimpleName();
    public static final Parcelable.Creator<zzwg> CREATOR = new dk();

    public zzwg() {
        this.j = Long.valueOf(System.currentTimeMillis());
    }

    public static zzwg e2(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            zzwg zzwgVar = new zzwg();
            zzwgVar.f6248f = jSONObject.optString("refresh_token", null);
            zzwgVar.g = jSONObject.optString("access_token", null);
            zzwgVar.h = Long.valueOf(jSONObject.optLong("expires_in"));
            zzwgVar.i = jSONObject.optString("token_type", null);
            zzwgVar.j = Long.valueOf(jSONObject.optLong("issued_at"));
            return zzwgVar;
        } catch (JSONException e2) {
            Log.d(k, "Failed to read GetTokenResponse from JSONObject");
            throw new zzlb(e2);
        }
    }

    public final boolean W1() {
        return i.d().a() + 300000 < this.j.longValue() + (this.h.longValue() * 1000);
    }

    public final void X1(String str) {
        p.g(str);
        this.f6248f = str;
    }

    public final String Y1() {
        return this.f6248f;
    }

    public final String Z1() {
        return this.g;
    }

    public final long a2() {
        Long l = this.h;
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }

    public final String b2() {
        return this.i;
    }

    public final long c2() {
        return this.j.longValue();
    }

    public final String d2() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refresh_token", this.f6248f);
            jSONObject.put("access_token", this.g);
            jSONObject.put("expires_in", this.h);
            jSONObject.put("token_type", this.i);
            jSONObject.put("issued_at", this.j);
            return jSONObject.toString();
        } catch (JSONException e2) {
            Log.d(k, "Failed to convert GetTokenResponse to JSON");
            throw new zzlb(e2);
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6248f, false);
        a.t(parcel, 3, this.g, false);
        a.r(parcel, 4, Long.valueOf(a2()), false);
        a.t(parcel, 5, this.i, false);
        a.r(parcel, 6, Long.valueOf(this.j.longValue()), false);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6248f = o.a(jSONObject.optString("refresh_token"));
            this.g = o.a(jSONObject.optString("access_token"));
            this.h = Long.valueOf(jSONObject.optLong("expires_in", 0L));
            this.i = o.a(jSONObject.optString("token_type"));
            this.j = Long.valueOf(System.currentTimeMillis());
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, k, str);
        }
    }

    public zzwg(String str, String str2, Long l, String str3) {
        this(str, str2, l, str3, Long.valueOf(System.currentTimeMillis()));
    }

    zzwg(String str, String str2, Long l, String str3, Long l2) {
        this.f6248f = str;
        this.g = str2;
        this.h = l;
        this.i = str3;
        this.j = l2;
    }
}
