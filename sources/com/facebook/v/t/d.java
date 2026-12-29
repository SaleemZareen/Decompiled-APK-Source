package com.facebook.v.t;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.internal.l;
import com.facebook.internal.y;
import com.facebook.v.m;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutomaticAnalyticsLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4168a = "com.facebook.v.t.d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f4169b = new m(com.facebook.h.e());

    /* JADX INFO: compiled from: AutomaticAnalyticsLogger.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        BigDecimal f4170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Currency f4171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Bundle f4172c;

        a(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
            this.f4170a = bigDecimal;
            this.f4171b = currency;
            this.f4172c = bundle;
        }
    }

    private static a a(String str, String str2) {
        return b(str, str2, new HashMap());
    }

    private static a b(String str, String str2, Map<String, String> map) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Bundle bundle = new Bundle(1);
            bundle.putCharSequence("fb_iap_product_id", jSONObject.getString("productId"));
            bundle.putCharSequence("fb_iap_purchase_time", jSONObject.getString("purchaseTime"));
            bundle.putCharSequence("fb_iap_purchase_token", jSONObject.getString("purchaseToken"));
            bundle.putCharSequence("fb_iap_package_name", jSONObject.optString("packageName"));
            bundle.putCharSequence("fb_iap_product_title", jSONObject2.optString("title"));
            bundle.putCharSequence("fb_iap_product_description", jSONObject2.optString("description"));
            String strOptString = jSONObject2.optString("type");
            bundle.putCharSequence("fb_iap_product_type", strOptString);
            if (strOptString.equals("subs")) {
                bundle.putCharSequence("fb_iap_subs_auto_renewing", Boolean.toString(jSONObject.optBoolean("autoRenewing", false)));
                bundle.putCharSequence("fb_iap_subs_period", jSONObject2.optString("subscriptionPeriod"));
                bundle.putCharSequence("fb_free_trial_period", jSONObject2.optString("freeTrialPeriod"));
                String strOptString2 = jSONObject2.optString("introductoryPriceCycles");
                if (!strOptString2.isEmpty()) {
                    bundle.putCharSequence("fb_intro_price_amount_micros", jSONObject2.optString("introductoryPriceAmountMicros"));
                    bundle.putCharSequence("fb_intro_price_cycles", strOptString2);
                }
            }
            for (String str3 : map.keySet()) {
                bundle.putCharSequence(str3, map.get(str3));
            }
            double d2 = jSONObject2.getLong("price_amount_micros");
            Double.isNaN(d2);
            return new a(new BigDecimal(d2 / 1000000.0d), Currency.getInstance(jSONObject2.getString("price_currency_code")), bundle);
        } catch (JSONException e2) {
            Log.e(f4168a, "Error parsing in-app subscription data.", e2);
            return null;
        }
    }

    public static boolean c() {
        l lVarJ = com.facebook.internal.m.j(com.facebook.h.f());
        return lVarJ != null && com.facebook.h.i() && lVarJ.e();
    }

    public static void d() {
        Context contextE = com.facebook.h.e();
        String strF = com.facebook.h.f();
        boolean zI = com.facebook.h.i();
        y.i(contextE, "context");
        if (zI) {
            if (contextE instanceof Application) {
                com.facebook.v.g.a((Application) contextE, strF);
            } else {
                Log.w(f4168a, "Automatic logging of basic events will not happen, because FacebookSdk.getApplicationContext() returns object that is not instance of android.app.Application. Make sure you call FacebookSdk.sdkInitialize() from Application class and pass application context.");
            }
        }
    }

    public static void e(String str, long j) {
        Context contextE = com.facebook.h.e();
        String strF = com.facebook.h.f();
        y.i(contextE, "context");
        l lVarO = com.facebook.internal.m.o(strF, false);
        if (lVarO == null || !lVarO.a() || j <= 0) {
            return;
        }
        m mVar = new m(contextE);
        Bundle bundle = new Bundle(1);
        bundle.putCharSequence("fb_aa_time_spent_view_name", str);
        mVar.e("fb_aa_time_spent_on_view", j, bundle);
    }

    static void f(String str, String str2, boolean z) {
        a aVarA;
        if (c() && (aVarA = a(str, str2)) != null) {
            boolean z2 = false;
            if (z && com.facebook.internal.k.g("app_events_if_auto_log_subs", com.facebook.h.f(), false)) {
                z2 = true;
            }
            if (z2) {
                f4169b.k(h.m(str2) ? "StartTrial" : "Subscribe", aVarA.f4170a, aVarA.f4171b, aVarA.f4172c);
            } else {
                f4169b.l(aVarA.f4170a, aVarA.f4171b, aVarA.f4172c);
            }
        }
    }
}
