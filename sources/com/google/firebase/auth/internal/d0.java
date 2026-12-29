package com.google.firebase.auth.internal;

import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Map<String, String> f7963a;

    static {
        HashMap map = new HashMap();
        f7963a = map;
        map.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        map.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        map.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        map.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        map.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    public static void a(Intent intent, Status status) {
        com.google.android.gms.common.internal.safeparcel.b.e(status, intent, "com.google.firebase.auth.internal.STATUS");
    }

    public static boolean b(Intent intent) {
        com.google.android.gms.common.internal.p.k(intent);
        return intent.hasExtra("com.google.firebase.auth.internal.STATUS");
    }

    public static Status c(Intent intent) {
        com.google.android.gms.common.internal.p.k(intent);
        com.google.android.gms.common.internal.p.a(b(intent));
        return (Status) com.google.android.gms.common.internal.safeparcel.b.b(intent, "com.google.firebase.auth.internal.STATUS", Status.CREATOR);
    }

    public static Status d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("code");
            String string2 = jSONObject.getString("message");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                Map<String, String> map = f7963a;
                if (map.containsKey(string)) {
                    String str2 = map.get(string);
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(string2).length());
                    sb.append(str2);
                    sb.append(":");
                    sb.append(string2);
                    return g.a(sb.toString());
                }
            }
            String strValueOf = String.valueOf(str);
            return g.a(strValueOf.length() != 0 ? "WEB_INTERNAL_ERROR:".concat(strValueOf) : new String("WEB_INTERNAL_ERROR:"));
        } catch (JSONException e2) {
            String localizedMessage = e2.getLocalizedMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 23 + String.valueOf(localizedMessage).length());
            sb2.append("WEB_INTERNAL_ERROR:");
            sb2.append(str);
            sb2.append("[ ");
            sb2.append(localizedMessage);
            sb2.append(" ]");
            return g.a(sb2.toString());
        }
    }
}
