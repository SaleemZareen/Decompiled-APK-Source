package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: SchedulerConfig.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b.d.a.a.i.y.a f4595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<b.d.a.a.d, b> f4596b = new HashMap();

        public a a(b.d.a.a.d dVar, b bVar) {
            this.f4596b.put(dVar, bVar);
            return this;
        }

        public g b() {
            Objects.requireNonNull(this.f4595a, "missing required property: clock");
            if (this.f4596b.keySet().size() < b.d.a.a.d.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<b.d.a.a.d, b> map = this.f4596b;
            this.f4596b = new HashMap();
            return g.d(this.f4595a, map);
        }

        public a c(b.d.a.a.i.y.a aVar) {
            this.f4595a = aVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public static abstract class b {

        /* JADX INFO: compiled from: SchedulerConfig.java */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j);

            public abstract a c(Set<c> set);

            public abstract a d(long j);
        }

        public static a a() {
            d.b bVar = new d.b();
            bVar.c(Collections.emptySet());
            return bVar;
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    /* JADX INFO: compiled from: SchedulerConfig.java */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i, long j) {
        int i2 = i - 1;
        double dMax = Math.max(1.0d, Math.log(10000.0d) / Math.log((j > 1 ? j : 2L) * ((long) i2)));
        double dPow = Math.pow(3.0d, i2);
        double d2 = j;
        Double.isNaN(d2);
        return (long) (dPow * d2 * dMax);
    }

    public static a b() {
        return new a();
    }

    static g d(b.d.a.a.i.y.a aVar, Map<b.d.a.a.d, b> map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.c(aVar, map);
    }

    public static g f(b.d.a.a.i.y.a aVar) {
        a aVarB = b();
        b.d.a.a.d dVar = b.d.a.a.d.DEFAULT;
        b.a aVarA = b.a();
        aVarA.b(30000L);
        aVarA.d(86400000L);
        aVarB.a(dVar, aVarA.a());
        b.d.a.a.d dVar2 = b.d.a.a.d.HIGHEST;
        b.a aVarA2 = b.a();
        aVarA2.b(1000L);
        aVarA2.d(86400000L);
        aVarB.a(dVar2, aVarA2.a());
        b.d.a.a.d dVar3 = b.d.a.a.d.VERY_LOW;
        b.a aVarA3 = b.a();
        aVarA3.b(86400000L);
        aVarA3.d(86400000L);
        aVarA3.c(i(c.NETWORK_UNMETERED, c.DEVICE_IDLE));
        aVarB.a(dVar3, aVarA3.a());
        aVarB.c(aVar);
        return aVarB.b();
    }

    private static <T> Set<T> i(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    private void j(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, b.d.a.a.d dVar, long j, int i) {
        builder.setMinimumLatency(g(dVar, j, i));
        j(builder, h().get(dVar).c());
        return builder;
    }

    abstract b.d.a.a.i.y.a e();

    public long g(b.d.a.a.d dVar, long j, int i) {
        long jA = j - e().a();
        b bVar = h().get(dVar);
        return Math.min(Math.max(a(i, bVar.b()), jA), bVar.d());
    }

    abstract Map<b.d.a.a.d, b> h();
}
