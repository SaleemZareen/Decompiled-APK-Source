package kotlin;

import java.io.Serializable;

/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class g<A, B> implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A f12210f;
    private final B g;

    public g(A a2, B b2) {
        this.f12210f = a2;
        this.g = b2;
    }

    public final A a() {
        return this.f12210f;
    }

    public final B b() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.n.c.f.a(this.f12210f, gVar.f12210f) && kotlin.n.c.f.a(this.g, gVar.g);
    }

    public int hashCode() {
        A a2 = this.f12210f;
        int iHashCode = (a2 != null ? a2.hashCode() : 0) * 31;
        B b2 = this.g;
        return iHashCode + (b2 != null ? b2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f12210f + ", " + this.g + ')';
    }
}
