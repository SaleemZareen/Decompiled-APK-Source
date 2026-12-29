package com.github.sundeepk.compactcalendarview;

import java.util.List;

/* JADX INFO: compiled from: Events.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.github.sundeepk.compactcalendarview.g.a> f4427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4428b;

    c(long j, List<com.github.sundeepk.compactcalendarview.g.a> list) {
        this.f4428b = j;
        this.f4427a = list;
    }

    List<com.github.sundeepk.compactcalendarview.g.a> a() {
        return this.f4427a;
    }

    long b() {
        return this.f4428b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4428b != cVar.f4428b) {
            return false;
        }
        List<com.github.sundeepk.compactcalendarview.g.a> list = this.f4427a;
        List<com.github.sundeepk.compactcalendarview.g.a> list2 = cVar.f4427a;
        return list == null ? list2 == null : list.equals(list2);
    }

    public int hashCode() {
        List<com.github.sundeepk.compactcalendarview.g.a> list = this.f4427a;
        int iHashCode = list != null ? list.hashCode() : 0;
        long j = this.f4428b;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Events{events=" + this.f4427a + ", timeInMillis=" + this.f4428b + '}';
    }
}
