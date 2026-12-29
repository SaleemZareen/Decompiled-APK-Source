package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.a0;
import androidx.lifecycle.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FragmentManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    private static boolean F = false;
    private ArrayList<Boolean> A;
    private ArrayList<Fragment> B;
    private ArrayList<k> C;
    private n D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1621b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f1623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<Fragment> f1624e;
    private OnBackPressedDispatcher g;
    private ArrayList<h> j;
    androidx.fragment.app.i<?> o;
    androidx.fragment.app.e p;
    private Fragment q;
    Fragment r;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private ArrayList<androidx.fragment.app.a> z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<i> f1620a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f1622c = new r();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.fragment.app.j f1625f = new androidx.fragment.app.j(this);
    private final androidx.activity.b h = new a(false);
    private final AtomicInteger i = new AtomicInteger();
    private ConcurrentHashMap<Fragment, HashSet<androidx.core.os.a>> k = new ConcurrentHashMap<>();
    private final t.g l = new b();
    private final androidx.fragment.app.k m = new androidx.fragment.app.k(this);
    int n = -1;
    private androidx.fragment.app.h s = null;
    private androidx.fragment.app.h t = new c();
    private Runnable E = new d();

    /* JADX INFO: compiled from: FragmentManager.java */
    class a extends androidx.activity.b {
        a(boolean z) {
            super(z);
        }

        @Override // androidx.activity.b
        public void handleOnBackPressed() {
            l.this.q0();
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class b implements t.g {
        b() {
        }

        @Override // androidx.fragment.app.t.g
        public void a(Fragment fragment, androidx.core.os.a aVar) {
            if (aVar.c()) {
                return;
            }
            l.this.P0(fragment, aVar);
        }

        @Override // androidx.fragment.app.t.g
        public void b(Fragment fragment, androidx.core.os.a aVar) {
            l.this.c(fragment, aVar);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class c extends androidx.fragment.app.h {
        c() {
        }

        @Override // androidx.fragment.app.h
        public Fragment instantiate(ClassLoader classLoader, String str) {
            androidx.fragment.app.i<?> iVar = l.this.o;
            return iVar.a(iVar.e(), str, null);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.R(true);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Fragment f1632c;

        e(l lVar, ViewGroup viewGroup, View view, Fragment fragment) {
            this.f1630a = viewGroup;
            this.f1631b = view;
            this.f1632c = fragment;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f1630a.endViewTransition(this.f1631b);
            animator.removeListener(this);
            Fragment fragment = this.f1632c;
            View view = fragment.mView;
            if (view == null || !fragment.mHidden) {
                return;
            }
            view.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public interface f {
        int c();

        String getName();
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public static abstract class g {
        public abstract void a(l lVar, Fragment fragment, Bundle bundle);

        public abstract void b(l lVar, Fragment fragment, Context context);

        public abstract void c(l lVar, Fragment fragment, Bundle bundle);

        public abstract void d(l lVar, Fragment fragment);

        public abstract void e(l lVar, Fragment fragment);

        public abstract void f(l lVar, Fragment fragment);

        public abstract void g(l lVar, Fragment fragment, Context context);

        public abstract void h(l lVar, Fragment fragment, Bundle bundle);

        public abstract void i(l lVar, Fragment fragment);

        public abstract void j(l lVar, Fragment fragment, Bundle bundle);

        public abstract void k(l lVar, Fragment fragment);

        public abstract void l(l lVar, Fragment fragment);

        public abstract void m(l lVar, Fragment fragment, View view, Bundle bundle);

        public abstract void n(l lVar, Fragment fragment);
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    public interface h {
        void e();
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    interface i {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    private class j implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f1633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f1635c;

        j(String str, int i, int i2) {
            this.f1633a = str;
            this.f1634b = i;
            this.f1635c = i2;
        }

        @Override // androidx.fragment.app.l.i
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = l.this.r;
            if (fragment == null || this.f1634b >= 0 || this.f1633a != null || !fragment.getChildFragmentManager().K0()) {
                return l.this.M0(arrayList, arrayList2, this.f1633a, this.f1634b, this.f1635c);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: FragmentManager.java */
    static class k implements Fragment.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f1637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.fragment.app.a f1638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1639c;

        k(androidx.fragment.app.a aVar, boolean z) {
            this.f1637a = z;
            this.f1638b = aVar;
        }

        @Override // androidx.fragment.app.Fragment.e
        public void a() {
            int i = this.f1639c - 1;
            this.f1639c = i;
            if (i != 0) {
                return;
            }
            this.f1638b.r.Y0();
        }

        @Override // androidx.fragment.app.Fragment.e
        public void b() {
            this.f1639c++;
        }

        void c() {
            androidx.fragment.app.a aVar = this.f1638b;
            aVar.r.o(aVar, this.f1637a, false, false);
        }

        void d() {
            boolean z = this.f1639c > 0;
            for (Fragment fragment : this.f1638b.r.j0()) {
                fragment.setOnStartEnterTransitionListener(null);
                if (z && fragment.isPostponed()) {
                    fragment.startPostponedEnterTransition();
                }
            }
            androidx.fragment.app.a aVar = this.f1638b;
            aVar.r.o(aVar, this.f1637a, !z, true);
        }

        public boolean e() {
            return this.f1639c == 0;
        }
    }

    private void A0(p pVar) {
        Fragment fragmentI = pVar.i();
        if (this.f1622c.c(fragmentI.mWho)) {
            if (t0(2)) {
                Log.v("FragmentManager", "Removed fragment from active set " + fragmentI);
            }
            this.f1622c.o(pVar);
            S0(fragmentI);
        }
    }

    private void B0(a.e.b<Fragment> bVar) {
        int size = bVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragmentN = bVar.n(i2);
            if (!fragmentN.mAdded) {
                View viewRequireView = fragmentN.requireView();
                fragmentN.mPostponedAlpha = viewRequireView.getAlpha();
                viewRequireView.setAlpha(0.0f);
            }
        }
    }

    private void D(Fragment fragment) {
        if (fragment == null || !fragment.equals(X(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void K(int i2) {
        try {
            this.f1621b = true;
            this.f1622c.d(i2);
            D0(i2, false);
            this.f1621b = false;
            R(true);
        } catch (Throwable th) {
            this.f1621b = false;
            throw th;
        }
    }

    private boolean L0(String str, int i2, int i3) {
        R(false);
        Q(true);
        Fragment fragment = this.r;
        if (fragment != null && i2 < 0 && str == null && fragment.getChildFragmentManager().K0()) {
            return true;
        }
        boolean zM0 = M0(this.z, this.A, str, i2, i3);
        if (zM0) {
            this.f1621b = true;
            try {
                R0(this.z, this.A);
                n();
            } catch (Throwable th) {
                n();
                throw th;
            }
        }
        h1();
        M();
        this.f1622c.b();
        return zM0;
    }

    private void M() {
        if (this.y) {
            this.y = false;
            f1();
        }
    }

    private int N0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3, a.e.b<Fragment> bVar) {
        int i4 = i3;
        for (int i5 = i3 - 1; i5 >= i2; i5--) {
            androidx.fragment.app.a aVar = arrayList.get(i5);
            boolean zBooleanValue = arrayList2.get(i5).booleanValue();
            if (aVar.G() && !aVar.E(arrayList, i5 + 1, i3)) {
                if (this.C == null) {
                    this.C = new ArrayList<>();
                }
                k kVar = new k(aVar, zBooleanValue);
                this.C.add(kVar);
                aVar.I(kVar);
                if (zBooleanValue) {
                    aVar.A();
                } else {
                    aVar.B(false);
                }
                i4--;
                if (i5 != i4) {
                    arrayList.remove(i5);
                    arrayList.add(i4, aVar);
                }
                a(bVar);
            }
        }
        return i4;
    }

    private void O() {
        if (this.k.isEmpty()) {
            return;
        }
        for (Fragment fragment : this.k.keySet()) {
            k(fragment);
            F0(fragment, fragment.getStateAfterAnimating());
        }
    }

    private void Q(boolean z) {
        if (this.f1621b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.o == null) {
            if (!this.x) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.o.f().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            m();
        }
        if (this.z == null) {
            this.z = new ArrayList<>();
            this.A = new ArrayList<>();
        }
        this.f1621b = true;
        try {
            W(null, null);
        } finally {
            this.f1621b = false;
        }
    }

    private void R0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        W(arrayList, arrayList2);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            if (!arrayList.get(i2).p) {
                if (i3 != i2) {
                    U(arrayList, arrayList2, i3, i2);
                }
                i3 = i2 + 1;
                if (arrayList2.get(i2).booleanValue()) {
                    while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).p) {
                        i3++;
                    }
                }
                U(arrayList, arrayList2, i2, i3);
                i2 = i3 - 1;
            }
            i2++;
        }
        if (i3 != size) {
            U(arrayList, arrayList2, i3, size);
        }
    }

    private static void T(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        while (i2 < i3) {
            androidx.fragment.app.a aVar = arrayList.get(i2);
            if (arrayList2.get(i2).booleanValue()) {
                aVar.w(-1);
                aVar.B(i2 == i3 + (-1));
            } else {
                aVar.w(1);
                aVar.A();
            }
            i2++;
        }
    }

    private void T0() {
        if (this.j != null) {
            for (int i2 = 0; i2 < this.j.size(); i2++) {
                this.j.get(i2).e();
            }
        }
    }

    private void U(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        int i4;
        int i5 = i2;
        boolean z = arrayList.get(i5).p;
        ArrayList<Fragment> arrayList3 = this.B;
        if (arrayList3 == null) {
            this.B = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.B.addAll(this.f1622c.m());
        Fragment fragmentN0 = n0();
        boolean z2 = false;
        for (int i6 = i5; i6 < i3; i6++) {
            androidx.fragment.app.a aVar = arrayList.get(i6);
            fragmentN0 = !arrayList2.get(i6).booleanValue() ? aVar.C(this.B, fragmentN0) : aVar.J(this.B, fragmentN0);
            z2 = z2 || aVar.g;
        }
        this.B.clear();
        if (!z) {
            t.C(this, arrayList, arrayList2, i2, i3, false, this.l);
        }
        T(arrayList, arrayList2, i2, i3);
        if (z) {
            a.e.b<Fragment> bVar = new a.e.b<>();
            a(bVar);
            int iN0 = N0(arrayList, arrayList2, i2, i3, bVar);
            B0(bVar);
            i4 = iN0;
        } else {
            i4 = i3;
        }
        if (i4 != i5 && z) {
            t.C(this, arrayList, arrayList2, i2, i4, true, this.l);
            D0(this.n, true);
        }
        while (i5 < i3) {
            androidx.fragment.app.a aVar2 = arrayList.get(i5);
            if (arrayList2.get(i5).booleanValue() && aVar2.t >= 0) {
                aVar2.t = -1;
            }
            aVar2.H();
            i5++;
        }
        if (z2) {
            T0();
        }
    }

    static int V0(int i2) {
        if (i2 == 4097) {
            return 8194;
        }
        if (i2 != 4099) {
            return i2 != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    private void W(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<k> arrayList3 = this.C;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            k kVar = this.C.get(i2);
            if (arrayList != null && !kVar.f1637a && (iIndexOf2 = arrayList.indexOf(kVar.f1638b)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf2).booleanValue()) {
                this.C.remove(i2);
                i2--;
                size--;
                kVar.c();
            } else if (kVar.e() || (arrayList != null && kVar.f1638b.E(arrayList, 0, arrayList.size()))) {
                this.C.remove(i2);
                i2--;
                size--;
                if (arrayList == null || kVar.f1637a || (iIndexOf = arrayList.indexOf(kVar.f1638b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                    kVar.d();
                } else {
                    kVar.c();
                }
            }
            i2++;
        }
    }

    private void a(a.e.b<Fragment> bVar) {
        int i2 = this.n;
        if (i2 < 1) {
            return;
        }
        int iMin = Math.min(i2, 3);
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment.mState < iMin) {
                F0(fragment, iMin);
                if (fragment.mView != null && !fragment.mHidden && fragment.mIsNewlyAdded) {
                    bVar.add(fragment);
                }
            }
        }
    }

    private void b0() {
        if (this.C != null) {
            while (!this.C.isEmpty()) {
                this.C.remove(0).d();
            }
        }
    }

    private boolean c0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f1620a) {
            if (this.f1620a.isEmpty()) {
                return false;
            }
            int size = this.f1620a.size();
            boolean zA = false;
            for (int i2 = 0; i2 < size; i2++) {
                zA |= this.f1620a.get(i2).a(arrayList, arrayList2);
            }
            this.f1620a.clear();
            this.o.f().removeCallbacks(this.E);
            return zA;
        }
    }

    private void d1(Fragment fragment) {
        ViewGroup viewGroupH0 = h0(fragment);
        if (viewGroupH0 != null) {
            int i2 = a.l.b.f568b;
            if (viewGroupH0.getTag(i2) == null) {
                viewGroupH0.setTag(i2, fragment);
            }
            ((Fragment) viewGroupH0.getTag(i2)).setNextAnim(fragment.getNextAnim());
        }
    }

    private n f0(Fragment fragment) {
        return this.D.d(fragment);
    }

    private void f1() {
        for (Fragment fragment : this.f1622c.k()) {
            if (fragment != null) {
                H0(fragment);
            }
        }
    }

    private void g1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new a.h.k.b("FragmentManager"));
        androidx.fragment.app.i<?> iVar = this.o;
        if (iVar != null) {
            try {
                iVar.h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            N("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    private ViewGroup h0(Fragment fragment) {
        if (fragment.mContainerId > 0 && this.p.c()) {
            View viewB = this.p.b(fragment.mContainerId);
            if (viewB instanceof ViewGroup) {
                return (ViewGroup) viewB;
            }
        }
        return null;
    }

    private void h1() {
        synchronized (this.f1620a) {
            if (this.f1620a.isEmpty()) {
                this.h.setEnabled(e0() > 0 && w0(this.q));
            } else {
                this.h.setEnabled(true);
            }
        }
    }

    private void k(Fragment fragment) {
        HashSet<androidx.core.os.a> hashSet = this.k.get(fragment);
        if (hashSet != null) {
            Iterator<androidx.core.os.a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            q(fragment);
            this.k.remove(fragment);
        }
    }

    private void m() {
        if (y0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void n() {
        this.f1621b = false;
        this.A.clear();
        this.z.clear();
    }

    static Fragment o0(View view) {
        Object tag = view.getTag(a.l.b.f567a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    private void p(Fragment fragment) {
        Animator animator;
        if (fragment.mView != null) {
            androidx.fragment.app.d.C0066d c0066dB = androidx.fragment.app.d.b(this.o.e(), this.p, fragment, !fragment.mHidden);
            if (c0066dB == null || (animator = c0066dB.f1610b) == null) {
                if (c0066dB != null) {
                    fragment.mView.startAnimation(c0066dB.f1609a);
                    c0066dB.f1609a.start();
                }
                fragment.mView.setVisibility((!fragment.mHidden || fragment.isHideReplaced()) ? 0 : 8);
                if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                }
            } else {
                animator.setTarget(fragment.mView);
                if (!fragment.mHidden) {
                    fragment.mView.setVisibility(0);
                } else if (fragment.isHideReplaced()) {
                    fragment.setHideReplaced(false);
                } else {
                    ViewGroup viewGroup = fragment.mContainer;
                    View view = fragment.mView;
                    viewGroup.startViewTransition(view);
                    c0066dB.f1610b.addListener(new e(this, viewGroup, view, fragment));
                }
                c0066dB.f1610b.start();
            }
        }
        if (fragment.mAdded && u0(fragment)) {
            this.u = true;
        }
        fragment.mHiddenChanged = false;
        fragment.onHiddenChanged(fragment.mHidden);
    }

    private void q(Fragment fragment) {
        fragment.performDestroyView();
        this.m.n(fragment, false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.l(null);
        fragment.mInLayout = false;
    }

    static boolean t0(int i2) {
        return F || Log.isLoggable("FragmentManager", i2);
    }

    private boolean u0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.l();
    }

    void A(boolean z) {
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z);
            }
        }
    }

    boolean B(MenuItem menuItem) {
        if (this.n < 1) {
            return false;
        }
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void C(Menu menu) {
        if (this.n < 1) {
            return;
        }
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    void C0(Fragment fragment) {
        if (!this.f1622c.c(fragment.mWho)) {
            if (t0(3)) {
                Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.n + "since it is not added to " + this);
                return;
            }
            return;
        }
        E0(fragment);
        if (fragment.mView != null) {
            Fragment fragmentJ = this.f1622c.j(fragment);
            if (fragmentJ != null) {
                View view = fragmentJ.mView;
                ViewGroup viewGroup = fragment.mContainer;
                int iIndexOfChild = viewGroup.indexOfChild(view);
                int iIndexOfChild2 = viewGroup.indexOfChild(fragment.mView);
                if (iIndexOfChild2 < iIndexOfChild) {
                    viewGroup.removeViewAt(iIndexOfChild2);
                    viewGroup.addView(fragment.mView, iIndexOfChild);
                }
            }
            if (fragment.mIsNewlyAdded && fragment.mContainer != null) {
                float f2 = fragment.mPostponedAlpha;
                if (f2 > 0.0f) {
                    fragment.mView.setAlpha(f2);
                }
                fragment.mPostponedAlpha = 0.0f;
                fragment.mIsNewlyAdded = false;
                androidx.fragment.app.d.C0066d c0066dB = androidx.fragment.app.d.b(this.o.e(), this.p, fragment, true);
                if (c0066dB != null) {
                    Animation animation = c0066dB.f1609a;
                    if (animation != null) {
                        fragment.mView.startAnimation(animation);
                    } else {
                        c0066dB.f1610b.setTarget(fragment.mView);
                        c0066dB.f1610b.start();
                    }
                }
            }
        }
        if (fragment.mHiddenChanged) {
            p(fragment);
        }
    }

    void D0(int i2, boolean z) {
        androidx.fragment.app.i<?> iVar;
        if (this.o == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i2 != this.n) {
            this.n = i2;
            Iterator<Fragment> it = this.f1622c.m().iterator();
            while (it.hasNext()) {
                C0(it.next());
            }
            for (Fragment fragment : this.f1622c.k()) {
                if (fragment != null && !fragment.mIsNewlyAdded) {
                    C0(fragment);
                }
            }
            f1();
            if (this.u && (iVar = this.o) != null && this.n == 4) {
                iVar.p();
                this.u = false;
            }
        }
    }

    void E() {
        K(3);
    }

    void E0(Fragment fragment) {
        F0(fragment, this.n);
    }

    void F(boolean z) {
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    void F0(Fragment fragment, int i2) {
        Fragment fragmentX;
        ViewGroup viewGroup;
        p pVarL = this.f1622c.l(fragment.mWho);
        int i3 = 1;
        if (pVarL == null) {
            pVarL = new p(this.m, fragment);
            pVarL.r(1);
        }
        int iMin = Math.min(i2, pVarL.c());
        int i4 = fragment.mState;
        androidx.fragment.app.d.C0066d c0066dB = null;
        if (i4 <= iMin) {
            if (i4 < iMin && !this.k.isEmpty()) {
                k(fragment);
            }
            int i5 = fragment.mState;
            if (i5 != -1) {
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 == 3) {
                            }
                        }
                        if (iMin > 3) {
                            pVarL.m();
                        }
                    }
                    if (iMin > 2) {
                        pVarL.s();
                    }
                    if (iMin > 3) {
                        pVarL.m();
                    }
                }
                if (iMin > -1) {
                    pVarL.h();
                }
                if (iMin > 1) {
                    pVarL.e(this.p);
                    pVarL.a();
                    pVarL.l();
                }
                if (iMin > 2) {
                    pVarL.s();
                }
                if (iMin > 3) {
                    pVarL.m();
                }
            } else if (iMin > -1) {
                if (t0(3)) {
                    Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
                }
                Fragment fragment2 = fragment.mTarget;
                if (fragment2 != null) {
                    if (!fragment2.equals(X(fragment2.mWho))) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
                    }
                    Fragment fragment3 = fragment.mTarget;
                    if (fragment3.mState < 1) {
                        F0(fragment3, 1);
                    }
                    fragment.mTargetWho = fragment.mTarget.mWho;
                    fragment.mTarget = null;
                }
                String str = fragment.mTargetWho;
                if (str != null) {
                    Fragment fragmentX2 = X(str);
                    if (fragmentX2 == null) {
                        throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTargetWho + " that does not belong to this FragmentManager!");
                    }
                    if (fragmentX2.mState < 1) {
                        F0(fragmentX2, 1);
                    }
                }
                pVarL.b(this.o, this, this.q);
            }
            if (iMin > 0) {
                pVarL.d();
            }
            if (iMin > -1) {
                pVarL.h();
            }
            if (iMin > 1) {
                pVarL.e(this.p);
                pVarL.a();
                pVarL.l();
            }
            if (iMin > 2) {
                pVarL.s();
            }
            if (iMin > 3) {
                pVarL.m();
            }
        } else if (i4 > iMin) {
            if (i4 != 0) {
                boolean z = false;
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 4) {
                                if (iMin < 4) {
                                    pVarL.j();
                                }
                            }
                        }
                        if (iMin < 3) {
                            pVarL.t();
                        }
                    }
                    if (iMin < 2) {
                        if (t0(3)) {
                            Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                        }
                        if (fragment.mView != null && this.o.l(fragment) && fragment.mSavedViewState == null) {
                            pVarL.q();
                        }
                        View view = fragment.mView;
                        if (view != null && (viewGroup = fragment.mContainer) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.mView.clearAnimation();
                            if (!fragment.isRemovingParent()) {
                                if (this.n > -1 && !this.x && fragment.mView.getVisibility() == 0 && fragment.mPostponedAlpha >= 0.0f) {
                                    c0066dB = androidx.fragment.app.d.b(this.o.e(), this.p, fragment, false);
                                }
                                fragment.mPostponedAlpha = 0.0f;
                                ViewGroup viewGroup2 = fragment.mContainer;
                                View view2 = fragment.mView;
                                if (c0066dB != null) {
                                    fragment.setStateAfterAnimating(iMin);
                                    androidx.fragment.app.d.a(fragment, c0066dB, this.l);
                                }
                                viewGroup2.removeView(view2);
                                if (viewGroup2 != fragment.mContainer) {
                                    return;
                                }
                            }
                        }
                        if (this.k.get(fragment) == null) {
                            q(fragment);
                        } else {
                            fragment.setStateAfterAnimating(iMin);
                        }
                    }
                }
                if (iMin >= 1) {
                    i3 = iMin;
                } else {
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        z = true;
                    }
                    if (z || this.D.j(fragment)) {
                        A0(pVarL);
                    } else {
                        String str2 = fragment.mTargetWho;
                        if (str2 != null && (fragmentX = X(str2)) != null && fragmentX.getRetainInstance()) {
                            fragment.mTarget = fragmentX;
                        }
                    }
                    if (this.k.get(fragment) != null) {
                        fragment.setStateAfterAnimating(iMin);
                    } else {
                        pVarL.f(this.o, this.D);
                        i3 = iMin;
                    }
                }
                if (i3 < 0) {
                    pVarL.g(this.D);
                }
                iMin = i3;
            } else {
                i3 = iMin;
                if (i3 < 0) {
                    pVarL.g(this.D);
                }
                iMin = i3;
            }
        }
        if (fragment.mState != iMin) {
            if (t0(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + iMin + " found " + fragment.mState);
            }
            fragment.mState = iMin;
        }
    }

    boolean G(Menu menu) {
        boolean z = false;
        if (this.n < 1) {
            return false;
        }
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    void G0() {
        if (this.o == null) {
            return;
        }
        this.v = false;
        this.w = false;
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void H() {
        h1();
        D(this.r);
    }

    void H0(Fragment fragment) {
        if (fragment.mDeferStart) {
            if (this.f1621b) {
                this.y = true;
            } else {
                fragment.mDeferStart = false;
                F0(fragment, this.n);
            }
        }
    }

    void I() {
        this.v = false;
        this.w = false;
        K(4);
    }

    public void I0() {
        P(new j(null, -1, 0), false);
    }

    void J() {
        this.v = false;
        this.w = false;
        K(3);
    }

    public void J0(int i2, int i3) {
        if (i2 >= 0) {
            P(new j(null, i2, i3), false);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i2);
    }

    public boolean K0() {
        return L0(null, -1, 0);
    }

    void L() {
        this.w = true;
        K(2);
    }

    boolean M0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        int i4;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1623d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1623d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            if (str != null || i2 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f1623d.get(size2);
                    if ((str != null && str.equals(aVar.getName())) || (i2 >= 0 && i2 == aVar.t)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i3 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f1623d.get(size2);
                        if (str == null || !str.equals(aVar2.getName())) {
                            if (i2 < 0 || i2 != aVar2.t) {
                                break;
                            }
                        }
                    }
                }
                i4 = size2;
            } else {
                i4 = -1;
            }
            if (i4 == this.f1623d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1623d.size() - 1; size3 > i4; size3--) {
                arrayList.add(this.f1623d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public void N(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f1622c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f1624e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                Fragment fragment = this.f1624e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f1623d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                androidx.fragment.app.a aVar = this.f1623d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.y(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.f1620a) {
            int size3 = this.f1620a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size3; i4++) {
                    i iVar = this.f1620a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(iVar);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.o);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.p);
        if (this.q != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.q);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.n);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.v);
        printWriter.print(" mStopped=");
        printWriter.print(this.w);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.x);
        if (this.u) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.u);
        }
    }

    public void O0(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
            return;
        }
        g1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    void P(i iVar, boolean z) {
        if (!z) {
            if (this.o == null) {
                if (!this.x) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m();
        }
        synchronized (this.f1620a) {
            if (this.o == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f1620a.add(iVar);
                Y0();
            }
        }
    }

    void P0(Fragment fragment, androidx.core.os.a aVar) {
        HashSet<androidx.core.os.a> hashSet = this.k.get(fragment);
        if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
            this.k.remove(fragment);
            if (fragment.mState < 3) {
                q(fragment);
                F0(fragment, fragment.getStateAfterAnimating());
            }
        }
    }

    void Q0(Fragment fragment) {
        if (t0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            this.f1622c.p(fragment);
            if (u0(fragment)) {
                this.u = true;
            }
            fragment.mRemoving = true;
            d1(fragment);
        }
    }

    boolean R(boolean z) {
        Q(z);
        boolean z2 = false;
        while (c0(this.z, this.A)) {
            this.f1621b = true;
            try {
                R0(this.z, this.A);
                n();
                z2 = true;
            } catch (Throwable th) {
                n();
                throw th;
            }
        }
        h1();
        M();
        this.f1622c.b();
        return z2;
    }

    void S(i iVar, boolean z) {
        if (z && (this.o == null || this.x)) {
            return;
        }
        Q(z);
        if (iVar.a(this.z, this.A)) {
            this.f1621b = true;
            try {
                R0(this.z, this.A);
                n();
            } catch (Throwable th) {
                n();
                throw th;
            }
        }
        h1();
        M();
        this.f1622c.b();
    }

    void S0(Fragment fragment) {
        if (y0()) {
            if (t0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.D.i(fragment) && t0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void U0(Parcelable parcelable) {
        p pVar;
        if (parcelable == null) {
            return;
        }
        FragmentManagerState fragmentManagerState = (FragmentManagerState) parcelable;
        if (fragmentManagerState.f1593f == null) {
            return;
        }
        this.f1622c.q();
        for (FragmentState fragmentState : fragmentManagerState.f1593f) {
            if (fragmentState != null) {
                Fragment fragmentC = this.D.c(fragmentState.g);
                if (fragmentC != null) {
                    if (t0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentC);
                    }
                    pVar = new p(this.m, fragmentC, fragmentState);
                } else {
                    pVar = new p(this.m, this.o.e().getClassLoader(), i0(), fragmentState);
                }
                Fragment fragmentI = pVar.i();
                fragmentI.mFragmentManager = this;
                if (t0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentI.mWho + "): " + fragmentI);
                }
                pVar.k(this.o.e().getClassLoader());
                this.f1622c.n(pVar);
                pVar.r(this.n);
            }
        }
        for (Fragment fragment : this.D.f()) {
            if (!this.f1622c.c(fragment.mWho)) {
                if (t0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.f1593f);
                }
                F0(fragment, 1);
                fragment.mRemoving = true;
                F0(fragment, -1);
            }
        }
        this.f1622c.r(fragmentManagerState.g);
        if (fragmentManagerState.h != null) {
            this.f1623d = new ArrayList<>(fragmentManagerState.h.length);
            int i2 = 0;
            while (true) {
                BackStackState[] backStackStateArr = fragmentManagerState.h;
                if (i2 >= backStackStateArr.length) {
                    break;
                }
                androidx.fragment.app.a aVarA = backStackStateArr[i2].a(this);
                if (t0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i2 + " (index " + aVarA.t + "): " + aVarA);
                    PrintWriter printWriter = new PrintWriter(new a.h.k.b("FragmentManager"));
                    aVarA.z("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1623d.add(aVarA);
                i2++;
            }
        } else {
            this.f1623d = null;
        }
        this.i.set(fragmentManagerState.i);
        String str = fragmentManagerState.j;
        if (str != null) {
            Fragment fragmentX = X(str);
            this.r = fragmentX;
            D(fragmentX);
        }
    }

    public boolean V() {
        boolean zR = R(true);
        b0();
        return zR;
    }

    Parcelable W0() {
        int size;
        b0();
        O();
        R(true);
        this.v = true;
        ArrayList<FragmentState> arrayListS = this.f1622c.s();
        BackStackState[] backStackStateArr = null;
        if (arrayListS.isEmpty()) {
            if (t0(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> arrayListT = this.f1622c.t();
        ArrayList<androidx.fragment.app.a> arrayList = this.f1623d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            backStackStateArr = new BackStackState[size];
            for (int i2 = 0; i2 < size; i2++) {
                backStackStateArr[i2] = new BackStackState(this.f1623d.get(i2));
                if (t0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i2 + ": " + this.f1623d.get(i2));
                }
            }
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.f1593f = arrayListS;
        fragmentManagerState.g = arrayListT;
        fragmentManagerState.h = backStackStateArr;
        fragmentManagerState.i = this.i.get();
        Fragment fragment = this.r;
        if (fragment != null) {
            fragmentManagerState.j = fragment.mWho;
        }
        return fragmentManagerState;
    }

    Fragment X(String str) {
        return this.f1622c.f(str);
    }

    public Fragment.SavedState X0(Fragment fragment) {
        p pVarL = this.f1622c.l(fragment.mWho);
        if (pVarL != null && pVarL.i().equals(fragment)) {
            return pVarL.o();
        }
        g1(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        throw null;
    }

    public Fragment Y(int i2) {
        return this.f1622c.g(i2);
    }

    void Y0() {
        synchronized (this.f1620a) {
            ArrayList<k> arrayList = this.C;
            boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z2 = this.f1620a.size() == 1;
            if (z || z2) {
                this.o.f().removeCallbacks(this.E);
                this.o.f().post(this.E);
                h1();
            }
        }
    }

    public Fragment Z(String str) {
        return this.f1622c.h(str);
    }

    void Z0(Fragment fragment, boolean z) {
        ViewGroup viewGroupH0 = h0(fragment);
        if (viewGroupH0 == null || !(viewGroupH0 instanceof androidx.fragment.app.f)) {
            return;
        }
        ((androidx.fragment.app.f) viewGroupH0).setDrawDisappearingViewsLast(!z);
    }

    Fragment a0(String str) {
        return this.f1622c.i(str);
    }

    public void a1(androidx.fragment.app.h hVar) {
        this.s = hVar;
    }

    void b(androidx.fragment.app.a aVar) {
        if (this.f1623d == null) {
            this.f1623d = new ArrayList<>();
        }
        this.f1623d.add(aVar);
    }

    void b1(Fragment fragment, androidx.lifecycle.g.b bVar) {
        if (fragment.equals(X(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void c(Fragment fragment, androidx.core.os.a aVar) {
        if (this.k.get(fragment) == null) {
            this.k.put(fragment, new HashSet<>());
        }
        this.k.get(fragment).add(aVar);
    }

    void c1(Fragment fragment) {
        if (fragment == null || (fragment.equals(X(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.r;
            this.r = fragment;
            D(fragment2);
            D(this.r);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void d(Fragment fragment) {
        if (t0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        z0(fragment);
        if (fragment.mDetached) {
            return;
        }
        this.f1622c.a(fragment);
        fragment.mRemoving = false;
        if (fragment.mView == null) {
            fragment.mHiddenChanged = false;
        }
        if (u0(fragment)) {
            this.u = true;
        }
    }

    public f d0(int i2) {
        return this.f1623d.get(i2);
    }

    public void e(h hVar) {
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        this.j.add(hVar);
    }

    public int e0() {
        ArrayList<androidx.fragment.app.a> arrayList = this.f1623d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    void e1(Fragment fragment) {
        if (t0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    void f(Fragment fragment) {
        if (y0()) {
            if (t0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else if (this.D.a(fragment) && t0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    int g() {
        return this.i.getAndIncrement();
    }

    public Fragment g0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentX = X(string);
        if (fragmentX != null) {
            return fragmentX;
        }
        g1(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void h(androidx.fragment.app.i<?> iVar, androidx.fragment.app.e eVar, Fragment fragment) {
        androidx.lifecycle.k kVar;
        if (this.o != null) {
            throw new IllegalStateException("Already attached");
        }
        this.o = iVar;
        this.p = eVar;
        this.q = fragment;
        if (fragment != null) {
            h1();
        }
        if (iVar instanceof androidx.activity.c) {
            androidx.activity.c cVar = (androidx.activity.c) iVar;
            OnBackPressedDispatcher onBackPressedDispatcher = cVar.getOnBackPressedDispatcher();
            this.g = onBackPressedDispatcher;
            if (fragment != null) {
                kVar = cVar;
                kVar = fragment;
            }
            kVar = cVar;
            onBackPressedDispatcher.a(kVar, this.h);
        }
        if (fragment != null) {
            this.D = fragment.mFragmentManager.f0(fragment);
        } else if (iVar instanceof a0) {
            this.D = n.e(((a0) iVar).getViewModelStore());
        } else {
            this.D = new n(false);
        }
    }

    void i(Fragment fragment) {
        if (t0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f1622c.a(fragment);
            if (t0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (u0(fragment)) {
                this.u = true;
            }
        }
    }

    public androidx.fragment.app.h i0() {
        androidx.fragment.app.h hVar = this.s;
        if (hVar != null) {
            return hVar;
        }
        Fragment fragment = this.q;
        return fragment != null ? fragment.mFragmentManager.i0() : this.t;
    }

    public s j() {
        return new androidx.fragment.app.a(this);
    }

    public List<Fragment> j0() {
        return this.f1622c.m();
    }

    LayoutInflater.Factory2 k0() {
        return this.f1625f;
    }

    boolean l() {
        boolean zU0 = false;
        for (Fragment fragment : this.f1622c.k()) {
            if (fragment != null) {
                zU0 = u0(fragment);
            }
            if (zU0) {
                return true;
            }
        }
        return false;
    }

    androidx.fragment.app.k l0() {
        return this.m;
    }

    Fragment m0() {
        return this.q;
    }

    public Fragment n0() {
        return this.r;
    }

    void o(androidx.fragment.app.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.B(z3);
        } else {
            aVar.A();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2) {
            t.C(this, arrayList, arrayList2, 0, 1, true, this.l);
        }
        if (z3) {
            D0(this.n, true);
        }
        for (Fragment fragment : this.f1622c.k()) {
            if (fragment != null && fragment.mView != null && fragment.mIsNewlyAdded && aVar.D(fragment.mContainerId)) {
                float f2 = fragment.mPostponedAlpha;
                if (f2 > 0.0f) {
                    fragment.mView.setAlpha(f2);
                }
                if (z3) {
                    fragment.mPostponedAlpha = 0.0f;
                } else {
                    fragment.mPostponedAlpha = -1.0f;
                    fragment.mIsNewlyAdded = false;
                }
            }
        }
    }

    z p0(Fragment fragment) {
        return this.D.g(fragment);
    }

    void q0() {
        R(true);
        if (this.h.isEnabled()) {
            K0();
        } else {
            this.g.c();
        }
    }

    void r(Fragment fragment) {
        if (t0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (t0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f1622c.p(fragment);
            if (u0(fragment)) {
                this.u = true;
            }
            d1(fragment);
        }
    }

    void r0(Fragment fragment) {
        if (t0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        d1(fragment);
    }

    void s() {
        this.v = false;
        this.w = false;
        K(2);
    }

    public boolean s0() {
        return this.x;
    }

    void t(Configuration configuration) {
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.q;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.q)));
            sb.append("}");
        } else {
            androidx.fragment.app.i<?> iVar = this.o;
            if (iVar != null) {
                sb.append(iVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.o)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    boolean u(MenuItem menuItem) {
        if (this.n < 1) {
            return false;
        }
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void v() {
        this.v = false;
        this.w = false;
        K(1);
    }

    boolean v0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    boolean w(Menu menu, MenuInflater menuInflater) {
        if (this.n < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null && v0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.f1624e != null) {
            for (int i2 = 0; i2 < this.f1624e.size(); i2++) {
                Fragment fragment2 = this.f1624e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f1624e = arrayList;
        return z;
    }

    boolean w0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        l lVar = fragment.mFragmentManager;
        return fragment.equals(lVar.n0()) && w0(lVar.q);
    }

    void x() {
        this.x = true;
        R(true);
        O();
        K(-1);
        this.o = null;
        this.p = null;
        this.q = null;
        if (this.g != null) {
            this.h.remove();
            this.g = null;
        }
    }

    boolean x0(int i2) {
        return this.n >= i2;
    }

    void y() {
        K(1);
    }

    public boolean y0() {
        return this.v || this.w;
    }

    void z() {
        for (Fragment fragment : this.f1622c.m()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    void z0(Fragment fragment) {
        if (this.f1622c.c(fragment.mWho)) {
            return;
        }
        p pVar = new p(this.m, fragment);
        pVar.k(this.o.e().getClassLoader());
        this.f1622c.n(pVar);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                f(fragment);
            } else {
                S0(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        pVar.r(this.n);
        if (t0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }
}
