package com.orm;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SugarContext {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SugarContext f11284c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SugarDb f11285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<Object, Long> f11286b = Collections.synchronizedMap(new WeakHashMap());

    private SugarContext(Context context) {
        this.f11285a = new SugarDb(context);
    }

    private void a() {
        SugarDb sugarDb = this.f11285a;
        if (sugarDb != null) {
            sugarDb.a().close();
        }
    }

    public static SugarContext c() {
        SugarContext sugarContext = f11284c;
        Objects.requireNonNull(sugarContext, "SugarContext has not been initialized properly. Call SugarContext.init(Context) in your Application.onCreate() method and SugarContext.terminate() in your Application.onTerminate() method.");
        return sugarContext;
    }

    public static void e(Context context) {
        f11284c = new SugarContext(context);
    }

    public static void f() {
        SugarContext sugarContext = f11284c;
        if (sugarContext == null) {
            return;
        }
        sugarContext.a();
    }

    Map<Object, Long> b() {
        return this.f11286b;
    }

    protected SugarDb d() {
        return this.f11285a;
    }
}
