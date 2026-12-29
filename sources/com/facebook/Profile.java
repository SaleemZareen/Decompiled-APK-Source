package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.internal.x;
import com.facebook.internal.y;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Profile implements Parcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3696f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final Uri k;
    private static final String l = Profile.class.getSimpleName();
    public static final Parcelable.Creator<Profile> CREATOR = new b();

    static class a implements x.c {
        a() {
        }

        @Override // com.facebook.internal.x.c
        public void a(FacebookException facebookException) {
            Log.e(Profile.l, "Got unexpected exception: " + facebookException);
        }

        @Override // com.facebook.internal.x.c
        public void b(JSONObject jSONObject) {
            String strOptString = jSONObject.optString("id");
            if (strOptString == null) {
                return;
            }
            String strOptString2 = jSONObject.optString("link");
            Profile.e(new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null));
        }
    }

    static class b implements Parcelable.Creator<Profile> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Profile createFromParcel(Parcel parcel) {
            return new Profile(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Profile[] newArray(int i) {
            return new Profile[i];
        }
    }

    /* synthetic */ Profile(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static void b() {
        AccessToken accessTokenG = AccessToken.g();
        if (AccessToken.s()) {
            x.x(accessTokenG.q(), new a());
        } else {
            e(null);
        }
    }

    public static Profile c() {
        return p.b().a();
    }

    public static void e(Profile profile) {
        p.b().e(profile);
    }

    public String d() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        Profile profile = (Profile) obj;
        if (this.f3696f.equals(profile.f3696f) && this.g == null) {
            if (profile.g == null) {
                return true;
            }
        } else if (this.g.equals(profile.g) && this.h == null) {
            if (profile.h == null) {
                return true;
            }
        } else if (this.h.equals(profile.h) && this.i == null) {
            if (profile.i == null) {
                return true;
            }
        } else if (this.i.equals(profile.i) && this.j == null) {
            if (profile.j == null) {
                return true;
            }
        } else {
            if (!this.j.equals(profile.j) || this.k != null) {
                return this.k.equals(profile.k);
            }
            if (profile.k == null) {
                return true;
            }
        }
        return false;
    }

    JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.f3696f);
            jSONObject.put("first_name", this.g);
            jSONObject.put("middle_name", this.h);
            jSONObject.put("last_name", this.i);
            jSONObject.put("name", this.j);
            Uri uri = this.k;
            if (uri == null) {
                return jSONObject;
            }
            jSONObject.put("link_uri", uri.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public int hashCode() {
        int iHashCode = 527 + this.f3696f.hashCode();
        String str = this.g;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        String str2 = this.h;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.i;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.j;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        Uri uri = this.k;
        return uri != null ? (iHashCode * 31) + uri.hashCode() : iHashCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3696f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        Uri uri = this.k;
        parcel.writeString(uri == null ? null : uri.toString());
    }

    public Profile(String str, String str2, String str3, String str4, String str5, Uri uri) {
        y.j(str, "id");
        this.f3696f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = str5;
        this.k = uri;
    }

    Profile(JSONObject jSONObject) {
        this.f3696f = jSONObject.optString("id", null);
        this.g = jSONObject.optString("first_name", null);
        this.h = jSONObject.optString("middle_name", null);
        this.i = jSONObject.optString("last_name", null);
        this.j = jSONObject.optString("name", null);
        String strOptString = jSONObject.optString("link_uri", null);
        this.k = strOptString != null ? Uri.parse(strOptString) : null;
    }

    private Profile(Parcel parcel) {
        this.f3696f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        String string = parcel.readString();
        this.k = string == null ? null : Uri.parse(string);
    }
}
