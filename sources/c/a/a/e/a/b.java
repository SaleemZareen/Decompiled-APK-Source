package c.a.a.e.a;

/* JADX INFO: compiled from: EmptyDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
public enum b implements c.a.a.e.c.a<Object> {
    INSTANCE,
    NEVER;

    @Override // c.a.a.e.c.c
    public void clear() {
    }

    @Override // c.a.a.c.c
    public void g() {
    }

    @Override // c.a.a.e.c.c
    public boolean h(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // c.a.a.e.c.c
    public Object i() {
        return null;
    }

    @Override // c.a.a.e.c.c
    public boolean isEmpty() {
        return true;
    }

    @Override // c.a.a.e.c.b
    public int k(int i) {
        return i & 2;
    }
}
