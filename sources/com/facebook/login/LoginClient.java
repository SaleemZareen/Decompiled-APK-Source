package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.internal.x;
import com.facebook.internal.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class LoginClient implements Parcelable {
    public static final Parcelable.Creator<LoginClient> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    LoginMethodHandler[] f3922f;
    int g;
    Fragment h;
    c i;
    b j;
    boolean k;
    Request l;
    Map<String, String> m;
    Map<String, String> n;
    private e o;

    public static class Request implements Parcelable {
        public static final Parcelable.Creator<Request> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.facebook.login.c f3923f;
        private Set<String> g;
        private final com.facebook.login.a h;
        private final String i;
        private final String j;
        private boolean k;
        private String l;
        private String m;
        private String n;

        static class a implements Parcelable.Creator<Request> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Request createFromParcel(Parcel parcel) {
                return new Request(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Request[] newArray(int i) {
                return new Request[i];
            }
        }

        /* synthetic */ Request(Parcel parcel, a aVar) {
            this(parcel);
        }

        String a() {
            return this.i;
        }

        String b() {
            return this.j;
        }

        String c() {
            return this.m;
        }

        com.facebook.login.a d() {
            return this.h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        String e() {
            return this.n;
        }

        String f() {
            return this.l;
        }

        com.facebook.login.c g() {
            return this.f3923f;
        }

        Set<String> h() {
            return this.g;
        }

        boolean i() {
            Iterator<String> it = this.g.iterator();
            while (it.hasNext()) {
                if (f.g(it.next())) {
                    return true;
                }
            }
            return false;
        }

        boolean j() {
            return this.k;
        }

        void k(Set<String> set) {
            y.i(set, "permissions");
            this.g = set;
        }

        void l(boolean z) {
            this.k = z;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            com.facebook.login.c cVar = this.f3923f;
            parcel.writeString(cVar != null ? cVar.name() : null);
            parcel.writeStringList(new ArrayList(this.g));
            com.facebook.login.a aVar = this.h;
            parcel.writeString(aVar != null ? aVar.name() : null);
            parcel.writeString(this.i);
            parcel.writeString(this.j);
            parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
            parcel.writeString(this.l);
            parcel.writeString(this.m);
            parcel.writeString(this.n);
        }

        Request(com.facebook.login.c cVar, Set<String> set, com.facebook.login.a aVar, String str, String str2, String str3) {
            this.k = false;
            this.f3923f = cVar;
            this.g = set == null ? new HashSet<>() : set;
            this.h = aVar;
            this.m = str;
            this.i = str2;
            this.j = str3;
        }

        private Request(Parcel parcel) {
            this.k = false;
            String string = parcel.readString();
            this.f3923f = string != null ? com.facebook.login.c.valueOf(string) : null;
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.g = new HashSet(arrayList);
            String string2 = parcel.readString();
            this.h = string2 != null ? com.facebook.login.a.valueOf(string2) : null;
            this.i = parcel.readString();
            this.j = parcel.readString();
            this.k = parcel.readByte() != 0;
            this.l = parcel.readString();
            this.m = parcel.readString();
            this.n = parcel.readString();
        }
    }

    public static class Result implements Parcelable {
        public static final Parcelable.Creator<Result> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final b f3924f;
        final AccessToken g;
        final String h;
        final String i;
        final Request j;
        public Map<String, String> k;
        public Map<String, String> l;

        static class a implements Parcelable.Creator<Result> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Result createFromParcel(Parcel parcel) {
                return new Result(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Result[] newArray(int i) {
                return new Result[i];
            }
        }

        enum b {
            SUCCESS("success"),
            CANCEL("cancel"),
            ERROR("error");


            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final String f3925f;

            b(String str) {
                this.f3925f = str;
            }

            String a() {
                return this.f3925f;
            }
        }

        /* synthetic */ Result(Parcel parcel, a aVar) {
            this(parcel);
        }

        static Result a(Request request, String str) {
            return new Result(request, b.CANCEL, null, str, null);
        }

        static Result b(Request request, String str, String str2) {
            return c(request, str, str2, null);
        }

        static Result c(Request request, String str, String str2, String str3) {
            return new Result(request, b.ERROR, null, TextUtils.join(": ", x.c(str, str2)), str3);
        }

        static Result d(Request request, AccessToken accessToken) {
            return new Result(request, b.SUCCESS, accessToken, null, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f3924f.name());
            parcel.writeParcelable(this.g, i);
            parcel.writeString(this.h);
            parcel.writeString(this.i);
            parcel.writeParcelable(this.j, i);
            x.q0(parcel, this.k);
            x.q0(parcel, this.l);
        }

        Result(Request request, b bVar, AccessToken accessToken, String str, String str2) {
            y.i(bVar, "code");
            this.j = request;
            this.g = accessToken;
            this.h = str;
            this.f3924f = bVar;
            this.i = str2;
        }

        private Result(Parcel parcel) {
            this.f3924f = b.valueOf(parcel.readString());
            this.g = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.h = parcel.readString();
            this.i = parcel.readString();
            this.j = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.k = x.d0(parcel);
            this.l = x.d0(parcel);
        }
    }

    static class a implements Parcelable.Creator<LoginClient> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginClient createFromParcel(Parcel parcel) {
            return new LoginClient(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginClient[] newArray(int i) {
            return new LoginClient[i];
        }
    }

    interface b {
        void a();

        void b();
    }

    public interface c {
        void a(Result result);
    }

    public LoginClient(Fragment fragment) {
        this.g = -1;
        this.h = fragment;
    }

    private void a(String str, String str2, boolean z) {
        if (this.m == null) {
            this.m = new HashMap();
        }
        if (this.m.containsKey(str) && z) {
            str2 = this.m.get(str) + "," + str2;
        }
        this.m.put(str, str2);
    }

    private void h() {
        f(Result.b(this.l, "Login attempt failed.", null));
    }

    static String k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    private e o() {
        e eVar = this.o;
        if (eVar == null || !eVar.a().equals(this.l.a())) {
            this.o = new e(i(), this.l.a());
        }
        return this.o;
    }

    public static int p() {
        return com.facebook.internal.d.b.Login.a();
    }

    private void r(String str, Result result, Map<String, String> map) {
        s(str, result.f3924f.a(), result.h, result.i, map);
    }

    private void s(String str, String str2, String str3, String str4, Map<String, String> map) {
        if (this.l == null) {
            o().h("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            o().b(this.l.b(), str, str2, str3, str4, map);
        }
    }

    private void v(Result result) {
        c cVar = this.i;
        if (cVar != null) {
            cVar.a(result);
        }
    }

    void A(Request request) {
        if (n()) {
            return;
        }
        b(request);
    }

    boolean B() {
        LoginMethodHandler loginMethodHandlerJ = j();
        if (loginMethodHandlerJ.i() && !d()) {
            a("no_internet_permission", "1", false);
            return false;
        }
        boolean zM = loginMethodHandlerJ.m(this.l);
        if (zM) {
            o().d(this.l.b(), loginMethodHandlerJ.f());
        } else {
            o().c(this.l.b(), loginMethodHandlerJ.f());
            a("not_tried", loginMethodHandlerJ.f(), true);
        }
        return zM;
    }

    void C() {
        int i;
        if (this.g >= 0) {
            s(j().f(), "skipped", null, null, j().f3926f);
        }
        do {
            LoginMethodHandler[] loginMethodHandlerArr = this.f3922f;
            if (loginMethodHandlerArr == null || (i = this.g) >= loginMethodHandlerArr.length - 1) {
                if (this.l != null) {
                    h();
                    return;
                }
                return;
            }
            this.g = i + 1;
        } while (!B());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:7:0x000e, B:9:0x001c, B:11:0x002e, B:10:0x0025), top: B:18:0x000e }] */
    void D(Result result) {
        Result resultB;
        if (result.g == null) {
            throw new FacebookException("Can't validate without a token");
        }
        AccessToken accessTokenG = AccessToken.g();
        AccessToken accessToken = result.g;
        if (accessTokenG == null || accessToken == null) {
            resultB = Result.b(this.l, "User logged in as different Facebook user.", null);
        } else {
            try {
                if (accessTokenG.r().equals(accessToken.r())) {
                    resultB = Result.d(this.l, result.g);
                } else {
                    resultB = Result.b(this.l, "User logged in as different Facebook user.", null);
                }
            } catch (Exception e2) {
                f(Result.b(this.l, "Caught exception", e2.getMessage()));
                return;
            }
        }
        f(resultB);
    }

    void b(Request request) {
        if (request == null) {
            return;
        }
        if (this.l != null) {
            throw new FacebookException("Attempted to authorize while a request is pending.");
        }
        if (!AccessToken.s() || d()) {
            this.l = request;
            this.f3922f = m(request);
            C();
        }
    }

    void c() {
        if (this.g >= 0) {
            j().b();
        }
    }

    boolean d() {
        if (this.k) {
            return true;
        }
        if (e("android.permission.INTERNET") == 0) {
            this.k = true;
            return true;
        }
        androidx.fragment.app.c cVarI = i();
        f(Result.b(this.l, cVarI.getString(com.facebook.common.e.f3738c), cVarI.getString(com.facebook.common.e.f3737b)));
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    int e(String str) {
        return i().checkCallingOrSelfPermission(str);
    }

    void f(Result result) {
        LoginMethodHandler loginMethodHandlerJ = j();
        if (loginMethodHandlerJ != null) {
            r(loginMethodHandlerJ.f(), result, loginMethodHandlerJ.f3926f);
        }
        Map<String, String> map = this.m;
        if (map != null) {
            result.k = map;
        }
        Map<String, String> map2 = this.n;
        if (map2 != null) {
            result.l = map2;
        }
        this.f3922f = null;
        this.g = -1;
        this.l = null;
        this.m = null;
        v(result);
    }

    void g(Result result) {
        if (result.g == null || !AccessToken.s()) {
            f(result);
        } else {
            D(result);
        }
    }

    androidx.fragment.app.c i() {
        return this.h.getActivity();
    }

    LoginMethodHandler j() {
        int i = this.g;
        if (i >= 0) {
            return this.f3922f[i];
        }
        return null;
    }

    public Fragment l() {
        return this.h;
    }

    protected LoginMethodHandler[] m(Request request) {
        ArrayList arrayList = new ArrayList();
        com.facebook.login.c cVarG = request.g();
        if (cVarG.i()) {
            arrayList.add(new GetTokenLoginMethodHandler(this));
        }
        if (cVarG.k()) {
            arrayList.add(new KatanaProxyLoginMethodHandler(this));
        }
        if (cVarG.h()) {
            arrayList.add(new FacebookLiteLoginMethodHandler(this));
        }
        if (cVarG.a()) {
            arrayList.add(new CustomTabLoginMethodHandler(this));
        }
        if (cVarG.m()) {
            arrayList.add(new WebViewLoginMethodHandler(this));
        }
        if (cVarG.g()) {
            arrayList.add(new DeviceAuthMethodHandler(this));
        }
        LoginMethodHandler[] loginMethodHandlerArr = new LoginMethodHandler[arrayList.size()];
        arrayList.toArray(loginMethodHandlerArr);
        return loginMethodHandlerArr;
    }

    boolean n() {
        return this.l != null && this.g >= 0;
    }

    public Request q() {
        return this.l;
    }

    void t() {
        b bVar = this.j;
        if (bVar != null) {
            bVar.a();
        }
    }

    void u() {
        b bVar = this.j;
        if (bVar != null) {
            bVar.b();
        }
    }

    public boolean w(int i, int i2, Intent intent) {
        if (this.l != null) {
            return j().j(i, i2, intent);
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelableArray(this.f3922f, i);
        parcel.writeInt(this.g);
        parcel.writeParcelable(this.l, i);
        x.q0(parcel, this.m);
        x.q0(parcel, this.n);
    }

    void x(b bVar) {
        this.j = bVar;
    }

    void y(Fragment fragment) {
        if (this.h != null) {
            throw new FacebookException("Can't set fragment once it is already set.");
        }
        this.h = fragment;
    }

    void z(c cVar) {
        this.i = cVar;
    }

    public LoginClient(Parcel parcel) {
        this.g = -1;
        Parcelable[] parcelableArray = parcel.readParcelableArray(LoginMethodHandler.class.getClassLoader());
        this.f3922f = new LoginMethodHandler[parcelableArray.length];
        for (int i = 0; i < parcelableArray.length; i++) {
            LoginMethodHandler[] loginMethodHandlerArr = this.f3922f;
            loginMethodHandlerArr[i] = (LoginMethodHandler) parcelableArray[i];
            loginMethodHandlerArr[i].l(this);
        }
        this.g = parcel.readInt();
        this.l = (Request) parcel.readParcelable(Request.class.getClassLoader());
        this.m = x.d0(parcel);
        this.n = x.d0(parcel);
    }
}
