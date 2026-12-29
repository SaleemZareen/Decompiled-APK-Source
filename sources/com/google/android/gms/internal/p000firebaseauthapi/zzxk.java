package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.util.o;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxk extends AbstractSafeParcelable implements ci<zzxk> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6256f;
    private String g;
    private long h;
    private boolean i;
    private static final String j = zzxk.class.getSimpleName();
    public static final Parcelable.Creator<zzxk> CREATOR = new al();

    public zzxk() {
    }

    public final String W1() {
        return this.f6256f;
    }

    public final String X1() {
        return this.g;
    }

    public final long Y1() {
        return this.h;
    }

    public final boolean Z1() {
        return this.i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6256f, false);
        a.t(parcel, 3, this.g, false);
        a.q(parcel, 4, this.h);
        a.c(parcel, 5, this.i);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6256f = o.a(jSONObject.optString("idToken", null));
            this.g = o.a(jSONObject.optString("refreshToken", null));
            this.h = jSONObject.optLong("expiresIn", 0L);
            this.i = jSONObject.optBoolean("isNewUser", false);
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, j, str);
        }
    }

    zzxk(String str, String str2, long j2, boolean z) {
        this.f6256f = str;
        this.g = str2;
        this.h = j2;
        this.i = z;
    }
}
