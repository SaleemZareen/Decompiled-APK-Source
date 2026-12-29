package com.facebook.login;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoginLogger.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.facebook.v.m f3934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3936c;

    e(Context context, String str) {
        PackageInfo packageInfo;
        this.f3935b = str;
        this.f3934a = new com.facebook.v.m(context, str);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f3936c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    static Bundle i(String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", BuildConfig.FLAVOR);
        bundle.putString("2_result", BuildConfig.FLAVOR);
        bundle.putString("5_error_message", BuildConfig.FLAVOR);
        bundle.putString("4_error_code", BuildConfig.FLAVOR);
        bundle.putString("6_extras", BuildConfig.FLAVOR);
        return bundle;
    }

    public String a() {
        return this.f3935b;
    }

    public void b(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        Bundle bundleI = i(str);
        if (str3 != null) {
            bundleI.putString("2_result", str3);
        }
        if (str4 != null) {
            bundleI.putString("5_error_message", str4);
        }
        if (str5 != null) {
            bundleI.putString("4_error_code", str5);
        }
        if (map != null && !map.isEmpty()) {
            bundleI.putString("6_extras", new JSONObject(map).toString());
        }
        bundleI.putString("3_method", str2);
        this.f3934a.i("fb_mobile_login_method_complete", bundleI);
    }

    public void c(String str, String str2) {
        Bundle bundleI = i(str);
        bundleI.putString("3_method", str2);
        this.f3934a.i("fb_mobile_login_method_not_tried", bundleI);
    }

    public void d(String str, String str2) {
        Bundle bundleI = i(str);
        bundleI.putString("3_method", str2);
        this.f3934a.i("fb_mobile_login_method_start", bundleI);
    }

    public void e(String str, Map<String, String> map, LoginClient.Result.b bVar, Map<String, String> map2, Exception exc) {
        Bundle bundleI = i(str);
        if (bVar != null) {
            bundleI.putString("2_result", bVar.a());
        }
        if (exc != null && exc.getMessage() != null) {
            bundleI.putString("5_error_message", exc.getMessage());
        }
        JSONObject jSONObject = map.isEmpty() ? null : new JSONObject(map);
        if (map2 != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null) {
            bundleI.putString("6_extras", jSONObject.toString());
        }
        this.f3934a.i("fb_mobile_login_complete", bundleI);
    }

    public void f(LoginClient.Request request) {
        Bundle bundleI = i(request.b());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("login_behavior", request.g().toString());
            jSONObject.put("request_code", LoginClient.p());
            jSONObject.put("permissions", TextUtils.join(",", request.h()));
            jSONObject.put("default_audience", request.d().toString());
            jSONObject.put("isReauthorize", request.j());
            String str = this.f3936c;
            if (str != null) {
                jSONObject.put("facebookVersion", str);
            }
            bundleI.putString("6_extras", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f3934a.j("fb_mobile_login_start", null, bundleI);
    }

    public void g(String str, String str2) {
        h(str, str2, BuildConfig.FLAVOR);
    }

    public void h(String str, String str2, String str3) {
        Bundle bundleI = i(BuildConfig.FLAVOR);
        bundleI.putString("2_result", LoginClient.Result.b.ERROR.a());
        bundleI.putString("5_error_message", str2);
        bundleI.putString("3_method", str3);
        this.f3934a.i(str, bundleI);
    }
}
