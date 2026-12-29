package com.facebook.internal.a0.d;

import android.os.Process;
import android.util.Log;
import com.facebook.GraphRequest;
import com.facebook.h;
import com.facebook.internal.a0.c;
import com.facebook.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: CrashHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3782c = a.class.getCanonicalName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f3783d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f3784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3785b = false;

    /* JADX INFO: renamed from: com.facebook.internal.a0.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrashHandler.java */
    static class C0140a implements Comparator<com.facebook.internal.a0.a> {
        C0140a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.facebook.internal.a0.a aVar, com.facebook.internal.a0.a aVar2) {
            return aVar.b(aVar2);
        }
    }

    /* JADX INFO: compiled from: CrashHandler.java */
    static class b implements GraphRequest.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f3786a;

        b(ArrayList arrayList) {
            this.f3786a = arrayList;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(k kVar) {
            try {
                if (kVar.g() == null && kVar.h().getBoolean("success")) {
                    for (int i = 0; this.f3786a.size() > i; i++) {
                        ((com.facebook.internal.a0.a) this.f3786a.get(i)).a();
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    private a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f3784a = uncaughtExceptionHandler;
    }

    public static synchronized void a() {
        if (h.i()) {
            c();
        }
        if (f3783d != null) {
            Log.w(f3782c, "Already enabled!");
            return;
        }
        a aVar = new a(Thread.getDefaultUncaughtExceptionHandler());
        f3783d = aVar;
        Thread.setDefaultUncaughtExceptionHandler(aVar);
    }

    private static void b() {
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Throwable unused) {
        }
    }

    private static void c() {
        File[] fileArrF = c.f();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrF) {
            com.facebook.internal.a0.a aVar = new com.facebook.internal.a0.a(file);
            if (aVar.d()) {
                arrayList.add(aVar);
            }
        }
        Collections.sort(arrayList, new C0140a());
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < arrayList.size() && i < 5; i++) {
            jSONArray.put(arrayList.get(i));
        }
        c.h("crash_reports", jSONArray, new b(arrayList));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (c.e(th)) {
            new com.facebook.internal.a0.a(th, com.facebook.internal.a0.a.b.CrashReport).e();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f3784a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
        if (this.f3785b) {
            b();
        }
    }
}
