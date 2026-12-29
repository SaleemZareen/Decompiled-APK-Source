package b.d.a.a;

import java.util.Objects;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2280a;

    private b(String str) {
        Objects.requireNonNull(str, "name is null");
        this.f2280a = str;
    }

    public static b b(String str) {
        return new b(str);
    }

    public String a() {
        return this.f2280a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f2280a.equals(((b) obj).f2280a);
        }
        return false;
    }

    public int hashCode() {
        return this.f2280a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f2280a + "\"}";
    }
}
