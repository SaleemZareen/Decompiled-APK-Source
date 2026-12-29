package com.google.firebase.perf.internal;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GaugeMetadataManager.java */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9457f = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runtime f9458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ActivityManager f9459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ActivityManager.MemoryInfo f9460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f9462e;

    i(Context context) {
        this(Runtime.getRuntime(), context);
    }

    private String a() {
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = this.f9459b.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return this.f9462e.getPackageName();
    }

    public int b() {
        return Build.VERSION.SDK_INT >= 16 ? com.google.firebase.perf.util.i.c(com.google.firebase.perf.util.f.k.a(this.f9460c.totalMem)) : f("/proc/meminfo");
    }

    public int c() {
        return com.google.firebase.perf.util.i.c(com.google.firebase.perf.util.f.k.a(this.f9458a.maxMemory()));
    }

    public int d() {
        return com.google.firebase.perf.util.i.c(com.google.firebase.perf.util.f.i.a(this.f9459b.getMemoryClass()));
    }

    public String e() {
        return this.f9461d;
    }

    int f(String str) {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return 0;
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            } while (!line.startsWith("MemTotal"));
            Matcher matcher = Pattern.compile("\\d+").matcher(line);
            int i = matcher.find() ? Integer.parseInt(matcher.group()) : 0;
            bufferedReader.close();
            return i;
        } catch (IOException e2) {
            f9457f.i("Unable to read '" + str + "' file: " + e2.getMessage());
        } catch (NumberFormatException e3) {
            f9457f.i("Unable to parse '" + str + "' file: " + e3.getMessage());
        }
    }

    i(Runtime runtime, Context context) {
        this.f9458a = runtime;
        this.f9462e = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f9459b = activityManager;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        this.f9460c = memoryInfo;
        activityManager.getMemoryInfo(memoryInfo);
        this.f9461d = a();
    }
}
