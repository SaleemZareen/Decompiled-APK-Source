package com.facebook.v.v;

import com.facebook.h;
import com.facebook.internal.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: AddressFilterManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4209a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f4210b = false;

    public static void a() {
        f4209a = true;
        f4210b = k.g("FBSDKFeatureAddressDetectionSample", h.f(), false);
    }

    public static void b(Map<String, String> map) {
        if (!f4209a || map.size() == 0) {
            return;
        }
        try {
            ArrayList<String> arrayList = new ArrayList(map.keySet());
            JSONObject jSONObject = new JSONObject();
            for (String str : arrayList) {
                String str2 = map.get(str);
                if (c(str2)) {
                    map.remove(str);
                    if (!f4210b) {
                        str2 = BuildConfig.FLAVOR;
                    }
                    jSONObject.put(str, str2);
                }
            }
            if (jSONObject.length() != 0) {
                map.put("_onDeviceParams", jSONObject.toString());
            }
        } catch (Exception unused) {
        }
    }

    private static boolean c(String str) {
        float[] fArr = new float[30];
        Arrays.fill(fArr, 0.0f);
        String strQ = com.facebook.v.u.b.q("DATA_DETECTION_ADDRESS", fArr, str);
        return strQ != null && strQ.equals("SHOULD_FILTER");
    }
}
