package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class v3 implements e3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, v3> f6481c = new a.e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f6482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f6483b;

    static v3 b(Context context, String str) {
        v3 v3Var;
        if (w2.a()) {
            throw null;
        }
        synchronized (v3.class) {
            v3Var = f6481c.get(null);
            if (v3Var == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return v3Var;
    }

    static synchronized void c() {
        Map<String, v3> map = f6481c;
        Iterator<v3> it = map.values().iterator();
        if (it.hasNext()) {
            v3 next = it.next();
            SharedPreferences sharedPreferences = next.f6482a;
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = next.f6483b;
            throw null;
        }
        map.clear();
    }

    @Override // com.google.android.gms.internal.measurement.e3
    public final Object a(String str) {
        throw null;
    }
}
