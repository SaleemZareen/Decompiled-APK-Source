package kotlin;

/* JADX INFO: compiled from: KotlinVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable<b> {
    public static final b j = new b(1, 3, 61);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12209f;
    private final int g;
    private final int h;
    private final int i;

    public b(int i, int i2, int i3) {
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.f12209f = g(i, i2, i3);
    }

    private final int g(int i, int i2, int i3) {
        if (i >= 0 && 255 >= i && i2 >= 0 && 255 >= i2 && i3 >= 0 && 255 >= i3) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        kotlin.n.c.f.c(bVar, "other");
        return this.f12209f - bVar.f12209f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            obj = null;
        }
        b bVar = (b) obj;
        return bVar != null && this.f12209f == bVar.f12209f;
    }

    public int hashCode() {
        return this.f12209f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.g);
        sb.append('.');
        sb.append(this.h);
        sb.append('.');
        sb.append(this.i);
        return sb.toString();
    }
}
