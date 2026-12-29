package com.google.zxing;

/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9883b;

    public int a() {
        return this.f9883b;
    }

    public int b() {
        return this.f9882a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f9882a == bVar.f9882a && this.f9883b == bVar.f9883b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f9882a * 32713) + this.f9883b;
    }

    public String toString() {
        return this.f9882a + "x" + this.f9883b;
    }
}
