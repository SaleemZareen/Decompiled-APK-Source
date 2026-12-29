package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvl extends AbstractSafeParcelable implements ci<zzvl> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6244f;
    private boolean g;
    private String h;
    private boolean i;
    private zzxe j;
    private List<String> k;
    private static final String l = zzvl.class.getSimpleName();
    public static final Parcelable.Creator<zzvl> CREATOR = new mj();

    public zzvl() {
        this.j = new zzxe(null);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6244f, false);
        a.c(parcel, 3, this.g);
        a.t(parcel, 4, this.h, false);
        a.c(parcel, 5, this.i);
        a.s(parcel, 6, this.j, i, false);
        a.v(parcel, 7, this.k, false);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6244f = jSONObject.optString("authUri", null);
            this.g = jSONObject.optBoolean("registered", false);
            this.h = jSONObject.optString("providerId", null);
            this.i = jSONObject.optBoolean("forExistingProvider", false);
            if (jSONObject.has("allProviders")) {
                this.j = new zzxe(1, hl.a(jSONObject.optJSONArray("allProviders")));
            } else {
                this.j = new zzxe(null);
            }
            this.k = hl.a(jSONObject.optJSONArray("signinMethods"));
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, l, str);
        }
    }

    public zzvl(String str, boolean z, String str2, boolean z2, zzxe zzxeVar, List<String> list) {
        zzxe zzxeVarX1;
        this.f6244f = str;
        this.g = z;
        this.h = str2;
        this.i = z2;
        if (zzxeVar == null) {
            zzxeVarX1 = new zzxe(null);
        } else {
            zzxeVarX1 = zzxe.X1(zzxeVar);
        }
        this.j = zzxeVarX1;
        this.k = list;
    }
}
