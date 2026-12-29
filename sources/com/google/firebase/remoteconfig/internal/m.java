package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONException;

/* JADX INFO: compiled from: ConfigGetParameterHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f9571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final Pattern f9572f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<com.google.android.gms.common.util.d<String, f>> f9573a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f9574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f9575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f9576d;

    static {
        Charset.forName("UTF-8");
        f9571e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f9572f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public m(Executor executor, e eVar, e eVar2) {
        this.f9574b = executor;
        this.f9575c = eVar;
        this.f9576d = eVar2;
    }

    private void b(String str, f fVar) {
        if (fVar == null) {
            return;
        }
        synchronized (this.f9573a) {
            Iterator<com.google.android.gms.common.util.d<String, f>> it = this.f9573a.iterator();
            while (it.hasNext()) {
                this.f9574b.execute(l.a(it.next(), str, fVar));
            }
        }
    }

    private static f d(e eVar) {
        return eVar.d();
    }

    private static Set<String> e(e eVar) {
        HashSet hashSet = new HashSet();
        f fVarD = d(eVar);
        if (fVarD == null) {
            return hashSet;
        }
        Iterator<String> itKeys = fVarD.d().keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    private static String f(e eVar, String str) {
        f fVarD = d(eVar);
        if (fVarD == null) {
            return null;
        }
        try {
            return fVarD.d().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void i(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void a(com.google.android.gms.common.util.d<String, f> dVar) {
        synchronized (this.f9573a) {
            this.f9573a.add(dVar);
        }
    }

    public Map<String, com.google.firebase.remoteconfig.h> c() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(e(this.f9575c));
        hashSet.addAll(e(this.f9576d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, g(str));
        }
        return map;
    }

    public com.google.firebase.remoteconfig.h g(String str) {
        String strF = f(this.f9575c, str);
        if (strF != null) {
            b(str, d(this.f9575c));
            return new q(strF, 2);
        }
        String strF2 = f(this.f9576d, str);
        if (strF2 != null) {
            return new q(strF2, 1);
        }
        i(str, "FirebaseRemoteConfigValue");
        return new q(BuildConfig.FLAVOR, 0);
    }
}
