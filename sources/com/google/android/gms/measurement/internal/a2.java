package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class a2 extends b3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Long> f6764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f6765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6766d;

    public a2(o4 o4Var) {
        super(o4Var);
        this.f6765c = new a.e.a();
        this.f6764b = new a.e.a();
    }

    static /* synthetic */ void l(a2 a2Var, String str, long j) {
        a2Var.h();
        com.google.android.gms.common.internal.p.g(str);
        if (a2Var.f6765c.isEmpty()) {
            a2Var.f6766d = j;
        }
        Integer num = a2Var.f6765c.get(str);
        if (num != null) {
            a2Var.f6765c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (a2Var.f6765c.size() >= 100) {
            a2Var.f6902a.a().r().a("Too many ads visible");
        } else {
            a2Var.f6765c.put(str, 1);
            a2Var.f6764b.put(str, Long.valueOf(j));
        }
    }

    static /* synthetic */ void m(a2 a2Var, String str, long j) {
        a2Var.h();
        com.google.android.gms.common.internal.p.g(str);
        Integer num = a2Var.f6765c.get(str);
        if (num == null) {
            a2Var.f6902a.a().o().b("Call to endAdUnitExposure for unknown ad unit id", str);
            return;
        }
        y6 y6VarS = a2Var.f6902a.Q().s(false);
        int iIntValue = num.intValue() - 1;
        if (iIntValue != 0) {
            a2Var.f6765c.put(str, Integer.valueOf(iIntValue));
            return;
        }
        a2Var.f6765c.remove(str);
        Long l = a2Var.f6764b.get(str);
        if (l == null) {
            a2Var.f6902a.a().o().a("First ad unit exposure time was never set");
        } else {
            long jLongValue = l.longValue();
            a2Var.f6764b.remove(str);
            a2Var.p(str, j - jLongValue, y6VarS);
        }
        if (a2Var.f6765c.isEmpty()) {
            long j2 = a2Var.f6766d;
            if (j2 == 0) {
                a2Var.f6902a.a().o().a("First ad exposure time was never set");
            } else {
                a2Var.o(j - j2, y6VarS);
                a2Var.f6766d = 0L;
            }
        }
    }

    private final void o(long j, y6 y6Var) {
        if (y6Var == null) {
            this.f6902a.a().w().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.f6902a.a().w().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        g7.x(y6Var, bundle, true);
        this.f6902a.F().X("am", "_xa", bundle);
    }

    private final void p(String str, long j, y6 y6Var) {
        if (y6Var == null) {
            this.f6902a.a().w().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.f6902a.a().w().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        g7.x(y6Var, bundle, true);
        this.f6902a.F().X("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j) {
        Iterator<String> it = this.f6764b.keySet().iterator();
        while (it.hasNext()) {
            this.f6764b.put(it.next(), Long.valueOf(j));
        }
        if (this.f6764b.isEmpty()) {
            return;
        }
        this.f6766d = j;
    }

    public final void i(String str, long j) {
        if (str == null || str.length() == 0) {
            this.f6902a.a().o().a("Ad unit id must be a non-empty string");
        } else {
            this.f6902a.d().r(new a(this, str, j));
        }
    }

    public final void j(String str, long j) {
        if (str == null || str.length() == 0) {
            this.f6902a.a().o().a("Ad unit id must be a non-empty string");
        } else {
            this.f6902a.d().r(new y(this, str, j));
        }
    }

    public final void k(long j) {
        y6 y6VarS = this.f6902a.Q().s(false);
        for (String str : this.f6764b.keySet()) {
            p(str, j - this.f6764b.get(str).longValue(), y6VarS);
        }
        if (!this.f6764b.isEmpty()) {
            o(j - this.f6766d, y6VarS);
        }
        q(j);
    }
}
