package androidx.recyclerview.widget;

/* JADX INFO: compiled from: AdapterListUpdateCallback.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclerView.g f1915a;

    public b(RecyclerView.g gVar) {
        this.f1915a = gVar;
    }

    @Override // androidx.recyclerview.widget.n
    public void a(int i, int i2) {
        this.f1915a.notifyItemRangeRemoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.n
    public void b(int i, int i2) {
        this.f1915a.notifyItemMoved(i, i2);
    }

    @Override // androidx.recyclerview.widget.n
    public void c(int i, int i2) {
        this.f1915a.notifyItemRangeInserted(i, i2);
    }

    @Override // androidx.recyclerview.widget.n
    public void d(int i, int i2, Object obj) {
        this.f1915a.notifyItemRangeChanged(i, i2, obj);
    }
}
