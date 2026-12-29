package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements t {
    private static final Map g = new a.e.a();
    public static final String[] h = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f5320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f5321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentObserver f5322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f5323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Map f5324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f5325f;

    private o(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        n nVar = new n(this, null);
        this.f5322c = nVar;
        this.f5323d = new Object();
        this.f5325f = new ArrayList();
        Objects.requireNonNull(contentResolver);
        Objects.requireNonNull(uri);
        this.f5320a = contentResolver;
        this.f5321b = uri;
        contentResolver.registerContentObserver(uri, false, nVar);
    }

    public static o b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        o oVar;
        synchronized (o.class) {
            Map map = g;
            oVar = (o) map.get(uri);
            if (oVar == null) {
                try {
                    o oVar2 = new o(contentResolver, uri, runnable);
                    try {
                        map.put(uri, oVar2);
                    } catch (SecurityException unused) {
                    }
                    oVar = oVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return oVar;
    }

    static synchronized void d() {
        for (o oVar : g.values()) {
            oVar.f5320a.unregisterContentObserver(oVar.f5322c);
        }
        g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // com.google.android.gms.internal.auth.t
    public final /* bridge */ /* synthetic */ Object a(String str) {
        ?? r0;
        Map map;
        Map map2 = this.f5324e;
        Map mapEmptyMap = map2;
        if (map2 == null) {
            synchronized (this.f5323d) {
                Map map3 = this.f5324e;
                r0 = map3;
                if (map3 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) r.a(new s() { // from class: com.google.android.gms.internal.auth.m
                                @Override // com.google.android.gms.internal.auth.s
                                public final Object zza() {
                                    return this.f5305a.c();
                                }
                            });
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        map = null;
                    }
                    this.f5324e = map;
                    threadPolicyAllowThreadDiskReads = map;
                    r0 = threadPolicyAllowThreadDiskReads;
                }
            }
            mapEmptyMap = r0;
        }
        if (mapEmptyMap == 0) {
            mapEmptyMap = Collections.emptyMap();
        }
        return (String) mapEmptyMap.get(str);
    }

    final /* synthetic */ Map c() {
        Cursor cursorQuery = this.f5320a.query(this.f5321b, h, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new a.e.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void e() {
        synchronized (this.f5323d) {
            this.f5324e = null;
            l0.d();
        }
        synchronized (this) {
            Iterator it = this.f5325f.iterator();
            while (it.hasNext()) {
                ((p) it.next()).zza();
            }
        }
    }
}
