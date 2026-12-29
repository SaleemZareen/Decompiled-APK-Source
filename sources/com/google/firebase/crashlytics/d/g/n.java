package com.google.firebase.crashlytics.d.g;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: CrashlyticsReportDataCapture.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f8193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f8194f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f8196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f8197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.n.d f8198d;

    static {
        HashMap map = new HashMap();
        f8193e = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f8194f = String.format(Locale.US, "Crashlytics Android SDK/%s", "17.3.1");
    }

    public n(Context context, v vVar, a aVar, com.google.firebase.crashlytics.d.n.d dVar) {
        this.f8195a = context;
        this.f8196b = vVar;
        this.f8197c = aVar;
        this.f8198d = dVar;
    }

    private com.google.firebase.crashlytics.d.i.v.a a() {
        com.google.firebase.crashlytics.d.i.v.a aVarB = com.google.firebase.crashlytics.d.i.v.b();
        aVarB.h("17.3.1");
        aVarB.d(this.f8197c.f8123a);
        aVarB.e(this.f8196b.a());
        aVarB.b(this.f8197c.f8127e);
        aVarB.c(this.f8197c.f8128f);
        aVarB.g(4);
        return aVarB;
    }

    private static int d() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f8193e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a e() {
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a abstractC0246aA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.a();
        abstractC0246aA.b(0L);
        abstractC0246aA.d(0L);
        abstractC0246aA.c(this.f8197c.f8126d);
        abstractC0246aA.e(this.f8197c.f8124b);
        return abstractC0246aA.a();
    }

    private com.google.firebase.crashlytics.d.i.w<com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a> f() {
        return com.google.firebase.crashlytics.d.i.w.c(e());
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a g(int i, com.google.firebase.crashlytics.d.n.e eVar, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoJ = g.j(this.f8197c.f8126d, this.f8195a);
        if (runningAppProcessInfoJ != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoJ.importance != 100);
        } else {
            boolValueOf = null;
        }
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a abstractC0244aA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.a();
        abstractC0244aA.b(boolValueOf);
        abstractC0244aA.e(i);
        abstractC0244aA.d(k(eVar, thread, i2, i3, z));
        return abstractC0244aA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c h(int i) {
        d dVarA = d.a(this.f8195a);
        Float fB = dVarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = dVarA.c();
        boolean zP = g.p(this.f8195a);
        long jT = g.t() - g.a(this.f8195a);
        long jB = g.b(Environment.getDataDirectory().getPath());
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a aVarA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.c.a();
        aVarA.b(dValueOf);
        aVarA.c(iC);
        aVarA.f(zP);
        aVarA.e(i);
        aVarA.g(jT);
        aVarA.d(jB);
        return aVarA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c i(com.google.firebase.crashlytics.d.n.e eVar, int i, int i2) {
        return j(eVar, i, i2, 0);
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c j(com.google.firebase.crashlytics.d.n.e eVar, int i, int i2, int i3) {
        String str = eVar.f8553b;
        String str2 = eVar.f8552a;
        StackTraceElement[] stackTraceElementArr = eVar.f8554c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        com.google.firebase.crashlytics.d.n.e eVar2 = eVar.f8555d;
        if (i3 >= i2) {
            com.google.firebase.crashlytics.d.n.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f8555d;
                i4++;
            }
        }
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a abstractC0248aA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.a();
        abstractC0248aA.f(str);
        abstractC0248aA.e(str2);
        abstractC0248aA.c(com.google.firebase.crashlytics.d.i.w.b(m(stackTraceElementArr, i)));
        abstractC0248aA.d(i4);
        if (eVar2 != null && i4 == 0) {
            abstractC0248aA.b(j(eVar2, i, i2, i3 + 1));
        }
        return abstractC0248aA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b k(com.google.firebase.crashlytics.d.n.e eVar, Thread thread, int i, int i2, boolean z) {
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0247b abstractC0247bA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.a();
        abstractC0247bA.e(u(eVar, thread, i, z));
        abstractC0247bA.c(i(eVar, i, i2));
        abstractC0247bA.d(r());
        abstractC0247bA.b(f());
        return abstractC0247bA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b l(StackTraceElement stackTraceElement, com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a abstractC0253a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        abstractC0253a.e(jMax);
        abstractC0253a.f(str);
        abstractC0253a.b(fileName);
        abstractC0253a.d(lineNumber);
        return abstractC0253a.a();
    }

    private com.google.firebase.crashlytics.d.i.w<com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b> m(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a abstractC0253aA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.a();
            abstractC0253aA.c(i);
            arrayList.add(l(stackTraceElement, abstractC0253aA));
        }
        return com.google.firebase.crashlytics.d.i.w.b(arrayList);
    }

    private com.google.firebase.crashlytics.d.i.v.d.a n() {
        com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a abstractC0242aA = com.google.firebase.crashlytics.d.i.v.d.a.a();
        abstractC0242aA.e(this.f8196b.d());
        abstractC0242aA.g(this.f8197c.f8127e);
        abstractC0242aA.d(this.f8197c.f8128f);
        abstractC0242aA.f(this.f8196b.a());
        String strA = this.f8197c.g.a();
        if (strA != null) {
            abstractC0242aA.b("Unity");
            abstractC0242aA.c(strA);
        }
        return abstractC0242aA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d o(String str, long j) {
        com.google.firebase.crashlytics.d.i.v.d.b bVarA = com.google.firebase.crashlytics.d.i.v.d.a();
        bVarA.l(j);
        bVarA.i(str);
        bVarA.g(f8194f);
        bVarA.b(n());
        bVarA.k(q());
        bVarA.d(p());
        bVarA.h(3);
        return bVarA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.c p() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iD = d();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jT = g.t();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zY = g.y(this.f8195a);
        int iM = g.m(this.f8195a);
        String str = Build.MANUFACTURER;
        String str2 = Build.PRODUCT;
        com.google.firebase.crashlytics.d.i.v.d.c.a aVarA = com.google.firebase.crashlytics.d.i.v.d.c.a();
        aVarA.b(iD);
        aVarA.f(Build.MODEL);
        aVarA.c(iAvailableProcessors);
        aVarA.h(jT);
        aVarA.d(blockCount);
        aVarA.i(zY);
        aVarA.j(iM);
        aVarA.e(str);
        aVarA.g(str2);
        return aVarA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.e q() {
        com.google.firebase.crashlytics.d.i.v.d.e.a aVarA = com.google.firebase.crashlytics.d.i.v.d.e.a();
        aVarA.d(3);
        aVarA.e(Build.VERSION.RELEASE);
        aVarA.b(Build.VERSION.CODENAME);
        aVarA.c(g.z(this.f8195a));
        return aVarA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d r() {
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a abstractC0250aA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d.a();
        abstractC0250aA.d("0");
        abstractC0250aA.c("0");
        abstractC0250aA.b(0L);
        return abstractC0250aA.a();
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e s(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return t(thread, stackTraceElementArr, 0);
    }

    private com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e t(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0251a abstractC0251aA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.a();
        abstractC0251aA.d(thread.getName());
        abstractC0251aA.c(i);
        abstractC0251aA.b(com.google.firebase.crashlytics.d.i.w.b(m(stackTraceElementArr, i)));
        return abstractC0251aA.a();
    }

    private com.google.firebase.crashlytics.d.i.w<com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e> u(com.google.firebase.crashlytics.d.n.e eVar, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(t(thread, eVar.f8554c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(s(key, this.f8198d.a(entry.getValue())));
                }
            }
        }
        return com.google.firebase.crashlytics.d.i.w.b(arrayList);
    }

    public com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d b(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.f8195a.getResources().getConfiguration().orientation;
        com.google.firebase.crashlytics.d.n.e eVar = new com.google.firebase.crashlytics.d.n.e(th, this.f8198d);
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b bVarA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a();
        bVarA.f(str);
        bVarA.e(j);
        bVarA.b(g(i3, eVar, thread, i, i2, z));
        bVarA.c(h(i3));
        return bVarA.a();
    }

    public com.google.firebase.crashlytics.d.i.v c(String str, long j) {
        com.google.firebase.crashlytics.d.i.v.a aVarA = a();
        aVarA.i(o(str, j));
        return aVarA.a();
    }
}
