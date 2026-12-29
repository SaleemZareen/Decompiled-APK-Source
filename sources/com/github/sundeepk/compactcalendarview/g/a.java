package com.github.sundeepk.compactcalendarview.g;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f4439c;

    public a(int i, long j, Object obj) {
        this.f4437a = i;
        this.f4438b = j;
        this.f4439c = obj;
    }

    public int a() {
        return this.f4437a;
    }

    public long b() {
        return this.f4438b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f4437a != aVar.f4437a || this.f4438b != aVar.f4438b) {
            return false;
        }
        Object obj2 = this.f4439c;
        Object obj3 = aVar.f4439c;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        int i = this.f4437a * 31;
        long j = this.f4438b;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Object obj = this.f4439c;
        return i2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "Event{color=" + this.f4437a + ", timeInMillis=" + this.f4438b + ", data=" + this.f4439c + '}';
    }
}
