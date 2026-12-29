package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_SchedulerConfig.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<b.d.a.a.d, g.b> f4584b;

    c(b.d.a.a.i.y.a aVar, Map<b.d.a.a.d, g.b> map) {
        Objects.requireNonNull(aVar, "Null clock");
        this.f4583a = aVar;
        Objects.requireNonNull(map, "Null values");
        this.f4584b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g
    b.d.a.a.i.y.a e() {
        return this.f4583a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f4583a.equals(gVar.e()) && this.f4584b.equals(gVar.h());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g
    Map<b.d.a.a.d, g.b> h() {
        return this.f4584b;
    }

    public int hashCode() {
        return ((this.f4583a.hashCode() ^ 1000003) * 1000003) ^ this.f4584b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f4583a + ", values=" + this.f4584b + "}";
    }
}
