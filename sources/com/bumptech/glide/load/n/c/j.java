package com.bumptech.glide.load.n.c;

/* JADX INFO: compiled from: DownsampleStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f3474a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f3475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f3476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f3477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f3478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.bumptech.glide.load.g<j> f3479f;

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class a extends j {
        a() {
        }

        @Override // com.bumptech.glide.load.n.c.j
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // com.bumptech.glide.load.n.c.j
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(1.0f, j.f3474a.b(i, i2, i3, i4));
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class b extends j {
        b() {
        }

        @Override // com.bumptech.glide.load.n.c.j
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // com.bumptech.glide.load.n.c.j
        public float b(int i, int i2, int i3, int i4) {
            return Math.max(i3 / i, i4 / i2);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class c extends j {
        c() {
        }

        @Override // com.bumptech.glide.load.n.c.j
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // com.bumptech.glide.load.n.c.j
        public float b(int i, int i2, int i3, int i4) {
            return Math.min(i3 / i, i4 / i2);
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    private static class d extends j {
        d() {
        }

        @Override // com.bumptech.glide.load.n.c.j
        public e a(int i, int i2, int i3, int i4) {
            return e.QUALITY;
        }

        @Override // com.bumptech.glide.load.n.c.j
        public float b(int i, int i2, int i3, int i4) {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: DownsampleStrategy.java */
    public enum e {
        MEMORY,
        QUALITY
    }

    static {
        b bVar = new b();
        f3475b = bVar;
        f3476c = new a();
        f3477d = new d();
        f3478e = bVar;
        f3479f = com.bumptech.glide.load.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", bVar);
    }

    public abstract e a(int i, int i2, int i3, int i4);

    public abstract float b(int i, int i2, int i3, int i4);
}
