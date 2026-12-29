package com.facebook.v.t;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: InAppPurchaseEventManager.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, Method> f4179a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<String, Class<?>> f4180b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4181c = com.facebook.h.e().getPackageName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SharedPreferences f4182d = com.facebook.h.e().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final SharedPreferences f4183e = com.facebook.h.e().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    static Object a(Context context, IBinder iBinder) {
        return n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
    }

    static void b() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences = f4182d;
        long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
        if (j == 0) {
            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
        } else if (jCurrentTimeMillis - j > 604800) {
            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
        }
    }

    private static ArrayList<String> c(ArrayList<String> arrayList) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        SharedPreferences.Editor editorEdit = f4183e.edit();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        for (String str : arrayList) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("productId");
                long j = jSONObject.getLong("purchaseTime");
                String string2 = jSONObject.getString("purchaseToken");
                if (jCurrentTimeMillis - (j / 1000) <= 86400 && !f4183e.getString(string, BuildConfig.FLAVOR).equals(string2)) {
                    editorEdit.putString(string, string2);
                    arrayList2.add(str);
                }
            } catch (JSONException unused) {
            }
        }
        editorEdit.apply();
        return arrayList2;
    }

    private static Class<?> d(Context context, String str) {
        HashMap<String, Class<?>> map = f4180b;
        Class<?> clsLoadClass = map.get(str);
        if (clsLoadClass != null) {
            return clsLoadClass;
        }
        try {
            clsLoadClass = context.getClassLoader().loadClass(str);
            map.put(str, clsLoadClass);
            return clsLoadClass;
        } catch (ClassNotFoundException unused) {
            return clsLoadClass;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static Method e(Class<?> cls, String str) {
        HashMap<String, Method> map = f4179a;
        Method declaredMethod = map.get(str);
        if (declaredMethod != null) {
            return declaredMethod;
        }
        Class<?>[] clsArr = null;
        byte b2 = -1;
        try {
            switch (str.hashCode()) {
                case -1801122596:
                    if (str.equals("getPurchases")) {
                        b2 = 3;
                    }
                    break;
                case -1450694211:
                    if (str.equals("isBillingSupported")) {
                        b2 = 2;
                    }
                    break;
                case -1123215065:
                    if (str.equals("asInterface")) {
                        b2 = 0;
                    }
                    break;
                case -594356707:
                    if (str.equals("getPurchaseHistory")) {
                        b2 = 4;
                    }
                    break;
                case -573310373:
                    if (str.equals("getSkuDetails")) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                clsArr = new Class[]{IBinder.class};
            } else if (b2 == 1) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class, Bundle.class};
            } else if (b2 == 2) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class};
            } else if (b2 == 3) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class, String.class};
            } else if (b2 == 4) {
                clsArr = new Class[]{Integer.TYPE, String.class, String.class, String.class, Bundle.class};
            }
            declaredMethod = cls.getDeclaredMethod(str, clsArr);
            map.put(str, declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            return declaredMethod;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    private static ArrayList<String> f(Context context, Object obj, String str) {
        ArrayList<String> stringArrayList;
        ArrayList<String> arrayList = new ArrayList<>();
        if (o(context, obj, str).booleanValue()) {
            String string = null;
            int i = 0;
            boolean z = false;
            do {
                Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, new Object[]{6, f4181c, str, string, new Bundle()});
                if (objN != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    Bundle bundle = (Bundle) objN;
                    if (bundle.getInt("RESPONSE_CODE") != 0 || (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) == null) {
                        string = null;
                    } else {
                        for (String str2 : stringArrayList) {
                            try {
                                if (jCurrentTimeMillis - (new JSONObject(str2).getLong("purchaseTime") / 1000) > 1200) {
                                    z = true;
                                    break;
                                }
                                arrayList.add(str2);
                                i++;
                            } catch (JSONException unused) {
                            }
                        }
                        string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                    }
                } else {
                    string = null;
                }
                if (i >= 30 || string == null) {
                    break;
                }
            } while (!z);
        }
        return arrayList;
    }

    static ArrayList<String> g(Context context, Object obj) {
        Class<?> clsD;
        ArrayList<String> arrayList = new ArrayList<>();
        return (obj == null || (clsD = d(context, "com.android.vending.billing.IInAppBillingService")) == null || e(clsD, "getPurchaseHistory") == null) ? arrayList : c(f(context, obj, "inapp"));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x005a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c A[EDGE_INSN: B:20:0x005c->B:19:0x005c BREAK  A[LOOP:0: B:8:0x0016->B:23:?], SYNTHETIC] */
    private static ArrayList<String> h(Context context, Object obj, String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (obj != null && o(context, obj, str).booleanValue()) {
            String string = null;
            int size = 0;
            do {
                Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj, new Object[]{3, f4181c, str, string});
                if (objN == null) {
                    string = null;
                    if (size < 30) {
                        break;
                        break;
                    }
                } else {
                    Bundle bundle = (Bundle) objN;
                    if (bundle.getInt("RESPONSE_CODE") == 0) {
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        if (stringArrayList == null) {
                            break;
                        }
                        size += stringArrayList.size();
                        arrayList.addAll(stringArrayList);
                        string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                    } else {
                        string = null;
                    }
                    if (size < 30) {
                        break;
                    }
                }
            } while (string != null);
        }
        return arrayList;
    }

    static ArrayList<String> i(Context context, Object obj) {
        return c(h(context, obj, "inapp"));
    }

    static ArrayList<String> j(Context context, Object obj) {
        return c(h(context, obj, "subs"));
    }

    static Map<String, String> k(Context context, ArrayList<String> arrayList, Object obj, boolean z) {
        Map<String, String> mapP = p(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            if (!mapP.containsKey(str)) {
                arrayList2.add(str);
            }
        }
        mapP.putAll(l(context, arrayList2, obj, z));
        return mapP;
    }

    private static Map<String, String> l(Context context, ArrayList<String> arrayList, Object obj, boolean z) {
        HashMap map = new HashMap();
        if (obj != null && !arrayList.isEmpty()) {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Object[] objArr = new Object[4];
            objArr[0] = 3;
            objArr[1] = f4181c;
            objArr[2] = z ? "subs" : "inapp";
            objArr[3] = bundle;
            Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, objArr);
            if (objN != null) {
                Bundle bundle2 = (Bundle) objN;
                if (bundle2.getInt("RESPONSE_CODE") == 0) {
                    ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            map.put(arrayList.get(i), stringArrayList.get(i));
                        }
                    }
                    q(map);
                }
            }
        }
        return map;
    }

    static boolean m(String str) {
        try {
            String strOptString = new JSONObject(str).optString("freeTrialPeriod");
            return (strOptString == null || strOptString.isEmpty()) ? false : true;
        } catch (JSONException unused) {
            return false;
        }
    }

    private static Object n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodE;
        Class<?> clsD = d(context, str);
        if (clsD == null || (methodE = e(clsD, str2)) == null) {
            return null;
        }
        if (obj != null) {
            obj = clsD.cast(obj);
        }
        try {
            return methodE.invoke(obj, objArr);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    private static Boolean o(Context context, Object obj, String str) {
        if (obj == null) {
            return Boolean.FALSE;
        }
        boolean z = false;
        Object objN = n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f4181c, str});
        if (objN != null && ((Integer) objN).intValue() == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private static Map<String, String> p(ArrayList<String> arrayList) {
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        for (String str : arrayList) {
            String string = f4182d.getString(str, null);
            if (string != null) {
                String[] strArrSplit = string.split(";", 2);
                if (jCurrentTimeMillis - Long.parseLong(strArrSplit[0]) < 43200) {
                    map.put(str, strArrSplit[1]);
                }
            }
        }
        return map;
    }

    private static void q(Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences.Editor editorEdit = f4182d.edit();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            editorEdit.putString(entry.getKey(), jCurrentTimeMillis + ";" + entry.getValue());
        }
        editorEdit.apply();
    }
}
