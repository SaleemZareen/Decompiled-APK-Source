package com.google.android.gms.internal.auth;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f5306c = new a.e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f5307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f5308b;

    static m0 b(Context context, String str, Runnable runnable) {
        m0 m0Var;
        if (k.b()) {
            throw null;
        }
        synchronized (m0.class) {
            m0Var = (m0) f5306c.get(null);
            if (m0Var == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return m0Var;
    }

    static synchronized void c() {
        Map map = f5306c;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            m0 m0Var = (m0) it.next();
            SharedPreferences sharedPreferences = m0Var.f5307a;
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = m0Var.f5308b;
            throw null;
        }
        map.clear();
    }

    @Override // com.google.android.gms.internal.auth.t
    public final Object a(String str) {
        throw null;
    }
}
