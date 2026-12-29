package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;

/* JADX INFO: compiled from: ConfigMetadataClient.java */
/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Date f9577d = new Date(-1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Date f9578e = new Date(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f9579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9580b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9581c = new Object();

    /* JADX INFO: compiled from: ConfigMetadataClient.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f9583b;

        a(int i, Date date) {
            this.f9582a = i;
            this.f9583b = date;
        }

        Date a() {
            return this.f9583b;
        }

        int b() {
            return this.f9582a;
        }
    }

    public n(SharedPreferences sharedPreferences) {
        this.f9579a = sharedPreferences;
    }

    a a() {
        a aVar;
        synchronized (this.f9581c) {
            aVar = new a(this.f9579a.getInt("num_failed_fetches", 0), new Date(this.f9579a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public long b() {
        return this.f9579a.getLong("fetch_timeout_in_seconds", 60L);
    }

    public com.google.firebase.remoteconfig.f c() {
        p pVarA;
        synchronized (this.f9580b) {
            long j = this.f9579a.getLong("last_fetch_time_in_millis", -1L);
            int i = this.f9579a.getInt("last_fetch_status", 0);
            com.google.firebase.remoteconfig.g.b bVar = new com.google.firebase.remoteconfig.g.b();
            bVar.d(this.f9579a.getLong("fetch_timeout_in_seconds", 60L));
            bVar.e(this.f9579a.getLong("minimum_fetch_interval_in_seconds", k.j));
            com.google.firebase.remoteconfig.g gVarC = bVar.c();
            p.b bVarB = p.b();
            bVarB.c(i);
            bVarB.d(j);
            bVarB.b(gVarC);
            pVarA = bVarB.a();
        }
        return pVarA;
    }

    String d() {
        return this.f9579a.getString("last_fetch_etag", null);
    }

    Date e() {
        return new Date(this.f9579a.getLong("last_fetch_time_in_millis", -1L));
    }

    public long f() {
        return this.f9579a.getLong("minimum_fetch_interval_in_seconds", k.j);
    }

    void g() {
        h(0, f9578e);
    }

    void h(int i, Date date) {
        synchronized (this.f9581c) {
            this.f9579a.edit().putInt("num_failed_fetches", i).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    void i(String str) {
        synchronized (this.f9580b) {
            this.f9579a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    void j() {
        synchronized (this.f9580b) {
            this.f9579a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    void k(Date date) {
        synchronized (this.f9580b) {
            this.f9579a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    void l() {
        synchronized (this.f9580b) {
            this.f9579a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
