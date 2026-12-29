package com.bumptech.glide.load.engine.z;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: AttributeStrategy.java */
/* JADX INFO: loaded from: classes.dex */
class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3309a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<a, Bitmap> f3310b = new h<>();

    /* JADX INFO: compiled from: AttributeStrategy.java */
    static class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f3311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Bitmap.Config f3314d;

        public a(b bVar) {
            this.f3311a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.z.m
        public void a() {
            this.f3311a.c(this);
        }

        public void b(int i, int i2, Bitmap.Config config) {
            this.f3312b = i;
            this.f3313c = i2;
            this.f3314d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3312b == aVar.f3312b && this.f3313c == aVar.f3313c && this.f3314d == aVar.f3314d;
        }

        public int hashCode() {
            int i = ((this.f3312b * 31) + this.f3313c) * 31;
            Bitmap.Config config = this.f3314d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.g(this.f3312b, this.f3313c, this.f3314d);
        }
    }

    /* JADX INFO: compiled from: AttributeStrategy.java */
    static class b extends d<a> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.z.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i, int i2, Bitmap.Config config) {
            a aVarB = b();
            aVarB.b(i, i2, config);
            return aVarB;
        }
    }

    c() {
    }

    static String g(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    private static String h(Bitmap bitmap) {
        return g(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String a(int i, int i2, Bitmap.Config config) {
        return g(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public int b(Bitmap bitmap) {
        return com.bumptech.glide.r.k.g(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public Bitmap c(int i, int i2, Bitmap.Config config) {
        return this.f3310b.a(this.f3309a.e(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public void d(Bitmap bitmap) {
        this.f3310b.d(this.f3309a.e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public Bitmap e() {
        return this.f3310b.f();
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String f(Bitmap bitmap) {
        return h(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f3310b;
    }
}
