package com.jbs.hk.c.k;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: EncryptionUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static String a(String str) {
        try {
            return com.jbs.hk.c.helper.a.b(d(), str);
        } catch (GeneralSecurityException e2) {
            e2.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    public static HashMap<String, String> b(Map<String, String> map) {
        String strR = new com.google.gson.f().r(map);
        HashMap<String, String> map2 = new HashMap<>();
        try {
            map2.put("u", com.jbs.hk.c.helper.a.d(d(), strR));
        } catch (GeneralSecurityException e2) {
            e2.printStackTrace();
        }
        return map2;
    }

    public static HashMap<String, String> c(Map<String, Object> map) {
        String strR = new com.google.gson.f().r(map);
        HashMap<String, String> map2 = new HashMap<>();
        try {
            map2.put("u", com.jbs.hk.c.helper.a.d(d(), strR));
        } catch (GeneralSecurityException e2) {
            e2.printStackTrace();
        }
        return map2;
    }

    public static String d() {
        return "34BC51A6046A624881701EFD17115CBA";
    }
}
