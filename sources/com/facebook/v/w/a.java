package com.facebook.v.w;

import android.util.Patterns;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FeatureExtractor.java */
/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, String> f4216a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, String> f4217b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, String> f4218c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static JSONObject f4219d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f4220e = false;

    static float[] a(JSONObject jSONObject, String str) {
        if (!f4220e) {
            return null;
        }
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        try {
            String lowerCase = str.toLowerCase();
            JSONObject jSONObject2 = new JSONObject(jSONObject.optJSONObject("view").toString());
            String strOptString = jSONObject.optString("screenname");
            JSONArray jSONArray = new JSONArray();
            j(jSONObject2, jSONArray);
            m(fArr, i(jSONObject2));
            JSONObject jSONObjectB = b(jSONObject2);
            if (jSONObjectB == null) {
                return null;
            }
            m(fArr, h(jSONObjectB, jSONArray, strOptString, jSONObject2.toString(), lowerCase));
        } catch (JSONException unused) {
        }
        return fArr;
    }

    private static JSONObject b(JSONObject jSONObject) {
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectB = b(jSONArrayOptJSONArray.getJSONObject(i));
                if (jSONObjectB != null) {
                    return jSONObjectB;
                }
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    static String c(String str, String str2, String str3) {
        return (str3 + " | " + str2 + ", " + str).toLowerCase();
    }

    static void d(File file) {
        try {
            f4219d = new JSONObject();
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            fileInputStream.close();
            f4219d = new JSONObject(new String(bArr, "UTF-8"));
            HashMap map = new HashMap();
            f4216a = map;
            map.put("ENGLISH", "1");
            f4216a.put("GERMAN", "2");
            f4216a.put("SPANISH", "3");
            f4216a.put("JAPANESE", "4");
            HashMap map2 = new HashMap();
            f4217b = map2;
            map2.put("VIEW_CONTENT", "0");
            f4217b.put("SEARCH", "1");
            f4217b.put("ADD_TO_CART", "2");
            f4217b.put("ADD_TO_WISHLIST", "3");
            f4217b.put("INITIATE_CHECKOUT", "4");
            f4217b.put("ADD_PAYMENT_INFO", "5");
            f4217b.put("PURCHASE", "6");
            f4217b.put("LEAD", "7");
            f4217b.put("COMPLETE_REGISTRATION", "8");
            HashMap map3 = new HashMap();
            f4218c = map3;
            map3.put("BUTTON_TEXT", "1");
            f4218c.put("PAGE_TITLE", "2");
            f4218c.put("RESOLVED_DOCUMENT_LINK", "3");
            f4218c.put("BUTTON_ID", "4");
            f4220e = true;
        } catch (Exception unused) {
        }
    }

    private static boolean e(JSONObject jSONObject) {
        return (jSONObject.optInt("classtypebitmask") & 32) > 0;
    }

    static boolean f() {
        return f4220e;
    }

    private static boolean g(String[] strArr, String[] strArr2) {
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (str2.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static float[] h(JSONObject jSONObject, JSONArray jSONArray, String str, String str2, String str3) {
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        int length = jSONArray.length();
        fArr[3] = length > 1 ? length - 1 : 0;
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (e(jSONArray.getJSONObject(i))) {
                    fArr[9] = fArr[9] + 1.0f;
                }
            } catch (JSONException unused) {
            }
        }
        fArr[13] = -1.0f;
        fArr[14] = -1.0f;
        String str4 = str + '|' + str3;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        n(jSONObject, sb, sb2);
        String string = sb.toString();
        String string2 = sb2.toString();
        fArr[15] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
        fArr[16] = l("ENGLISH", "COMPLETE_REGISTRATION", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[17] = l("ENGLISH", "COMPLETE_REGISTRATION", "BUTTON_ID", string) ? 1.0f : 0.0f;
        fArr[18] = str2.contains("password") ? 1.0f : 0.0f;
        fArr[19] = k("(?i)(confirm.*password)|(password.*(confirmation|confirm)|confirmation)", str2) ? 1.0f : 0.0f;
        fArr[20] = k("(?i)(sign in)|login|signIn", str2) ? 1.0f : 0.0f;
        fArr[21] = k("(?i)(sign.*(up|now)|registration|register|(create|apply).*(profile|account)|open.*account|account.*(open|creation|application)|enroll|join.*now)", str2) ? 1.0f : 0.0f;
        fArr[22] = l("ENGLISH", "PURCHASE", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
        fArr[24] = l("ENGLISH", "PURCHASE", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        fArr[25] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart", string2) ? 1.0f : 0.0f;
        fArr[27] = k("(?i)add to(\\s|\\Z)|update(\\s|\\Z)|cart|shop|buy", str4) ? 1.0f : 0.0f;
        fArr[28] = l("ENGLISH", "LEAD", "BUTTON_TEXT", string2) ? 1.0f : 0.0f;
        fArr[29] = l("ENGLISH", "LEAD", "PAGE_TITLE", str4) ? 1.0f : 0.0f;
        return fArr;
    }

    private static float[] i(JSONObject jSONObject) {
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        String lowerCase = jSONObject.optString("text").toLowerCase();
        String lowerCase2 = jSONObject.optString("hint").toLowerCase();
        String lowerCase3 = jSONObject.optString("classname").toLowerCase();
        int iOptInt = jSONObject.optInt("inputtype", -1);
        String[] strArr = {lowerCase, lowerCase2};
        if (g(new String[]{"$", "amount", "price", "total"}, strArr)) {
            double d2 = fArr[0];
            Double.isNaN(d2);
            fArr[0] = (float) (d2 + 1.0d);
        }
        if (g(new String[]{"password", "pwd"}, strArr)) {
            double d3 = fArr[1];
            Double.isNaN(d3);
            fArr[1] = (float) (d3 + 1.0d);
        }
        if (g(new String[]{"tel", "phone"}, strArr)) {
            double d4 = fArr[2];
            Double.isNaN(d4);
            fArr[2] = (float) (d4 + 1.0d);
        }
        if (g(new String[]{"search"}, strArr)) {
            double d5 = fArr[4];
            Double.isNaN(d5);
            fArr[4] = (float) (d5 + 1.0d);
        }
        if (iOptInt >= 0) {
            double d6 = fArr[5];
            Double.isNaN(d6);
            fArr[5] = (float) (d6 + 1.0d);
        }
        if (iOptInt == 3 || iOptInt == 2) {
            double d7 = fArr[6];
            Double.isNaN(d7);
            fArr[6] = (float) (d7 + 1.0d);
        }
        if (iOptInt == 32 || Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
            double d8 = fArr[7];
            Double.isNaN(d8);
            fArr[7] = (float) (d8 + 1.0d);
        }
        if (lowerCase3.contains("checkbox")) {
            double d9 = fArr[8];
            Double.isNaN(d9);
            fArr[8] = (float) (d9 + 1.0d);
        }
        if (g(new String[]{"complete", "confirm", "done", "submit"}, new String[]{lowerCase})) {
            double d10 = fArr[10];
            Double.isNaN(d10);
            fArr[10] = (float) (d10 + 1.0d);
        }
        if (lowerCase3.contains("radio") && lowerCase3.contains("button")) {
            double d11 = fArr[12];
            Double.isNaN(d11);
            fArr[12] = (float) (d11 + 1.0d);
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                m(fArr, i(jSONArrayOptJSONArray.getJSONObject(i)));
            }
        } catch (JSONException unused) {
        }
        return fArr;
    }

    private static boolean j(JSONObject jSONObject, JSONArray jSONArray) {
        boolean z;
        boolean z2;
        try {
            if (jSONObject.optBoolean("is_interacted")) {
                return true;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
            int i = 0;
            while (true) {
                if (i >= jSONArrayOptJSONArray.length()) {
                    z = false;
                    z2 = false;
                    break;
                }
                if (jSONArrayOptJSONArray.getJSONObject(i).optBoolean("is_interacted")) {
                    z = true;
                    z2 = true;
                    break;
                }
                i++;
            }
            JSONArray jSONArray2 = new JSONArray();
            if (z) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    jSONArray.put(jSONArrayOptJSONArray.getJSONObject(i2));
                }
            } else {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                    if (j(jSONObject2, jSONArray)) {
                        jSONArray2.put(jSONObject2);
                        z2 = true;
                    }
                }
                jSONObject.put("childviews", jSONArray2);
            }
            return z2;
        } catch (JSONException unused) {
            return false;
        }
    }

    private static boolean k(String str, String str2) {
        return Pattern.compile(str).matcher(str2).find();
    }

    private static boolean l(String str, String str2, String str3, String str4) {
        return k(f4219d.optJSONObject("rulesForLanguage").optJSONObject(f4216a.get(str)).optJSONObject("rulesForEvent").optJSONObject(f4217b.get(str2)).optJSONObject("positiveRules").optString(f4218c.get(str3)), str4);
    }

    private static void m(float[] fArr, float[] fArr2) {
        for (int i = 0; i < fArr.length; i++) {
            fArr[i] = fArr[i] + fArr2[i];
        }
    }

    private static void n(JSONObject jSONObject, StringBuilder sb, StringBuilder sb2) {
        String lowerCase = jSONObject.optString("text", BuildConfig.FLAVOR).toLowerCase();
        String lowerCase2 = jSONObject.optString("hint", BuildConfig.FLAVOR).toLowerCase();
        if (!lowerCase.isEmpty()) {
            sb.append(lowerCase);
            sb.append(" ");
        }
        if (!lowerCase2.isEmpty()) {
            sb2.append(lowerCase2);
            sb2.append(" ");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childviews");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            n(jSONObject, sb, sb2);
        }
    }
}
