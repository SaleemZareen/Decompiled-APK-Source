package b.d.a.a.i.x.j;

import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_PersistedEvent.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.m f2373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.h f2374c;

    b(long j, b.d.a.a.i.m mVar, b.d.a.a.i.h hVar) {
        this.f2372a = j;
        Objects.requireNonNull(mVar, "Null transportContext");
        this.f2373b = mVar;
        Objects.requireNonNull(hVar, "Null event");
        this.f2374c = hVar;
    }

    @Override // b.d.a.a.i.x.j.i
    public b.d.a.a.i.h b() {
        return this.f2374c;
    }

    @Override // b.d.a.a.i.x.j.i
    public long c() {
        return this.f2372a;
    }

    @Override // b.d.a.a.i.x.j.i
    public b.d.a.a.i.m d() {
        return this.f2373b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f2372a == iVar.c() && this.f2373b.equals(iVar.d()) && this.f2374c.equals(iVar.b());
    }

    public int hashCode() {
        long j = this.f2372a;
        return this.f2374c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f2373b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f2372a + ", transportContext=" + this.f2373b + ", event=" + this.f2374c + "}";
    }
}
