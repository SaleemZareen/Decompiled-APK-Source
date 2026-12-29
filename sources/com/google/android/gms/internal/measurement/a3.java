package com.google.android.gms.internal.measurement;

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

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class a3 implements e3 {
    private static final Map<Uri, a3> g = new a.e.a();
    public static final String[] h = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f6277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f6278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentObserver f6279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f6280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Map<String, String> f6281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<b3> f6282f;

    private a3(ContentResolver contentResolver, Uri uri) {
        z2 z2Var = new z2(this, null);
        this.f6279c = z2Var;
        this.f6280d = new Object();
        this.f6282f = new ArrayList();
        Objects.requireNonNull(contentResolver);
        Objects.requireNonNull(uri);
        this.f6277a = contentResolver;
        this.f6278b = uri;
        contentResolver.registerContentObserver(uri, false, z2Var);
    }

    public static a3 b(ContentResolver contentResolver, Uri uri) {
        a3 a3Var;
        synchronized (a3.class) {
            Map<Uri, a3> map = g;
            a3Var = map.get(uri);
            if (a3Var == null) {
                try {
                    a3 a3Var2 = new a3(contentResolver, uri);
                    try {
                        map.put(uri, a3Var2);
                    } catch (SecurityException unused) {
                    }
                    a3Var = a3Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return a3Var;
    }

    static synchronized void e() {
        for (a3 a3Var : g.values()) {
            a3Var.f6277a.unregisterContentObserver(a3Var.f6279c);
        }
        g.clear();
    }

    @Override // com.google.android.gms.internal.measurement.e3
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return c().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map<String, String> c() {
        ?? r0;
        Map<String, String> map;
        Map<String, String> map2 = this.f6281e;
        ?? r1 = map2;
        if (map2 == null) {
            synchronized (this.f6280d) {
                Map<String, String> map3 = this.f6281e;
                r0 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) c3.a(new d3(this) { // from class: com.google.android.gms.internal.measurement.y2

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                private final a3 f6509a;

                                {
                                    this.f6509a = this;
                                }

                                @Override // com.google.android.gms.internal.measurement.d3
                                public final Object zza() {
                                    return this.f6509a.f();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            throw th;
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        map = null;
                    }
                    this.f6281e = map;
                    AllowThreadDiskReads = map;
                    r0 = AllowThreadDiskReads;
                }
            }
            r1 = r0;
        }
        return r1 != 0 ? r1 : Collections.emptyMap();
    }

    public final void d() {
        synchronized (this.f6280d) {
            this.f6281e = null;
            u3.c();
        }
        synchronized (this) {
            Iterator<b3> it = this.f6282f.iterator();
            while (it.hasNext()) {
                it.next().zza();
            }
        }
    }

    final /* synthetic */ Map f() {
        Cursor cursorQuery = this.f6277a.query(this.f6278b, h, null, null, null);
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
}
