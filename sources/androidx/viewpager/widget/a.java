package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: PagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSetObservable f2110a = new DataSetObservable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSetObserver f2111b;

    public abstract void a(ViewGroup viewGroup, int i, Object obj);

    @Deprecated
    public void b(View view) {
    }

    public void c(ViewGroup viewGroup) {
        b(viewGroup);
    }

    public abstract int d();

    public int e(Object obj) {
        return -1;
    }

    public CharSequence f(int i) {
        return null;
    }

    public float g(int i) {
        return 1.0f;
    }

    @Deprecated
    public Object h(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    public Object i(ViewGroup viewGroup, int i) {
        return h(viewGroup, i);
    }

    public abstract boolean j(View view, Object obj);

    public void k() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f2111b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f2110a.notifyChanged();
    }

    public void l(DataSetObserver dataSetObserver) {
        this.f2110a.registerObserver(dataSetObserver);
    }

    public void m(Parcelable parcelable, ClassLoader classLoader) {
    }

    public Parcelable n() {
        return null;
    }

    @Deprecated
    public void o(View view, int i, Object obj) {
    }

    public void p(ViewGroup viewGroup, int i, Object obj) {
        o(viewGroup, i, obj);
    }

    void q(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f2111b = dataSetObserver;
        }
    }

    @Deprecated
    public void r(View view) {
    }

    public void s(ViewGroup viewGroup) {
        r(viewGroup);
    }

    public void t(DataSetObserver dataSetObserver) {
        this.f2110a.unregisterObserver(dataSetObserver);
    }
}
