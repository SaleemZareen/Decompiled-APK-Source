package com.facebook.internal;

import android.net.Uri;
import java.util.EnumSet;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: FetchedAppSettings.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnumSet<w> f3824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3825f;
    private g g;
    private boolean h;
    private boolean i;
    private String j;
    private JSONArray k;
    private String l;
    private String m;
    private String n;

    /* JADX INFO: compiled from: FetchedAppSettings.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3827b;

        private a(String str, String str2, Uri uri, int[] iArr) {
            this.f3826a = str;
            this.f3827b = str2;
        }

        public static a c(JSONObject jSONObject) {
            String strOptString = jSONObject.optString("name");
            if (x.O(strOptString)) {
                return null;
            }
            String[] strArrSplit = strOptString.split("\\|");
            if (strArrSplit.length != 2) {
                return null;
            }
            String str = strArrSplit[0];
            String str2 = strArrSplit[1];
            if (x.O(str) || x.O(str2)) {
                return null;
            }
            String strOptString2 = jSONObject.optString("url");
            return new a(str, str2, x.O(strOptString2) ? null : Uri.parse(strOptString2), d(jSONObject.optJSONArray("versions")));
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        private static int[] d(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            int length = jSONArray.length();
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                int i2 = -1;
                int iOptInt = jSONArray.optInt(i, -1);
                if (iOptInt == -1) {
                    String strOptString = jSONArray.optString(i);
                    if (x.O(strOptString)) {
                        i2 = iOptInt;
                    } else {
                        try {
                            i2 = Integer.parseInt(strOptString);
                        } catch (NumberFormatException e2) {
                            x.S("FacebookSDK", e2);
                        }
                    }
                } else {
                    i2 = iOptInt;
                }
                iArr[i] = i2;
            }
            return iArr;
        }

        public String a() {
            return this.f3826a;
        }

        public String b() {
            return this.f3827b;
        }
    }

    public l(boolean z, String str, boolean z2, int i, EnumSet<w> enumSet, Map<String, Map<String, a>> map, boolean z3, g gVar, String str2, String str3, boolean z4, boolean z5, JSONArray jSONArray, String str4, boolean z6, String str5, String str6, String str7) {
        this.f3820a = z;
        this.f3821b = str;
        this.f3822c = z2;
        this.g = gVar;
        this.f3823d = i;
        this.f3825f = z3;
        this.f3824e = enumSet;
        this.h = z4;
        this.i = z5;
        this.k = jSONArray;
        this.j = str4;
        this.l = str5;
        this.m = str6;
        this.n = str7;
    }

    public boolean a() {
        return this.f3825f;
    }

    public boolean b() {
        return this.i;
    }

    public g c() {
        return this.g;
    }

    public JSONArray d() {
        return this.k;
    }

    public boolean e() {
        return this.h;
    }

    public String f() {
        return this.f3821b;
    }

    public boolean g() {
        return this.f3822c;
    }

    public String h() {
        return this.l;
    }

    public String i() {
        return this.n;
    }

    public String j() {
        return this.j;
    }

    public int k() {
        return this.f3823d;
    }

    public EnumSet<w> l() {
        return this.f3824e;
    }

    public String m() {
        return this.m;
    }

    public boolean n() {
        return this.f3820a;
    }
}
