package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentStatePagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f1654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private s f1656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<Fragment.SavedState> f1657f;
    private ArrayList<Fragment> g;
    private Fragment h;
    private boolean i;

    @Deprecated
    public q(l lVar) {
        this(lVar, 0);
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f1656e == null) {
            this.f1656e = this.f1654c.j();
        }
        while (this.f1657f.size() <= i) {
            this.f1657f.add(null);
        }
        this.f1657f.set(i, fragment.isAdded() ? this.f1654c.X0(fragment) : null);
        this.g.set(i, null);
        this.f1656e.q(fragment);
        if (fragment.equals(this.h)) {
            this.h = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void c(ViewGroup viewGroup) {
        s sVar = this.f1656e;
        if (sVar != null) {
            if (!this.i) {
                try {
                    this.i = true;
                    sVar.m();
                    this.i = false;
                } catch (Throwable th) {
                    this.i = false;
                    throw th;
                }
            }
            this.f1656e = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object i(ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.g.size() > i && (fragment = this.g.get(i)) != null) {
            return fragment;
        }
        if (this.f1656e == null) {
            this.f1656e = this.f1654c.j();
        }
        Fragment fragmentU = u(i);
        if (this.f1657f.size() > i && (savedState = this.f1657f.get(i)) != null) {
            fragmentU.setInitialSavedState(savedState);
        }
        while (this.g.size() <= i) {
            this.g.add(null);
        }
        fragmentU.setMenuVisibility(false);
        if (this.f1655d == 0) {
            fragmentU.setUserVisibleHint(false);
        }
        this.g.set(i, fragmentU);
        this.f1656e.b(viewGroup.getId(), fragmentU);
        if (this.f1655d == 1) {
            this.f1656e.t(fragmentU, androidx.lifecycle.g.b.STARTED);
        }
        return fragmentU;
    }

    @Override // androidx.viewpager.widget.a
    public boolean j(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void m(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f1657f.clear();
            this.g.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f1657f.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    Fragment fragmentG0 = this.f1654c.g0(bundle, str);
                    if (fragmentG0 != null) {
                        while (this.g.size() <= i) {
                            this.g.add(null);
                        }
                        fragmentG0.setMenuVisibility(false);
                        this.g.set(i, fragmentG0);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable n() {
        Bundle bundle;
        if (this.f1657f.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f1657f.size()];
            this.f1657f.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.g.size(); i++) {
            Fragment fragment = this.g.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f1654c.O0(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.a
    public void p(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f1655d == 1) {
                    if (this.f1656e == null) {
                        this.f1656e = this.f1654c.j();
                    }
                    this.f1656e.t(this.h, androidx.lifecycle.g.b.STARTED);
                } else {
                    this.h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f1655d == 1) {
                if (this.f1656e == null) {
                    this.f1656e = this.f1654c.j();
                }
                this.f1656e.t(fragment, androidx.lifecycle.g.b.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.h = fragment;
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

    public q(l lVar, int i) {
        this.f1656e = null;
        this.f1657f = new ArrayList<>();
        this.g = new ArrayList<>();
        this.h = null;
        this.f1654c = lVar;
        this.f1655d = i;
    }
}
