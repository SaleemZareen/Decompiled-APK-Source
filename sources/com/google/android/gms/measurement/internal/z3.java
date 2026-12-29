package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class z3 extends j5 {
    static final Pair<String, Long> C = new Pair<>(BuildConfig.FLAVOR, 0L);
    public final w3 A;
    public final v3 B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f7172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x3 f7173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w3 f7174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w3 f7175f;
    public final w3 g;
    public final w3 h;
    public final w3 i;
    public final w3 j;
    public final w3 k;
    public final y3 l;
    private String m;
    private boolean n;
    private long o;
    public final w3 p;
    public final u3 q;
    public final y3 r;
    public final u3 s;
    public final w3 t;
    public boolean u;
    public final u3 v;
    public final u3 w;
    public final w3 x;
    public final y3 y;
    public final y3 z;

    z3(o4 o4Var) {
        super(o4Var);
        this.f7174e = new w3(this, "last_upload", 0L);
        this.f7175f = new w3(this, "last_upload_attempt", 0L);
        this.g = new w3(this, "backoff", 0L);
        this.h = new w3(this, "last_delete_stale", 0L);
        this.p = new w3(this, "session_timeout", 1800000L);
        this.q = new u3(this, "start_new_session", true);
        this.t = new w3(this, "last_pause_time", 0L);
        this.r = new y3(this, "non_personalized_ads", null);
        this.s = new u3(this, "allow_remote_dynamite", false);
        this.i = new w3(this, "midnight_offset", 0L);
        this.j = new w3(this, "first_open_time", 0L);
        this.k = new w3(this, "app_install_time", 0L);
        this.l = new y3(this, "app_instance_id", null);
        this.v = new u3(this, "app_backgrounded", false);
        this.w = new u3(this, "deep_link_retrieval_complete", false);
        this.x = new w3(this, "deep_link_retrieval_attempts", 0L);
        this.y = new y3(this, "firebase_feature_rollouts", null);
        this.z = new y3(this, "deferred_attribution_cache", null);
        this.A = new w3(this, "deferred_attribution_cache_timestamp", 0L);
        this.B = new v3(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.j5
    protected final boolean i() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.j5
    @EnsuresNonNull.List({@EnsuresNonNull({"this.preferences"}), @EnsuresNonNull({"this.monitoringSample"})})
    protected final void j() {
        SharedPreferences sharedPreferences = this.f6902a.f().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f7172c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.u = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.f7172c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f6902a.z();
        this.f7173d = new x3(this, "health_monitor", Math.max(0L, x2.f7136c.b(null).longValue()), null);
    }

    final Pair<String, Boolean> o(String str) {
        h();
        long jB = this.f6902a.b().b();
        String str2 = this.m;
        if (str2 != null && jB < this.o) {
            return new Pair<>(str2, Boolean.valueOf(this.n));
        }
        this.o = jB + this.f6902a.z().s(str, x2.f7135b);
        b.d.a.c.a.a.a.d(true);
        try {
            b.d.a.c.a.a.a.C0085a c0085aB = b.d.a.c.a.a.a.b(this.f6902a.f());
            if (c0085aB != null) {
                this.m = c0085aB.a();
                this.n = c0085aB.b();
            }
            if (this.m == null) {
                this.m = BuildConfig.FLAVOR;
            }
        } catch (Exception e2) {
            this.f6902a.a().v().b("Unable to get advertising id", e2);
            this.m = BuildConfig.FLAVOR;
        }
        b.d.a.c.a.a.a.d(false);
        return new Pair<>(this.m, Boolean.valueOf(this.n));
    }

    protected final SharedPreferences p() {
        h();
        l();
        com.google.android.gms.common.internal.p.k(this.f7172c);
        return this.f7172c;
    }

    final void q(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = p().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final Boolean r() {
        h();
        if (p().contains("measurement_enabled")) {
            return Boolean.valueOf(p().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final boolean s(int i) {
        return f.m(i, p().getInt("consent_source", 100));
    }

    final f t() {
        h();
        return f.c(p().getString("consent_settings", "G1"));
    }

    final void u(boolean z) {
        h();
        this.f6902a.a().w().b("App measurement setting deferred collection", Boolean.valueOf(z));
        SharedPreferences.Editor editorEdit = p().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    final boolean v() {
        SharedPreferences sharedPreferences = this.f7172c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean w(long j) {
        return j - this.p.a() > this.t.a();
    }
}
