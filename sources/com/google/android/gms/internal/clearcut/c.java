package com.google.android.gms.internal.clearcut;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final ConcurrentHashMap<Uri, c> h = new ConcurrentHashMap<>();
    private static final String[] i = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f5390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f5391b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Map<String, String> f5394e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f5393d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f5395f = new Object();
    private final List<e> g = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentObserver f5392c = new d(this, null);

    private c(ContentResolver contentResolver, Uri uri) {
        this.f5390a = contentResolver;
        this.f5391b = uri;
    }

    public static c a(ContentResolver contentResolver, Uri uri) {
        ConcurrentHashMap<Uri, c> concurrentHashMap = h;
        c cVar = concurrentHashMap.get(uri);
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(contentResolver, uri);
        c cVarPutIfAbsent = concurrentHashMap.putIfAbsent(uri, cVar2);
        if (cVarPutIfAbsent != null) {
            return cVarPutIfAbsent;
        }
        cVar2.f5390a.registerContentObserver(cVar2.f5391b, false, cVar2.f5392c);
        return cVar2;
    }

    private final Map<String, String> e() {
        try {
            HashMap map = new HashMap();
            Cursor cursorQuery = this.f5390a.query(this.f5391b, i, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        map.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                }
                cursorQuery.close();
            }
            return map;
        } catch (SQLiteException | SecurityException unused) {
            Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        synchronized (this.f5395f) {
            Iterator<e> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }
    }

    public final Map<String, String> c() {
        Map<String, String> mapE = f.h("gms:phenotype:phenotype_flag:debug_disable_caching", false) ? e() : this.f5394e;
        if (mapE == null) {
            synchronized (this.f5393d) {
                mapE = this.f5394e;
                if (mapE == null) {
                    mapE = e();
                    this.f5394e = mapE;
                }
            }
        }
        return mapE != null ? mapE : Collections.emptyMap();
    }

    public final void d() {
        synchronized (this.f5393d) {
            this.f5394e = null;
        }
    }
}
