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
public final class zzwr extends AbstractSafeParcelable implements ci<zzwr> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6252f;
    private String g;
    private String h;
    private zzwk i;
    private static final String j = zzwr.class.getSimpleName();
    public static final Parcelable.Creator<zzwr> CREATOR = new kk();

    public zzwr() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = a.a(parcel);
        a.t(parcel, 2, this.f6252f, false);
        a.t(parcel, 3, this.g, false);
        a.t(parcel, 4, this.h, false);
        a.s(parcel, 5, this.i, i, false);
        a.b(parcel, iA);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.ci
    public final /* bridge */ /* synthetic */ ci zza(String str) throws zzpp {
        String str2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6252f = o.a(jSONObject.optString("email"));
            this.g = o.a(jSONObject.optString("newEmail"));
            int iOptInt = jSONObject.optInt("reqType");
            if (iOptInt != 1) {
                switch (iOptInt) {
                    case 4:
                        str2 = "VERIFY_EMAIL";
                        break;
                    case 5:
                        str2 = "RECOVER_EMAIL";
                        break;
                    case 6:
                        str2 = "EMAIL_SIGNIN";
                        break;
                    case 7:
                        str2 = "VERIFY_BEFORE_UPDATE_EMAIL";
                        break;
                    case 8:
                        str2 = "REVERT_SECOND_FACTOR_ADDITION";
                        break;
                    default:
                        str2 = null;
                        break;
                }
            } else {
                str2 = "PASSWORD_RESET";
            }
            this.h = str2;
            if (jSONObject.has("mfaInfo")) {
                this.i = zzwk.Z1(jSONObject.optJSONObject("mfaInfo"));
            }
            return this;
        } catch (NullPointerException | JSONException e2) {
            throw hl.b(e2, j, str);
        }
    }

    zzwr(String str, String str2, String str3, zzwk zzwkVar) {
        this.f6252f = str;
        this.g = str2;
        this.h = str3;
        this.i = zzwkVar;
    }
}
