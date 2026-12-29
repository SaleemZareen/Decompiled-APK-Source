package b.d.a.a;

import java.util.Objects;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes.dex */
final class a<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f2277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f2278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f2279c;

    a(Integer num, T t, d dVar) {
        this.f2277a = num;
        Objects.requireNonNull(t, "Null payload");
        this.f2278b = t;
        Objects.requireNonNull(dVar, "Null priority");
        this.f2279c = dVar;
    }

    @Override // b.d.a.a.c
    public Integer a() {
        return this.f2277a;
    }

    @Override // b.d.a.a.c
    public T b() {
        return this.f2278b;
    }

    @Override // b.d.a.a.c
    public d c() {
        return this.f2279c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f2277a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f2278b.equals(cVar.b()) && this.f2279c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f2277a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f2278b.hashCode()) * 1000003) ^ this.f2279c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f2277a + ", payload=" + this.f2278b + ", priority=" + this.f2279c + "}";
    }
}
