package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.measurement.internal.l5;
import com.google.android.gms.measurement.internal.m5;
import com.google.android.gms.measurement.internal.o5;
import com.google.android.gms.measurement.internal.x6;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f7912a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f7913b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f7914c = Arrays.asList("auto", "app", "am");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f7915d = Arrays.asList("_r", "_dbg");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<String> f7916e = Arrays.asList((String[]) com.google.android.gms.common.util.b.a(o5.f7009a, o5.f7010b));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<String> f7917f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    public static boolean a(String str) {
        return !f7914c.contains(str);
    }

    public static boolean b(String str, Bundle bundle) {
        if (f7913b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        Iterator<String> it = f7915d.iterator();
        while (it.hasNext()) {
            if (bundle.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(String str) {
        return !f7912a.contains(str);
    }

    public static boolean d(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f7916e.contains(str2)) {
            return false;
        }
        Iterator<String> it = f7917f.iterator();
        while (it.hasNext()) {
            if (str2.matches(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(com.google.firebase.analytics.a.a.c cVar) {
        String str;
        if (cVar == null || (str = cVar.f7899a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = cVar.f7901c;
        if ((obj != null && x6.c(obj) == null) || !a(str) || !d(str, cVar.f7900b)) {
            return false;
        }
        String str2 = cVar.k;
        if (str2 != null && (!b(str2, cVar.l) || !f(str, cVar.k, cVar.l))) {
            return false;
        }
        String str3 = cVar.h;
        if (str3 != null && (!b(str3, cVar.i) || !f(str, cVar.h, cVar.i))) {
            return false;
        }
        String str4 = cVar.f7904f;
        if (str4 != null) {
            return b(str4, cVar.g) && f(str, cVar.f7904f, cVar.g);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    public static boolean f(String str, String str2, Bundle bundle) {
        byte b2;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!a(str) || bundle == null) {
            return false;
        }
        Iterator<String> it = f7915d.iterator();
        while (it.hasNext()) {
            if (bundle.containsKey(it.next())) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("fdl")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("fcm")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (b2 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (b2 != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }

    public static Bundle g(com.google.firebase.analytics.a.a.c cVar) {
        Bundle bundle = new Bundle();
        String str = cVar.f7899a;
        if (str != null) {
            bundle.putString("origin", str);
        }
        String str2 = cVar.f7900b;
        if (str2 != null) {
            bundle.putString("name", str2);
        }
        Object obj = cVar.f7901c;
        if (obj != null) {
            l5.a(bundle, obj);
        }
        String str3 = cVar.f7902d;
        if (str3 != null) {
            bundle.putString("trigger_event_name", str3);
        }
        bundle.putLong("trigger_timeout", cVar.f7903e);
        String str4 = cVar.f7904f;
        if (str4 != null) {
            bundle.putString("timed_out_event_name", str4);
        }
        Bundle bundle2 = cVar.g;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str5 = cVar.h;
        if (str5 != null) {
            bundle.putString("triggered_event_name", str5);
        }
        Bundle bundle3 = cVar.i;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", cVar.j);
        String str6 = cVar.k;
        if (str6 != null) {
            bundle.putString("expired_event_name", str6);
        }
        Bundle bundle4 = cVar.l;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", cVar.m);
        bundle.putBoolean("active", cVar.n);
        bundle.putLong("triggered_timestamp", cVar.o);
        return bundle;
    }

    public static com.google.firebase.analytics.a.a.c h(Bundle bundle) {
        p.k(bundle);
        com.google.firebase.analytics.a.a.c cVar = new com.google.firebase.analytics.a.a.c();
        String str = (String) l5.b(bundle, "origin", String.class, null);
        p.k(str);
        cVar.f7899a = str;
        String str2 = (String) l5.b(bundle, "name", String.class, null);
        p.k(str2);
        cVar.f7900b = str2;
        cVar.f7901c = l5.b(bundle, "value", Object.class, null);
        cVar.f7902d = (String) l5.b(bundle, "trigger_event_name", String.class, null);
        cVar.f7903e = ((Long) l5.b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
        cVar.f7904f = (String) l5.b(bundle, "timed_out_event_name", String.class, null);
        cVar.g = (Bundle) l5.b(bundle, "timed_out_event_params", Bundle.class, null);
        cVar.h = (String) l5.b(bundle, "triggered_event_name", String.class, null);
        cVar.i = (Bundle) l5.b(bundle, "triggered_event_params", Bundle.class, null);
        cVar.j = ((Long) l5.b(bundle, "time_to_live", Long.class, 0L)).longValue();
        cVar.k = (String) l5.b(bundle, "expired_event_name", String.class, null);
        cVar.l = (Bundle) l5.b(bundle, "expired_event_params", Bundle.class, null);
        cVar.n = ((Boolean) l5.b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
        cVar.m = ((Long) l5.b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
        cVar.o = ((Long) l5.b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        return cVar;
    }

    public static String i(String str) {
        String strA = m5.a(str);
        return strA != null ? strA : str;
    }

    public static void j(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }
}
