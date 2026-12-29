package com.facebook.internal;

import com.facebook.FacebookRequestError;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import me.zhanghai.android.materialprogressbar.R;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: FacebookRequestErrorClassification.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static g g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, Set<Integer>> f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Set<Integer>> f3802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Set<Integer>> f3803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3806f;

    /* JADX INFO: compiled from: FacebookRequestErrorClassification.java */
    static class a extends HashMap<Integer, Set<Integer>> {
        a() {
            put(2, null);
            put(4, null);
            put(9, null);
            put(17, null);
            put(341, null);
        }
    }

    /* JADX INFO: compiled from: FacebookRequestErrorClassification.java */
    static class b extends HashMap<Integer, Set<Integer>> {
        b() {
            put(Integer.valueOf(R.styleable.AppCompatTheme_textAppearanceListItemSecondary), null);
            put(190, null);
            put(412, null);
        }
    }

    /* JADX INFO: compiled from: FacebookRequestErrorClassification.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3807a;

        static {
            int[] iArr = new int[FacebookRequestError.b.values().length];
            f3807a = iArr;
            try {
                iArr[FacebookRequestError.b.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3807a[FacebookRequestError.b.LOGIN_RECOVERABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3807a[FacebookRequestError.b.TRANSIENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    g(Map<Integer, Set<Integer>> map, Map<Integer, Set<Integer>> map2, Map<Integer, Set<Integer>> map3, String str, String str2, String str3) {
        this.f3801a = map;
        this.f3802b = map2;
        this.f3803c = map3;
        this.f3804d = str;
        this.f3805e = str2;
        this.f3806f = str3;
    }

    public static g b(JSONArray jSONArray) {
        String strOptString;
        if (jSONArray == null) {
            return null;
        }
        Map<Integer, Set<Integer>> mapF = null;
        Map<Integer, Set<Integer>> mapF2 = null;
        Map<Integer, Set<Integer>> mapF3 = null;
        String strOptString2 = null;
        String strOptString3 = null;
        String strOptString4 = null;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null) {
                if (strOptString.equalsIgnoreCase("other")) {
                    strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                    mapF = f(jSONObjectOptJSONObject);
                } else if (strOptString.equalsIgnoreCase("transient")) {
                    strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                    mapF2 = f(jSONObjectOptJSONObject);
                } else if (strOptString.equalsIgnoreCase("login_recoverable")) {
                    strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                    mapF3 = f(jSONObjectOptJSONObject);
                }
            }
        }
        return new g(mapF, mapF2, mapF3, strOptString2, strOptString3, strOptString4);
    }

    public static synchronized g c() {
        if (g == null) {
            g = d();
        }
        return g;
    }

    private static g d() {
        return new g(null, new a(), new b(), null, null, null);
    }

    private static Map<Integer, Set<Integer>> f(JSONObject jSONObject) {
        int iOptInt;
        HashSet hashSet;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray.length() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("code")) != 0) {
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("subcodes");
                if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                        int iOptInt2 = jSONArrayOptJSONArray2.optInt(i2);
                        if (iOptInt2 != 0) {
                            hashSet.add(Integer.valueOf(iOptInt2));
                        }
                    }
                }
                map.put(Integer.valueOf(iOptInt), hashSet);
            }
        }
        return map;
    }

    public FacebookRequestError.b a(int i, int i2, boolean z) {
        Set<Integer> set;
        Set<Integer> set2;
        Set<Integer> set3;
        if (z) {
            return FacebookRequestError.b.TRANSIENT;
        }
        Map<Integer, Set<Integer>> map = this.f3801a;
        if (map != null && map.containsKey(Integer.valueOf(i)) && ((set3 = this.f3801a.get(Integer.valueOf(i))) == null || set3.contains(Integer.valueOf(i2)))) {
            return FacebookRequestError.b.OTHER;
        }
        Map<Integer, Set<Integer>> map2 = this.f3803c;
        if (map2 != null && map2.containsKey(Integer.valueOf(i)) && ((set2 = this.f3803c.get(Integer.valueOf(i))) == null || set2.contains(Integer.valueOf(i2)))) {
            return FacebookRequestError.b.LOGIN_RECOVERABLE;
        }
        Map<Integer, Set<Integer>> map3 = this.f3802b;
        return (map3 != null && map3.containsKey(Integer.valueOf(i)) && ((set = this.f3802b.get(Integer.valueOf(i))) == null || set.contains(Integer.valueOf(i2)))) ? FacebookRequestError.b.TRANSIENT : FacebookRequestError.b.OTHER;
    }

    public String e(FacebookRequestError.b bVar) {
        int i = c.f3807a[bVar.ordinal()];
        if (i == 1) {
            return this.f3804d;
        }
        if (i == 2) {
            return this.f3806f;
        }
        if (i != 3) {
            return null;
        }
        return this.f3805e;
    }
}
