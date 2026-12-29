package com.jbs.hk.c.helper;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.HashMap;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: PrefManager.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f11048e = "has_registered";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f11049f = "passcode";
    private static String g = "is_pin_set";
    private static String h = "is_auto_backup";
    public static String i = "user_image";
    private static String j = "user_currecny";
    private static String k = "user_flag";
    private static String l = "user_country";
    private static String m = "user_country_flag";
    private static String n = "format_limit";
    private static String o = "travel_mode_";
    private static String p = "last_synced_cloud";
    private static String q = "in_app";
    private static String r = "is_reminder";
    private static String s = "is_notification_on";
    private static String t = "location_address";
    private static String u = "user_gender";
    private static String v = "describe";
    private static String w = "red_dot";
    private static String x = "start_month_budget";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    SharedPreferences f11050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    SharedPreferences.Editor f11051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Context f11052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f11053d = 0;

    public i(Context context) {
        this.f11052c = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("AndroidHive", 0);
        this.f11050a = sharedPreferences;
        this.f11051b = sharedPreferences.edit();
    }

    public String A() {
        return this.f11050a.getString("synced", c.f11017e);
    }

    public void A0(String str) {
        this.f11051b.putString("interval", str);
        this.f11051b.commit();
    }

    public String B() {
        return this.f11050a.getString(p, c.f11017e);
    }

    public void B0(String str) {
        this.f11051b.putString("synced", str);
        this.f11051b.commit();
    }

    public String C() {
        return this.f11050a.getString(t, BuildConfig.FLAVOR);
    }

    public void C0(String str) {
        this.f11051b.putString(p, str);
        this.f11051b.commit();
    }

    public String D() {
        return this.f11050a.getString("mobile", null);
    }

    public void D0(String str) {
        Log.d("prefposition", "inside set location");
        Log.d("prefposition", str);
        this.f11051b.putString(t, str);
        this.f11051b.commit();
    }

    public boolean E() {
        return this.f11050a.getBoolean("onbord_deal", false);
    }

    public void E0(String str) {
        this.f11051b.putString("mobile", str);
        this.f11051b.commit();
    }

    public boolean F() {
        return this.f11050a.getBoolean("onboard_histroy", false);
    }

    public void F0(String str) {
        this.f11051b.putString("notification_data", str);
        this.f11051b.commit();
    }

    public String G() {
        return this.f11050a.getString(f11049f, null);
    }

    public void G0(boolean z) {
        this.f11051b.putBoolean("onbord_deal", z);
        this.f11051b.commit();
    }

    public String H() {
        return this.f11050a.getString("refresh_token", null);
    }

    public void H0(boolean z) {
        this.f11051b.putBoolean("onboard_histroy", z);
        this.f11051b.commit();
    }

    public Boolean I() {
        return Boolean.valueOf(this.f11050a.getBoolean("is_restore_skipped", false));
    }

    public void I0(String str) {
        this.f11051b.putString(f11049f, str);
        this.f11051b.commit();
    }

    public Boolean J() {
        return Boolean.valueOf(this.f11050a.getBoolean("is_restore_inprogress", false));
    }

    public void J0(Boolean bool) {
        this.f11051b.putBoolean(w, bool.booleanValue());
        this.f11051b.commit();
    }

    public boolean K() {
        return this.f11050a.getBoolean("spot_light", false);
    }

    public void K0(String str) {
        this.f11051b.putString("refresh_token", str);
        this.f11051b.commit();
    }

    public Integer L() {
        return Integer.valueOf(this.f11050a.getInt(x, 0));
    }

    public void L0(Boolean bool) {
        this.f11051b.putBoolean("is_restore_skipped", bool.booleanValue());
        this.f11051b.commit();
    }

    public String M() {
        return this.f11050a.getString(o, null);
    }

    public void M0(Boolean bool) {
        this.f11051b.putBoolean("is_restore_inprogress", bool.booleanValue());
        this.f11051b.commit();
    }

    public String N() {
        return this.f11050a.getString(l, "PK");
    }

    public void N0(Boolean bool) {
        this.f11051b.putBoolean("spot_light", bool.booleanValue());
        this.f11051b.commit();
    }

    public String O() {
        return this.f11050a.getString(m, null);
    }

    public void O0(int i2) {
        this.f11051b.putInt(x, i2);
        this.f11051b.commit();
    }

    public String P() {
        return this.f11050a.getString(j, "PKR");
    }

    public void P0(String str) {
        if (str != null) {
            Log.d("PrefTravel", str);
            this.f11051b.putString(o, str);
            this.f11051b.commit();
        } else {
            Log.d("PrefTravel", this.f11050a.getString(o, null));
            Log.d("PrefTravel", "empty");
            this.f11051b.putString(o, this.f11050a.getString(o, null));
            this.f11051b.commit();
        }
    }

    public HashMap<String, String> Q() {
        HashMap<String, String> map = new HashMap<>();
        map.put("name", this.f11050a.getString("name", " "));
        map.put("email", this.f11050a.getString("email", null));
        map.put("mobile", this.f11050a.getString("mobile", null));
        map.put("image", this.f11050a.getString("image", null));
        map.put("gender", this.f11050a.getString(u, " "));
        map.put("id", this.f11050a.getString("id", null));
        map.put("branch_id", this.f11050a.getString("company_id", " "));
        map.put("company_id", this.f11050a.getString("branch_id", null));
        return map;
    }

    public void Q0(String str, String str2) {
        if (str != null || !str2.equals("FromTravelMode")) {
            Log.d("PrefTravel", "not empty");
            return;
        }
        Log.d("PrefTravel", "empty");
        this.f11051b.putString(o, str);
        this.f11051b.commit();
    }

    public String R() {
        return this.f11050a.getString(u, BuildConfig.FLAVOR);
    }

    public void R0(String str) {
        this.f11051b.putString(l, str);
        this.f11051b.commit();
    }

    public String S() {
        return this.f11050a.getString("user_interest", null);
    }

    public void S0(String str) {
        this.f11051b.putString(m, str);
        this.f11051b.commit();
    }

    public String T() {
        return this.f11050a.getString(i, null);
    }

    public void T0(String str) {
        this.f11051b.putString(j, str);
        this.f11051b.commit();
    }

    public int U() {
        return this.f11050a.getInt("workflow_current_count", 0);
    }

    public void U0(String str) {
        this.f11051b.putString(u, str);
        this.f11051b.commit();
    }

    public int V() {
        return this.f11050a.getInt("workflow_current_index", 0);
    }

    public void V0(String str) {
        this.f11051b.putString("user_interest", str);
        this.f11051b.commit();
    }

    public String W() {
        return this.f11050a.getString("workflow_current_name", com.jbs.hk.c.app.a.e0[0]);
    }

    public void W0(String str) {
        this.f11051b.putString(i, str);
        this.f11051b.commit();
    }

    public int X() {
        return this.f11050a.getInt("workflow_total_count", 0);
    }

    public void X0(boolean z) {
        this.f11051b.putBoolean("walkthrough", z);
        this.f11051b.commit();
    }

    public int Y() {
        return this.f11050a.getInt("workflow_total_record", 0);
    }

    public void Y0(int i2) {
        this.f11051b.putInt("workflow_current_count", i2);
        this.f11051b.commit();
    }

    public boolean Z() {
        return this.f11050a.getBoolean("isLoggedIn", false);
    }

    public void Z0(int i2) {
        this.f11051b.putInt("workflow_current_index", i2);
        this.f11051b.commit();
    }

    public void a() {
        this.f11051b.clear();
        this.f11051b.commit();
    }

    public void a0(Context context, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        SharedPreferences sharedPreferences = this.f11052c.getSharedPreferences("AndroidHive", this.f11053d);
        this.f11050a = sharedPreferences;
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public void a1(String str) {
        this.f11051b.putString("workflow_current_name", str);
        this.f11051b.commit();
    }

    public void b(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f11051b.putString("name", str);
        this.f11051b.putString("email", str2);
        this.f11051b.putString("mobile", str3);
        this.f11051b.putString("id", str4);
        this.f11051b.putString("company_id", str5);
        this.f11051b.putString("branch_id", str6);
        this.f11051b.putBoolean("isLoggedIn", true);
        this.f11051b.putBoolean("is_updated", true);
        this.f11051b.commit();
    }

    public void b0() {
        this.f11051b.remove(t);
        this.f11051b.commit();
    }

    public void b1(int i2) {
        this.f11051b.putInt("workflow_total_count", i2);
        this.f11051b.commit();
    }

    public String c(String str) {
        return this.f11050a.getString(str, BuildConfig.FLAVOR);
    }

    public void c0(String str, String str2) {
        this.f11051b.putString(str, str2);
        this.f11051b.commit();
    }

    public void c1(int i2) {
        this.f11051b.putInt("workflow_total_record", i2);
        this.f11051b.commit();
    }

    public String d() {
        return this.f11050a.getString("all_time", "income");
    }

    public void d0(String str) {
        this.f11051b.putString("all_time", str);
        this.f11051b.commit();
    }

    public void d1(Context context, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        SharedPreferences sharedPreferences = this.f11052c.getSharedPreferences("AndroidHive", this.f11053d);
        this.f11050a = sharedPreferences;
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public Boolean e() {
        return Boolean.valueOf(this.f11050a.getBoolean("is_backup_in_progress", false));
    }

    public void e0(Boolean bool) {
        this.f11051b.putBoolean("is_backup_in_progress", bool.booleanValue());
        this.f11051b.commit();
    }

    public void e1(String str, String str2, String str3, String str4) {
        this.f11051b.putString("name", str);
        this.f11051b.putString("image", str2);
        this.f11051b.putString("email", str3);
        this.f11051b.putString(u, str4);
        this.f11051b.commit();
    }

    public Boolean f() {
        return Boolean.valueOf(this.f11050a.getBoolean("has_backup_note_dialog_displayed", false));
    }

    public void f0(Boolean bool) {
        this.f11051b.putBoolean("has_backup_note_dialog_displayed", bool.booleanValue());
        this.f11051b.commit();
    }

    public String g() {
        return this.f11050a.getString("delete_account_status", "false");
    }

    public void g0(boolean z) {
        this.f11051b.putString("delete_account_status", Boolean.toString(z));
        this.f11051b.commit();
    }

    public String h(String str) {
        return this.f11050a.getString(str, "true");
    }

    public void h0(String str, boolean z) {
        this.f11051b.putString(str, Boolean.toString(z));
        this.f11051b.commit();
    }

    public String i() {
        return this.f11050a.getString(k, null);
    }

    public void i0(String str) {
        this.f11051b.putString(k, str);
        this.f11051b.commit();
    }

    public int j() {
        return this.f11050a.getInt("current_backup_popup_state", 0);
    }

    public void j0(int i2) {
        this.f11051b.putInt("current_backup_popup_state", i2);
        this.f11051b.commit();
    }

    public String k() {
        return this.f11050a.getString(v, null);
    }

    public void k0(String str) {
        this.f11051b.putString(v, str);
        this.f11051b.commit();
    }

    public String l() {
        return this.f11050a.getString("device_id", BuildConfig.FLAVOR);
    }

    public void l0(String str) {
        this.f11051b.putString("device_id", str);
        this.f11051b.commit();
    }

    public String m() {
        return this.f11050a.getString("dob", BuildConfig.FLAVOR);
    }

    public void m0(String str) {
        this.f11051b.putString("dob", str);
        this.f11051b.commit();
    }

    public Integer n() {
        return Integer.valueOf(this.f11050a.getInt(n, 0));
    }

    public void n0(int i2) {
        this.f11051b.putInt(n, i2);
        this.f11051b.commit();
    }

    public Boolean o() {
        return Boolean.valueOf(this.f11050a.getBoolean("has_backup_restored", false));
    }

    public void o0(Boolean bool) {
        this.f11051b.putBoolean("has_backup_restored", bool.booleanValue());
        this.f11051b.commit();
    }

    public Boolean p() {
        return Boolean.valueOf(this.f11050a.getBoolean("has_backup_to_restore", false));
    }

    public void p0(Boolean bool) {
        this.f11051b.putBoolean("has_backup_to_restore", bool.booleanValue());
        this.f11051b.commit();
    }

    public Boolean q() {
        return Boolean.valueOf(this.f11050a.getBoolean("entered_to_mainactivity", false));
    }

    public void q0(Boolean bool) {
        this.f11051b.putBoolean("entered_to_mainactivity", bool.booleanValue());
        this.f11051b.commit();
    }

    public Boolean r() {
        return Boolean.valueOf(this.f11050a.getBoolean(f11048e, false));
    }

    public void r0(Boolean bool) {
        this.f11051b.putBoolean(f11048e, bool.booleanValue());
        this.f11051b.commit();
    }

    public String s() {
        return this.f11050a.getString(q, null);
    }

    public void s0(String str) {
        this.f11051b.putString(q, str);
        this.f11051b.commit();
    }

    public Boolean t() {
        return Boolean.valueOf(this.f11050a.getBoolean(h, false));
    }

    public void t0(Boolean bool) {
        this.f11051b.putBoolean(h, bool.booleanValue());
        this.f11051b.commit();
    }

    public Boolean u() {
        return Boolean.valueOf(this.f11050a.getBoolean(s, false));
    }

    public void u0(boolean z) {
        this.f11051b.putBoolean("is_auto_backup_created", z);
        this.f11051b.commit();
    }

    public Boolean v() {
        return Boolean.valueOf(this.f11050a.getBoolean(g, false));
    }

    public void v0(Boolean bool) {
        this.f11051b.putBoolean(s, bool.booleanValue());
        this.f11051b.commit();
    }

    public boolean w() {
        return this.f11050a.getBoolean("is_registered", false);
    }

    public void w0(Boolean bool) {
        this.f11051b.putBoolean(g, bool.booleanValue());
        this.f11051b.commit();
    }

    public Boolean x() {
        return Boolean.valueOf(this.f11050a.getBoolean("is_updated", false));
    }

    public void x0(boolean z) {
        this.f11051b.putBoolean("is_registered", z);
        this.f11051b.commit();
    }

    public String y() {
        return this.f11050a.getString("id", null);
    }

    public void y0(String str) {
        this.f11051b.putString(r, str);
        this.f11051b.commit();
    }

    public String z() {
        return this.f11050a.getString("interval", "MONTHLY");
    }

    public void z0(Boolean bool) {
        this.f11051b.putBoolean("is_updated", bool.booleanValue());
        this.f11051b.commit();
    }
}
