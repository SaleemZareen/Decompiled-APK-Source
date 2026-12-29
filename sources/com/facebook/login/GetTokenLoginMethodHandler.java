package com.facebook.login;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.FacebookException;
import com.facebook.internal.t;
import com.facebook.internal.x;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class GetTokenLoginMethodHandler extends LoginMethodHandler {
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new c();
    private com.facebook.login.b h;

    class a implements t.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LoginClient.Request f3917a;

        a(LoginClient.Request request) {
            this.f3917a = request;
        }

        @Override // com.facebook.internal.t.b
        public void a(Bundle bundle) {
            GetTokenLoginMethodHandler.this.o(this.f3917a, bundle);
        }
    }

    class b implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bundle f3919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LoginClient.Request f3920b;

        b(Bundle bundle, LoginClient.Request request) {
            this.f3919a = bundle;
            this.f3920b = request;
        }

        @Override // com.facebook.internal.x.c
        public void a(FacebookException facebookException) {
            LoginClient loginClient = GetTokenLoginMethodHandler.this.g;
            loginClient.f(LoginClient.Result.b(loginClient.q(), "Caught exception", facebookException.getMessage()));
        }

        @Override // com.facebook.internal.x.c
        public void b(JSONObject jSONObject) {
            try {
                this.f3919a.putString("com.facebook.platform.extra.USER_ID", jSONObject.getString("id"));
                GetTokenLoginMethodHandler.this.p(this.f3920b, this.f3919a);
            } catch (JSONException e2) {
                LoginClient loginClient = GetTokenLoginMethodHandler.this.g;
                loginClient.f(LoginClient.Result.b(loginClient.q(), "Caught exception", e2.getMessage()));
            }
        }
    }

    static class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler createFromParcel(Parcel parcel) {
            return new GetTokenLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GetTokenLoginMethodHandler[] newArray(int i) {
            return new GetTokenLoginMethodHandler[i];
        }
    }

    GetTokenLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
    }

    @Override // com.facebook.login.LoginMethodHandler
    void b() {
        com.facebook.login.b bVar = this.h;
        if (bVar != null) {
            bVar.b();
            this.h.f(null);
            this.h = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    String f() {
        return "get_token";
    }

    @Override // com.facebook.login.LoginMethodHandler
    boolean m(LoginClient.Request request) {
        com.facebook.login.b bVar = new com.facebook.login.b(this.g.i(), request.a());
        this.h = bVar;
        if (!bVar.g()) {
            return false;
        }
        this.g.t();
        this.h.f(new a(request));
        return true;
    }

    void n(LoginClient.Request request, Bundle bundle) {
        String string = bundle.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && !string.isEmpty()) {
            p(request, bundle);
        } else {
            this.g.t();
            x.x(bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN"), new b(bundle, request));
        }
    }

    void o(LoginClient.Request request, Bundle bundle) {
        com.facebook.login.b bVar = this.h;
        if (bVar != null) {
            bVar.f(null);
        }
        this.h = null;
        this.g.u();
        if (bundle != null) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            Set<String> setH = request.h();
            if (stringArrayList != null && (setH == null || stringArrayList.containsAll(setH))) {
                n(request, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : setH) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.k(hashSet);
        }
        this.g.C();
    }

    void p(LoginClient.Request request, Bundle bundle) {
        this.g.g(LoginClient.Result.d(this.g.q(), LoginMethodHandler.c(bundle, com.facebook.c.FACEBOOK_APPLICATION_SERVICE, request.a())));
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    GetTokenLoginMethodHandler(Parcel parcel) {
        super(parcel);
    }
}
