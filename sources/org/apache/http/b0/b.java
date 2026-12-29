package org.apache.http.b0;

/* JADX INFO: compiled from: MessageConstraints.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements Cloneable {
    public static final b h = new a().a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12439f;
    private final int g;

    /* JADX INFO: compiled from: MessageConstraints.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f12440a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12441b = -1;

        a() {
        }

        public b a() {
            return new b(this.f12440a, this.f12441b);
        }

        public a b(int i) {
            this.f12441b = i;
            return this;
        }

        public a c(int i) {
            this.f12440a = i;
            return this;
        }
    }

    b(int i, int i2) {
        this.f12439f = i;
        this.g = i2;
    }

    public static a c() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public b clone() throws CloneNotSupportedException {
        return (b) super.clone();
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.f12439f;
    }

    public String toString() {
        return "[maxLineLength=" + this.f12439f + ", maxHeaderCount=" + this.g + "]";
    }
}
