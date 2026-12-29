package com.facebook.v.s;

import com.facebook.h;
import com.facebook.internal.l;
import com.facebook.internal.m;
import com.facebook.internal.x;
import com.facebook.v.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventDeactivationManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f4152a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<C0157a> f4153b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set<String> f4154c = new HashSet();

    /* JADX INFO: renamed from: com.facebook.v.s.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventDeactivationManager.java */
    static class C0157a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f4155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<String> f4156b;

        C0157a(String str, List<String> list) {
            this.f4155a = str;
            this.f4156b = list;
        }
    }

    public static void a() {
        f4152a = true;
        b();
    }

    private static synchronized void b() {
        try {
            l lVarO = m.o(h.f(), false);
            if (lVarO == null) {
                return;
            }
            String strI = lVarO.i();
            if (!strI.isEmpty()) {
                JSONObject jSONObject = new JSONObject(strI);
                f4153b.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        if (jSONObject2.optBoolean("is_deprecated_event")) {
                            f4154c.add(next);
                        } else {
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                            C0157a c0157a = new C0157a(next, new ArrayList());
                            if (jSONArrayOptJSONArray != null) {
                                c0157a.f4156b = x.k(jSONArrayOptJSONArray);
                            }
                            f4153b.add(c0157a);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void c(Map<String, String> map, String str) {
        if (f4152a) {
            ArrayList<String> arrayList = new ArrayList(map.keySet());
            for (C0157a c0157a : new ArrayList(f4153b)) {
                if (c0157a.f4155a.equals(str)) {
                    for (String str2 : arrayList) {
                        if (c0157a.f4156b.contains(str2)) {
                            map.remove(str2);
                        }
                    }
                }
            }
        }
    }

    public static void d(List<c> list) {
        if (f4152a) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                if (f4154c.contains(it.next().e())) {
                    it.remove();
                }
            }
        }
    }
}
