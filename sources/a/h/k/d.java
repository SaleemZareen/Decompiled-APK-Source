package a.h.k;

/* JADX INFO: compiled from: Pair.java */
/* JADX INFO: loaded from: classes.dex */
public class d<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f422b;

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f421a, this.f421a) && c.a(dVar.f422b, this.f422b);
    }

    public int hashCode() {
        F f2 = this.f421a;
        int iHashCode = f2 == null ? 0 : f2.hashCode();
        S s = this.f422b;
        return iHashCode ^ (s != null ? s.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + String.valueOf(this.f421a) + " " + String.valueOf(this.f422b) + "}";
    }
}
