package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.internal.x;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
abstract class LoginMethodHandler implements Parcelable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Map<String, String> f3926f;
    protected LoginClient g;

    LoginMethodHandler(LoginClient loginClient) {
        this.g = loginClient;
    }

    static AccessToken c(Bundle bundle, com.facebook.c cVar, String str) {
        Date dateT = x.t(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
        ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
        String string = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        Date dateT2 = x.t(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
        if (x.O(string)) {
            return null;
        }
        return new AccessToken(string, str, bundle.getString("com.facebook.platform.extra.USER_ID"), stringArrayList, null, null, cVar, dateT, new Date(), dateT2, bundle.getString("graph_domain"));
    }

    public static AccessToken d(Collection<String> collection, Bundle bundle, com.facebook.c cVar, String str) throws FacebookException {
        Date dateT = x.t(bundle, "expires_in", new Date());
        String string = bundle.getString("access_token");
        Date dateT2 = x.t(bundle, "data_access_expiration_time", new Date(0L));
        String string2 = bundle.getString("granted_scopes");
        Collection<String> arrayList = !x.O(string2) ? new ArrayList(Arrays.asList(string2.split(","))) : collection;
        String string3 = bundle.getString("denied_scopes");
        ArrayList arrayList2 = !x.O(string3) ? new ArrayList(Arrays.asList(string3.split(","))) : null;
        String string4 = bundle.getString("expired_scopes");
        ArrayList arrayList3 = !x.O(string4) ? new ArrayList(Arrays.asList(string4.split(","))) : null;
        if (x.O(string)) {
            return null;
        }
        return new AccessToken(string, str, g(bundle.getString("signed_request")), arrayList, arrayList2, arrayList3, cVar, dateT, new Date(), dateT2, bundle.getString("graph_domain"));
    }

    static String g(String str) throws FacebookException {
        if (str == null || str.isEmpty()) {
            throw new FacebookException("Authorization response does not contain the signed_request");
        }
        try {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length == 2) {
                return new JSONObject(new String(Base64.decode(strArrSplit[1], 0), "UTF-8")).getString("user_id");
            }
        } catch (UnsupportedEncodingException | JSONException unused) {
        }
        throw new FacebookException("Failed to retrieve user_id from signed_request");
    }

    protected void a(String str, Object obj) {
        if (this.f3926f == null) {
            this.f3926f = new HashMap();
        }
        this.f3926f.put(str, obj == null ? null : obj.toString());
    }

    void b() {
    }

    protected String e(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", str);
            jSONObject.put("3_method", f());
            k(jSONObject);
        } catch (JSONException e2) {
            Log.w("LoginMethodHandler", "Error creating client state json: " + e2.getMessage());
        }
        return jSONObject.toString();
    }

    abstract String f();

    protected void h(String str) {
        String strA = this.g.q().a();
        com.facebook.v.m mVar = new com.facebook.v.m(this.g.i(), strA);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strA);
        mVar.j("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    boolean i() {
        return false;
    }

    boolean j(int i, int i2, Intent intent) {
        return false;
    }

    void k(JSONObject jSONObject) throws JSONException {
    }

    void l(LoginClient loginClient) {
        if (this.g != null) {
            throw new FacebookException("Can't set LoginClient if it is already set.");
        }
        this.g = loginClient;
    }

    abstract boolean m(LoginClient.Request request);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        x.q0(parcel, this.f3926f);
    }

    LoginMethodHandler(Parcel parcel) {
        this.f3926f = x.d0(parcel);
    }
}
