package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.internal.p;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class nk implements bi {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f6013f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private final zzxe l = new zzxe(null);
    private final zzxe m = new zzxe(null);
    private String n;

    public final boolean a(String str) {
        p.g(str);
        return this.l.W1().contains(str);
    }

    public final String b() {
        return this.h;
    }

    public final String c() {
        return this.i;
    }

    public final String d() {
        return this.g;
    }

    public final String e() {
        return this.k;
    }

    public final nk f(String str) {
        p.g(str);
        this.f6013f = str;
        return this;
    }

    public final nk g(String str) {
        if (str == null) {
            this.l.W1().add("EMAIL");
        } else {
            this.h = str;
        }
        return this;
    }

    public final nk h(String str) {
        if (str == null) {
            this.l.W1().add("PASSWORD");
        } else {
            this.i = str;
        }
        return this;
    }

    public final nk i(String str) {
        if (str == null) {
            this.l.W1().add("DISPLAY_NAME");
        } else {
            this.g = str;
        }
        return this;
    }

    public final nk j(String str) {
        if (str == null) {
            this.l.W1().add("PHOTO_URL");
        } else {
            this.k = str;
        }
        return this;
    }

    public final nk k(String str) {
        p.g(str);
        this.m.W1().add(str);
        return this;
    }

    public final nk l(String str) {
        p.g(str);
        this.j = str;
        return this;
    }

    public final nk m(String str) {
        this.n = str;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.bi
    public final String zza() throws JSONException {
        byte b2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("returnSecureToken", true);
        if (!this.m.W1().isEmpty()) {
            List<String> listW1 = this.m.W1();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < listW1.size(); i++) {
                jSONArray.put(listW1.get(i));
            }
            jSONObject.put("deleteProvider", jSONArray);
        }
        List<String> listW2 = this.l.W1();
        int size = listW2.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < listW2.size(); i2++) {
            int i3 = 2;
            switch (listW2.get(i2)) {
                case "DISPLAY_NAME":
                    b2 = 1;
                    break;
                case "EMAIL":
                    b2 = 0;
                    break;
                case "PHOTO_URL":
                    b2 = 3;
                    break;
                case "PASSWORD":
                    b2 = 2;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            if (b2 == 0) {
                i3 = 1;
            } else if (b2 != 1) {
                i3 = b2 != 2 ? b2 != 3 ? 0 : 4 : 5;
            }
            iArr[i2] = i3;
        }
        if (size > 0) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i4 = 0; i4 < size; i4++) {
                jSONArray2.put(iArr[i4]);
            }
            jSONObject.put("deleteAttribute", jSONArray2);
        }
        String str = this.f6013f;
        if (str != null) {
            jSONObject.put("idToken", str);
        }
        String str2 = this.h;
        if (str2 != null) {
            jSONObject.put("email", str2);
        }
        String str3 = this.i;
        if (str3 != null) {
            jSONObject.put("password", str3);
        }
        String str4 = this.g;
        if (str4 != null) {
            jSONObject.put("displayName", str4);
        }
        String str5 = this.k;
        if (str5 != null) {
            jSONObject.put("photoUrl", str5);
        }
        String str6 = this.j;
        if (str6 != null) {
            jSONObject.put("oobCode", str6);
        }
        String str7 = this.n;
        if (str7 != null) {
            jSONObject.put("tenantId", str7);
        }
        return jSONObject.toString();
    }
}
