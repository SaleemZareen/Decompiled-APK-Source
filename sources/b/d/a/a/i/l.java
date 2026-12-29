package b.d.a.a.i;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: classes.dex */
abstract class l {

    /* JADX INFO: compiled from: SendRequest.java */
    public static abstract class a {
        public abstract l a();

        abstract a b(b.d.a.a.b bVar);

        abstract a c(b.d.a.a.c<?> cVar);

        abstract a d(b.d.a.a.e<?, byte[]> eVar);

        public abstract a e(m mVar);

        public abstract a f(String str);
    }

    l() {
    }

    public static a a() {
        return new b.C0081b();
    }

    public abstract b.d.a.a.b b();

    abstract b.d.a.a.c<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract b.d.a.a.e<?, byte[]> e();

    public abstract m f();

    public abstract String g();
}
