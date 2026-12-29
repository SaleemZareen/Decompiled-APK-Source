package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: FragmentPagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class o extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f1646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s f1648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Fragment f1649f;
    private boolean g;

    @Deprecated
    public o(l lVar) {
        this(lVar, 0);
    }

    private static String w(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f1648e == null) {
            this.f1648e = this.f1646c.j();
        }
        this.f1648e.n(fragment);
        if (fragment.equals(this.f1649f)) {
            this.f1649f = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void c(ViewGroup viewGroup) {
        s sVar = this.f1648e;
        if (sVar != null) {
            if (!this.g) {
                try {
                    this.g = true;
                    sVar.m();
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            }
            this.f1648e = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object i(ViewGroup viewGroup, int i) {
        if (this.f1648e == null) {
            this.f1648e = this.f1646c.j();
        }
        long jV = v(i);
        Fragment fragmentZ = this.f1646c.Z(w(viewGroup.getId(), jV));
        if (fragmentZ != null) {
            this.f1648e.i(fragmentZ);
        } else {
            fragmentZ = u(i);
            this.f1648e.d(viewGroup.getId(), fragmentZ, w(viewGroup.getId(), jV));
        }
        if (fragmentZ != this.f1649f) {
            fragmentZ.setMenuVisibility(false);
            if (this.f1647d == 1) {
                this.f1648e.t(fragmentZ, androidx.lifecycle.g.b.STARTED);
            } else {
                fragmentZ.setUserVisibleHint(false);
            }
        }
        return fragmentZ;
    }

    @Override // androidx.viewpager.widget.a
    public boolean j(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void m(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable n() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void p(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f1649f;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f1647d == 1) {
                    if (this.f1648e == null) {
                        this.f1648e = this.f1646c.j();
                    }
                    this.f1648e.t(this.f1649f, androidx.lifecycle.g.b.STARTED);
                } else {
                    this.f1649f.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f1647d == 1) {
                if (this.f1648e == null) {
                    this.f1648e = this.f1646c.j();
                }
                this.f1648e.t(fragment, androidx.lifecycle.g.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f1649f = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void s(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract Fragment u(int i);

    public long v(int i) {
        return i;
    }

    public o(l lVar, int i) {
        this.f1648e = null;
        this.f1649f = null;
        this.f1646c = lVar;
        this.f1647d = i;
    }
}
