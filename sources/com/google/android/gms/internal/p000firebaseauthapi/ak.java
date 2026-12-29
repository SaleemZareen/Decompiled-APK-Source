package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import com.google.firebase.auth.ActionCodeSettings;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ak implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5752f;
    private String g;
    private String h;
    private String i;
    private ActionCodeSettings j;
    private String k;

    public ak(int i) {
        this.f5752f = i != 1 ? i != 4 ? i != 6 ? i != 7 ? "REQUEST_TYPE_UNSET_ENUM_VALUE" : "VERIFY_BEFORE_UPDATE_EMAIL" : "EMAIL_SIGNIN" : "VERIFY_EMAIL" : "PASSWORD_RESET";
    }

    private ak(int i, ActionCodeSettings actionCodeSettings, String str, String str2, String str3, String str4) {
        this.f5752f = "VERIFY_BEFORE_UPDATE_EMAIL";
        p.k(actionCodeSettings);
        this.j = actionCodeSettings;
        this.g = null;
        this.h = str2;
        this.i = str3;
        this.k = null;
    }

    public static ak a(ActionCodeSettings actionCodeSettings, String str, String str2) {
        p.g(str);
        p.g(str2);
        p.k(actionCodeSettings);
        return new ak(7, actionCodeSettings, null, str2, str, null);
    }

    public final ak b(String str) {
        p.g(str);
        this.g = str;
        return this;
    }

    public final ak c(String str) {
        p.g(str);
        this.i = str;
        return this;
    }

    public final ak d(ActionCodeSettings actionCodeSettings) {
        p.k(actionCodeSettings);
        this.j = actionCodeSettings;
        return this;
    }

    public final ak e(String str) {
        this.k = str;
        return this;
    }

    public final ActionCodeSettings f() {
        return this.j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        byte b2;
        JSONObject jSONObject = new JSONObject();
        int i = 0;
        switch (this.f5752f) {
            case "PASSWORD_RESET":
                b2 = 0;
                break;
            case "VERIFY_EMAIL":
                b2 = 1;
                break;
            case "VERIFY_BEFORE_UPDATE_EMAIL":
                b2 = 3;
                break;
            case "EMAIL_SIGNIN":
                b2 = 2;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            i = 1;
        } else if (b2 == 1) {
            i = 4;
        } else if (b2 == 2) {
            i = 6;
        } else if (b2 == 3) {
            i = 7;
        }
        jSONObject.put("requestType", i);
        String str = this.g;
        if (str != null) {
            jSONObject.put("email", str);
        }
        String str2 = this.h;
        if (str2 != null) {
            jSONObject.put("newEmail", str2);
        }
        String str3 = this.i;
        if (str3 != null) {
            jSONObject.put("idToken", str3);
        }
        ActionCodeSettings actionCodeSettings = this.j;
        if (actionCodeSettings != null) {
            jSONObject.put("androidInstallApp", actionCodeSettings.X1());
            jSONObject.put("canHandleCodeInApp", this.j.W1());
            if (this.j.b2() != null) {
                jSONObject.put("continueUrl", this.j.b2());
            }
            if (this.j.a2() != null) {
                jSONObject.put("iosBundleId", this.j.a2());
            }
            if (this.j.c2() != null) {
                jSONObject.put("iosAppStoreId", this.j.c2());
            }
            if (this.j.Z1() != null) {
                jSONObject.put("androidPackageName", this.j.Z1());
            }
            if (this.j.Y1() != null) {
                jSONObject.put("androidMinimumVersion", this.j.Y1());
            }
            if (this.j.f2() != null) {
                jSONObject.put("dynamicLinkDomain", this.j.f2());
            }
        }
        String str4 = this.k;
        if (str4 != null) {
            jSONObject.put("tenantId", str4);
        }
        return jSONObject.toString();
    }
}
