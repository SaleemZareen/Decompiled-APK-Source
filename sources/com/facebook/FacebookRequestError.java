package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import java.net.HttpURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class FacebookRequestError implements Parcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f3674f;
    private final int g;
    private final int h;
    private final int i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final Object n;
    private final FacebookException o;
    static final c p = new c(200, 299, null);
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new a();

    static class a implements Parcelable.Creator<FacebookRequestError> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError createFromParcel(Parcel parcel) {
            return new FacebookRequestError(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FacebookRequestError[] newArray(int i) {
            return new FacebookRequestError[i];
        }
    }

    public enum b {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3677b;

        /* synthetic */ c(int i, int i2, a aVar) {
            this(i, i2);
        }

        boolean a(int i) {
            return this.f3676a <= i && i <= this.f3677b;
        }

        private c(int i, int i2) {
            this.f3676a = i;
            this.f3677b = i2;
        }
    }

    /* synthetic */ FacebookRequestError(Parcel parcel, a aVar) {
        this(parcel);
    }

    static FacebookRequestError a(JSONObject jSONObject, Object obj, HttpURLConnection httpURLConnection) {
        int iOptInt;
        String str;
        String str2;
        String strOptString;
        String strOptString2;
        boolean zOptBoolean;
        int iOptInt2;
        try {
            if (jSONObject.has("code")) {
                int i = jSONObject.getInt("code");
                Object objC = x.C(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (objC != null && (objC instanceof JSONObject)) {
                    JSONObject jSONObject2 = (JSONObject) objC;
                    boolean z = false;
                    if (jSONObject2.has("error")) {
                        JSONObject jSONObject3 = (JSONObject) x.C(jSONObject2, "error", null);
                        String strOptString3 = jSONObject3.optString("type", null);
                        String strOptString4 = jSONObject3.optString("message", null);
                        iOptInt2 = jSONObject3.optInt("code", -1);
                        int iOptInt3 = jSONObject3.optInt("error_subcode", -1);
                        strOptString = jSONObject3.optString("error_user_msg", null);
                        strOptString2 = jSONObject3.optString("error_user_title", null);
                        zOptBoolean = jSONObject3.optBoolean("is_transient", false);
                        str = strOptString3;
                        z = true;
                        str2 = strOptString4;
                        iOptInt = iOptInt3;
                    } else if (jSONObject2.has("error_code") || jSONObject2.has("error_msg") || jSONObject2.has("error_reason")) {
                        String strOptString5 = jSONObject2.optString("error_reason", null);
                        String strOptString6 = jSONObject2.optString("error_msg", null);
                        int iOptInt4 = jSONObject2.optInt("error_code", -1);
                        iOptInt = jSONObject2.optInt("error_subcode", -1);
                        str = strOptString5;
                        str2 = strOptString6;
                        strOptString = null;
                        strOptString2 = null;
                        z = true;
                        zOptBoolean = false;
                        iOptInt2 = iOptInt4;
                    } else {
                        str = null;
                        str2 = null;
                        strOptString = null;
                        strOptString2 = null;
                        iOptInt2 = -1;
                        iOptInt = -1;
                        zOptBoolean = false;
                    }
                    if (z) {
                        return new FacebookRequestError(i, iOptInt2, iOptInt, str, str2, strOptString2, strOptString, zOptBoolean, jSONObject2, jSONObject, obj, httpURLConnection, null);
                    }
                }
                if (!p.a(i)) {
                    return new FacebookRequestError(i, -1, -1, null, null, null, null, false, jSONObject.has("body") ? (JSONObject) x.C(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT") : null, jSONObject, obj, httpURLConnection, null);
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    static synchronized com.facebook.internal.g b() {
        com.facebook.internal.l lVarJ = com.facebook.internal.m.j(h.f());
        if (lVarJ == null) {
            return com.facebook.internal.g.c();
        }
        return lVarJ.c();
    }

    public int c() {
        return this.h;
    }

    public String d() {
        String str = this.k;
        return str != null ? str : this.o.getLocalizedMessage();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.j;
    }

    public FacebookException f() {
        return this.o;
    }

    public int g() {
        return this.g;
    }

    public int h() {
        return this.i;
    }

    public String toString() {
        return "{HttpStatus: " + this.g + ", errorCode: " + this.h + ", subErrorCode: " + this.i + ", errorType: " + this.j + ", errorMessage: " + d() + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
    }

    private FacebookRequestError(int i, int i2, int i3, String str, String str2, String str3, String str4, boolean z, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException) {
        boolean z2;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = str;
        this.k = str2;
        this.n = obj;
        this.l = str3;
        this.m = str4;
        if (facebookException != null) {
            this.o = facebookException;
            z2 = true;
        } else {
            this.o = new FacebookServiceException(this, str2);
            z2 = false;
        }
        com.facebook.internal.g gVarB = b();
        b bVarA = z2 ? b.OTHER : gVarB.a(i2, i3, z);
        this.f3674f = bVarA;
        gVarB.e(bVarA);
    }

    FacebookRequestError(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, false, null, null, null, httpURLConnection, exc instanceof FacebookException ? (FacebookException) exc : new FacebookException(exc));
    }

    public FacebookRequestError(int i, String str, String str2) {
        this(-1, i, -1, str, str2, null, null, false, null, null, null, null, null);
    }

    private FacebookRequestError(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), false, null, null, null, null, null);
    }
}
