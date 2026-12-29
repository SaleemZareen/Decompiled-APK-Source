package com.google.android.gms.internal.p000firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.util.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzwo> CREATOR = new ik();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<zzwm> f6251f;

    public zzwo() {
        this.f6251f = new ArrayList();
    }

    public static zzwo X1(zzwo zzwoVar) {
        List<zzwm> list = zzwoVar.f6251f;
        zzwo zzwoVar2 = new zzwo();
        if (list != null) {
            zzwoVar2.f6251f.addAll(list);
        }
        return zzwoVar2;
    }

    public static zzwo Y1(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new zzwo(new ArrayList());
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            arrayList.add(jSONObject == null ? new zzwm() : new zzwm(o.a(jSONObject.optString("federatedId", null)), o.a(jSONObject.optString("displayName", null)), o.a(jSONObject.optString("photoUrl", null)), o.a(jSONObject.optString("providerId", null)), null, o.a(jSONObject.optString("phoneNumber", null)), o.a(jSONObject.optString("email", null))));
        }
        return new zzwo(arrayList);
    }

    public final List<zzwm> W1() {
        return this.f6251f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.x(parcel, 2, this.f6251f, false);
        a.b(parcel, iA);
    }

    zzwo(List<zzwm> list) {
        if (list != null && !list.isEmpty()) {
            this.f6251f = Collections.unmodifiableList(list);
        } else {
            this.f6251f = Collections.emptyList();
        }
    }
}
