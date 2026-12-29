package com.bumptech.glide.load.m;

/* JADX INFO: compiled from: UnitModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class v<Model> implements n<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v<?> f3436a = new v<>();

    /* JADX INFO: compiled from: UnitModelLoader.java */
    public static class a<Model> implements o<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a<?> f3437a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) f3437a;
        }

        @Override // com.bumptech.glide.load.m.o
        public n<Model, Model> b(r rVar) {
            return v.c();
        }
    }

    /* JADX INFO: compiled from: UnitModelLoader.java */
    private static class b<Model> implements com.bumptech.glide.load.l.d<Model> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Model f3438f;

        b(Model model) {
            this.f3438f = model;
        }

        @Override // com.bumptech.glide.load.l.d
        public Class<Model> a() {
            return (Class<Model>) this.f3438f.getClass();
        }

        @Override // com.bumptech.glide.load.l.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.l.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.l.d
        public com.bumptech.glide.load.a e() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.l.d
        public void f(com.bumptech.glide.g gVar, com.bumptech.glide.load.l.d.a<? super Model> aVar) {
            aVar.d(this.f3438f);
        }
    }

    @Deprecated
    public v() {
    }

    public static <T> v<T> c() {
        return (v<T>) f3436a;
    }

    @Override // com.bumptech.glide.load.m.n
    public n.a<Model> a(Model model, int i, int i2, com.bumptech.glide.load.h hVar) {
        return new n.a<>(new com.bumptech.glide.q.c(model), new b(model));
    }

    @Override // com.bumptech.glide.load.m.n
    public boolean b(Model model) {
        return true;
    }
}
