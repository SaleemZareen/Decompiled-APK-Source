package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4634f;
    private String g;
    private String h;
    private String i;
    private String j;
    private Uri k;
    private String l;
    private long m;
    private String n;
    List<Scope> o;
    private String p;
    private String q;
    private Set<Scope> r = new HashSet();

    static {
        com.google.android.gms.common.util.i.d();
    }

    GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, List<Scope> list, String str7, String str8) {
        this.f4634f = i;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.j = str4;
        this.k = uri;
        this.l = str5;
        this.m = j;
        this.n = str6;
        this.o = list;
        this.p = str7;
        this.q = str8;
    }

    public static GoogleSignInAccount d2(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l, String str7, Set<Scope> set) {
        long jLongValue = l.longValue();
        p.g(str7);
        p.k(set);
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, jLongValue, str7, new ArrayList(set), str5, str6);
    }

    public static GoogleSignInAccount e2(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        GoogleSignInAccount googleSignInAccountD2 = d2(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountD2.l = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountD2;
    }

    public String A1() {
        return this.j;
    }

    public Account N() {
        String str = this.i;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public String S0() {
        return this.i;
    }

    public String W1() {
        return this.q;
    }

    public String X1() {
        return this.p;
    }

    public String Y1() {
        return this.g;
    }

    public String Z1() {
        return this.h;
    }

    public Uri a2() {
        return this.k;
    }

    public Set<Scope> b2() {
        HashSet hashSet = new HashSet(this.o);
        hashSet.addAll(this.r);
        return hashSet;
    }

    public String c2() {
        return this.l;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.n.equals(this.n) && googleSignInAccount.b2().equals(b2());
    }

    public final String f2() {
        return this.n;
    }

    public final String g2() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (Y1() != null) {
                jSONObject.put("id", Y1());
            }
            if (Z1() != null) {
                jSONObject.put("tokenId", Z1());
            }
            if (S0() != null) {
                jSONObject.put("email", S0());
            }
            if (A1() != null) {
                jSONObject.put("displayName", A1());
            }
            if (X1() != null) {
                jSONObject.put("givenName", X1());
            }
            if (W1() != null) {
                jSONObject.put("familyName", W1());
            }
            Uri uriA2 = a2();
            if (uriA2 != null) {
                jSONObject.put("photoUrl", uriA2.toString());
            }
            if (c2() != null) {
                jSONObject.put("serverAuthCode", c2());
            }
            jSONObject.put("expirationTime", this.m);
            jSONObject.put("obfuscatedIdentifier", this.n);
            JSONArray jSONArray = new JSONArray();
            List<Scope> list = this.o;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: com.google.android.gms.auth.api.signin.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).W1().compareTo(((Scope) obj2).W1());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.W1());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public int hashCode() {
        return ((this.n.hashCode() + 527) * 31) + b2().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4634f);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, Z1(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 4, S0(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 5, A1(), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 6, a2(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, c2(), false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 8, this.m);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 9, this.n, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 10, this.o, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 11, X1(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 12, W1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
