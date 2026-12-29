package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements com.google.android.gms.common.api.a.d, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
    public static final GoogleSignInOptions p;
    public static final Scope q = new Scope("profile");
    public static final Scope r = new Scope("email");
    public static final Scope s = new Scope("openid");
    public static final Scope t;
    public static final Scope u;
    private static Comparator<Scope> v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4635f;
    private final ArrayList<Scope> g;
    private Account h;
    private boolean i;
    private final boolean j;
    private final boolean k;
    private String l;
    private String m;
    private ArrayList<GoogleSignInOptionsExtensionParcelable> n;
    private String o;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        t = scope;
        u = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.c();
        aVar.d();
        p = aVar.a();
        a aVar2 = new a();
        aVar2.e(scope, new Scope[0]);
        aVar2.a();
        CREATOR = new i();
        v = new g();
    }

    GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, ArrayList<GoogleSignInOptionsExtensionParcelable> arrayList2, String str3) {
        this(i, arrayList, account, z, z2, z3, str, str2, p2(arrayList2), str3);
    }

    public static GoogleSignInOptions e2(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, (ArrayList<Scope>) new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<Integer, GoogleSignInOptionsExtensionParcelable> p2(List<GoogleSignInOptionsExtensionParcelable> list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        for (GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable : list) {
            map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.W1()), googleSignInOptionsExtensionParcelable);
        }
        return map;
    }

    public Account N() {
        return this.h;
    }

    public ArrayList<GoogleSignInOptionsExtensionParcelable> W1() {
        return this.n;
    }

    public String X1() {
        return this.o;
    }

    public ArrayList<Scope> Y1() {
        return new ArrayList<>(this.g);
    }

    public String Z1() {
        return this.l;
    }

    public boolean a2() {
        return this.k;
    }

    public boolean b2() {
        return this.i;
    }

    public boolean c2() {
        return this.j;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.n.size() <= 0 && googleSignInOptions.n.size() <= 0 && this.g.size() == googleSignInOptions.Y1().size() && this.g.containsAll(googleSignInOptions.Y1())) {
                Account account = this.h;
                if (account == null) {
                    if (googleSignInOptions.N() == null) {
                        if (TextUtils.isEmpty(this.l)) {
                            if (TextUtils.isEmpty(googleSignInOptions.Z1())) {
                                if (this.k != googleSignInOptions.a2() && this.i == googleSignInOptions.b2() && this.j == googleSignInOptions.c2() && TextUtils.equals(this.o, googleSignInOptions.X1())) {
                                    return true;
                                }
                            }
                        } else if (!this.l.equals(googleSignInOptions.Z1())) {
                            if (this.k != googleSignInOptions.a2()) {
                            }
                        }
                    }
                } else if (account.equals(googleSignInOptions.N())) {
                    if (TextUtils.isEmpty(this.l)) {
                        if (TextUtils.isEmpty(googleSignInOptions.Z1())) {
                            if (this.k != googleSignInOptions.a2()) {
                            }
                        }
                    } else if (!this.l.equals(googleSignInOptions.Z1())) {
                        if (this.k != googleSignInOptions.a2()) {
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Scope> arrayList2 = this.g;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(arrayList2.get(i).W1());
        }
        Collections.sort(arrayList);
        com.google.android.gms.auth.api.signin.internal.a aVar = new com.google.android.gms.auth.api.signin.internal.a();
        aVar.a(arrayList);
        aVar.a(this.h);
        aVar.a(this.l);
        aVar.c(this.k);
        aVar.c(this.i);
        aVar.c(this.j);
        aVar.a(this.o);
        return aVar.b();
    }

    public final String i2() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.g, v);
            Iterator<Scope> it = this.g.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().W1());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.h;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.i);
            jSONObject.put("forceCodeForRefreshToken", this.k);
            jSONObject.put("serverAuthRequested", this.j);
            if (!TextUtils.isEmpty(this.l)) {
                jSONObject.put("serverClientId", this.l);
            }
            if (!TextUtils.isEmpty(this.m)) {
                jSONObject.put("hostedDomain", this.m);
            }
            return jSONObject.toString();
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4635f);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, Y1(), false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 3, N(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, b2());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, c2());
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 6, a2());
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, Z1(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 8, this.m, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 9, W1(), false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 10, X1(), false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Set<Scope> f4636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4638c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4639d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4640e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Account f4641f;
        private String g;
        private Map<Integer, GoogleSignInOptionsExtensionParcelable> h;
        private String i;

        public a() {
            this.f4636a = new HashSet();
            this.h = new HashMap();
        }

        private final String i(String str) {
            p.g(str);
            String str2 = this.f4640e;
            boolean z = true;
            if (str2 != null && !str2.equals(str)) {
                z = false;
            }
            p.b(z, "two different server client ids provided");
            return str;
        }

        public GoogleSignInOptions a() {
            if (this.f4636a.contains(GoogleSignInOptions.u)) {
                Set<Scope> set = this.f4636a;
                Scope scope = GoogleSignInOptions.t;
                if (set.contains(scope)) {
                    this.f4636a.remove(scope);
                }
            }
            if (this.f4639d && (this.f4641f == null || !this.f4636a.isEmpty())) {
                c();
            }
            return new GoogleSignInOptions(new ArrayList(this.f4636a), this.f4641f, this.f4639d, this.f4637b, this.f4638c, this.f4640e, this.g, this.h, this.i);
        }

        public a b() {
            this.f4636a.add(GoogleSignInOptions.r);
            return this;
        }

        public a c() {
            this.f4636a.add(GoogleSignInOptions.s);
            return this;
        }

        public a d() {
            this.f4636a.add(GoogleSignInOptions.q);
            return this;
        }

        public a e(Scope scope, Scope... scopeArr) {
            this.f4636a.add(scope);
            this.f4636a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public a f(String str) {
            g(str, false);
            return this;
        }

        public a g(String str, boolean z) {
            this.f4637b = true;
            i(str);
            this.f4640e = str;
            this.f4638c = z;
            return this;
        }

        public a h(String str) {
            this.i = str;
            return this;
        }

        public a(GoogleSignInOptions googleSignInOptions) {
            this.f4636a = new HashSet();
            this.h = new HashMap();
            p.k(googleSignInOptions);
            this.f4636a = new HashSet(googleSignInOptions.g);
            this.f4637b = googleSignInOptions.j;
            this.f4638c = googleSignInOptions.k;
            this.f4639d = googleSignInOptions.i;
            this.f4640e = googleSignInOptions.l;
            this.f4641f = googleSignInOptions.h;
            this.g = googleSignInOptions.m;
            this.h = GoogleSignInOptions.p2(googleSignInOptions.n);
            this.i = googleSignInOptions.o;
        }
    }

    private GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map<Integer, GoogleSignInOptionsExtensionParcelable> map, String str3) {
        this.f4635f = i;
        this.g = arrayList;
        this.h = account;
        this.i = z;
        this.j = z2;
        this.k = z3;
        this.l = str;
        this.m = str2;
        this.n = new ArrayList<>(map.values());
        this.o = str3;
    }
}
