package okhttp3.internal.http2;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f.f f12320d = f.f.p(":");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f.f f12321e = f.f.p(":status");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f.f f12322f = f.f.p(":method");
    public static final f.f g = f.f.p(":path");
    public static final f.f h = f.f.p(":scheme");
    public static final f.f i = f.f.p(":authority");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.f f12323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f.f f12324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f12325c;

    public b(String str, String str2) {
        this(f.f.p(str), f.f.p(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f12323a.equals(bVar.f12323a) && this.f12324b.equals(bVar.f12324b);
    }

    public int hashCode() {
        return ((527 + this.f12323a.hashCode()) * 31) + this.f12324b.hashCode();
    }

    public String toString() {
        return e.m0.e.p("%s: %s", this.f12323a.T(), this.f12324b.T());
    }

    public b(f.f fVar, String str) {
        this(fVar, f.f.p(str));
    }

    public b(f.f fVar, f.f fVar2) {
        this.f12323a = fVar;
        this.f12324b = fVar2;
        this.f12325c = fVar.O() + 32 + fVar2.O();
    }
}
