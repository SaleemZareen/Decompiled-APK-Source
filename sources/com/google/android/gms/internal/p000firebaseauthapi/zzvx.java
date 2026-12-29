package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.util.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvx extends AbstractSafeParcelable implements ci<zzvx> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private zzwb f6245f;
    private static final String g = zzvx.class.getSimpleName();
    public static final Parcelable.Creator<zzvx> CREATOR = new xj();

    public zzvx() {
    }

    public final List<zzvz> W1() {
        return this.f6245f.W1();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.s(parcel, 2, this.f6245f, i, false);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        zzwb zzwbVar;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("users")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("users");
                Parcelable.Creator<zzwb> creator = zzwb.CREATOR;
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    zzwbVar = new zzwb(new ArrayList());
                } else {
                    ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
                    boolean z = false;
                    int i = 0;
                    while (i < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        arrayList.add(jSONObject2 == null ? new zzvz() : new zzvz(o.a(jSONObject2.optString("localId", null)), o.a(jSONObject2.optString("email", null)), jSONObject2.optBoolean("emailVerified", z), o.a(jSONObject2.optString("displayName", null)), o.a(jSONObject2.optString("photoUrl", null)), zzwo.Y1(jSONObject2.optJSONArray("providerUserInfo")), o.a(jSONObject2.optString("rawPassword", null)), o.a(jSONObject2.optString("phoneNumber", null)), jSONObject2.optLong("createdAt", 0L), jSONObject2.optLong("lastLoginAt", 0L), false, null, zzwk.a2(jSONObject2.optJSONArray("mfaInfo"))));
                        i++;
                        z = false;
                    }
                    zzwbVar = new zzwb(arrayList);
                }
            } else {
                zzwbVar = new zzwb();
            }
            this.f6245f = zzwbVar;
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, g, str);
        }
    }

    zzvx(zzwb zzwbVar) {
        this.f6245f = zzwbVar == null ? new zzwb() : zzwb.X1(zzwbVar);
    }
}
