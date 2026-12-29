package com.google.firebase.perf.e;

import android.os.Build;
import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import com.google.firebase.perf.util.Timer;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CpuGaugeCollector.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final com.google.firebase.perf.g.a g = com.google.firebase.perf.g.a.e();
    private static final long h = TimeUnit.SECONDS.toMicros(1);
    private static c i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduledFuture f9375a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f9377c = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentLinkedQueue<com.google.firebase.perf.i.e> f9380f = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f9376b = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9379e = "/proc/" + Integer.toString(Process.myPid()) + "/stat";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9378d = c();

    private c() {
    }

    private long b(long j) {
        double d2 = j;
        double d3 = this.f9378d;
        Double.isNaN(d2);
        Double.isNaN(d3);
        double d4 = d2 / d3;
        double d5 = h;
        Double.isNaN(d5);
        return Math.round(d4 * d5);
    }

    private long c() {
        if (Build.VERSION.SDK_INT >= 21) {
            return Os.sysconf(OsConstants._SC_CLK_TCK);
        }
        return -1L;
    }

    public static c d() {
        if (i == null) {
            i = new c();
        }
        return i;
    }

    public static boolean e(long j) {
        return j <= 0;
    }

    static /* synthetic */ void f(c cVar, Timer timer) {
        com.google.firebase.perf.i.e eVarL = cVar.l(timer);
        if (eVarL != null) {
            cVar.f9380f.add(eVarL);
        }
    }

    static /* synthetic */ void g(c cVar, Timer timer) {
        com.google.firebase.perf.i.e eVarL = cVar.l(timer);
        if (eVarL != null) {
            cVar.f9380f.add(eVarL);
        }
    }

    private synchronized void h(Timer timer) {
        try {
            this.f9376b.schedule(b.a(this, timer), 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e2) {
            g.i("Unable to collect Cpu Metric: " + e2.getMessage());
        }
    }

    private synchronized void i(long j, Timer timer) {
        try {
            this.f9377c = j;
            try {
                this.f9375a = this.f9376b.scheduleAtFixedRate(a.a(this, timer), 0L, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                g.i("Unable to start collecting Cpu Metrics: " + e2.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private com.google.firebase.perf.i.e l(Timer timer) {
        if (timer == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.f9379e));
            try {
                long jA = timer.a();
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                long j = Long.parseLong(strArrSplit[13]);
                long j2 = Long.parseLong(strArrSplit[15]);
                long j3 = Long.parseLong(strArrSplit[14]);
                long j4 = Long.parseLong(strArrSplit[16]);
                com.google.firebase.perf.i.e.b bVarU = com.google.firebase.perf.i.e.U();
                bVarU.L(jA);
                bVarU.N(b(j3 + j4));
                bVarU.O(b(j + j2));
                com.google.firebase.perf.i.e eVarB = bVarU.b();
                bufferedReader.close();
                return eVarB;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IOException e2) {
            g.i("Unable to read 'proc/[pid]/stat' file: " + e2.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e3) {
            e = e3;
            g.i("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e4) {
            e = e4;
            g.i("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e5) {
            e = e5;
            g.i("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }

    public void a(Timer timer) {
        h(timer);
    }

    public void j(long j, Timer timer) {
        long j2 = this.f9378d;
        if (j2 == -1 || j2 == 0 || e(j)) {
            return;
        }
        if (this.f9375a == null) {
            i(j, timer);
        } else if (this.f9377c != j) {
            k();
            i(j, timer);
        }
    }

    public void k() {
        ScheduledFuture scheduledFuture = this.f9375a;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f9375a = null;
        this.f9377c = -1L;
    }
}
