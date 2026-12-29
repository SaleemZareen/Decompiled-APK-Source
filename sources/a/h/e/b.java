package a.h.e;

import android.graphics.Insets;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f322e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f326d;

    private b(int i, int i2, int i3, int i4) {
        this.f323a = i;
        this.f324b = i2;
        this.f325c = i3;
        this.f326d = i4;
    }

    public static b a(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f322e : new b(i, i2, i3, i4);
    }

    public static b b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets c() {
        return Insets.of(this.f323a, this.f324b, this.f325c, this.f326d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f326d == bVar.f326d && this.f323a == bVar.f323a && this.f325c == bVar.f325c && this.f324b == bVar.f324b;
    }

    public int hashCode() {
        return (((((this.f323a * 31) + this.f324b) * 31) + this.f325c) * 31) + this.f326d;
    }

    public String toString() {
        return "Insets{left=" + this.f323a + ", top=" + this.f324b + ", right=" + this.f325c + ", bottom=" + this.f326d + '}';
    }
}
