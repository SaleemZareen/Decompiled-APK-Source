package androidx.fragment.app;

import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends s implements l.f, l.i {
    final l r;
    boolean s;
    int t;

    /* JADX WARN: Illegal instructions before constructor call */
    a(l lVar) {
        h hVarI0 = lVar.i0();
        i<?> iVar = lVar.o;
        super(hVarI0, iVar != null ? iVar.e().getClassLoader() : null);
        this.t = -1;
        this.r = lVar;
    }

    private static boolean F(s.a aVar) {
        Fragment fragment = aVar.f1667b;
        return (fragment == null || !fragment.mAdded || fragment.mView == null || fragment.mDetached || fragment.mHidden || !fragment.isPostponed()) ? false : true;
    }

    void A() {
        int size = this.f1660a.size();
        for (int i = 0; i < size; i++) {
            s.a aVar = this.f1660a.get(i);
            Fragment fragment = aVar.f1667b;
            if (fragment != null) {
                fragment.setNextTransition(this.f1665f);
            }
            switch (aVar.f1666a) {
                case 1:
                    fragment.setNextAnim(aVar.f1668c);
                    this.r.Z0(fragment, false);
                    this.r.d(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1666a);
                case 3:
                    fragment.setNextAnim(aVar.f1669d);
                    this.r.Q0(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(aVar.f1669d);
                    this.r.r0(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(aVar.f1668c);
                    this.r.Z0(fragment, false);
                    this.r.e1(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(aVar.f1669d);
                    this.r.r(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(aVar.f1668c);
                    this.r.Z0(fragment, false);
                    this.r.i(fragment);
                    break;
                case 8:
                    this.r.c1(fragment);
                    break;
                case 9:
                    this.r.c1(null);
                    break;
                case 10:
                    this.r.b1(fragment, aVar.h);
                    break;
            }
            if (!this.p && aVar.f1666a != 1 && fragment != null) {
                this.r.C0(fragment);
            }
        }
        if (this.p) {
            return;
        }
        l lVar = this.r;
        lVar.D0(lVar.n, true);
    }

    void B(boolean z) {
        for (int size = this.f1660a.size() - 1; size >= 0; size--) {
            s.a aVar = this.f1660a.get(size);
            Fragment fragment = aVar.f1667b;
            if (fragment != null) {
                fragment.setNextTransition(l.V0(this.f1665f));
            }
            switch (aVar.f1666a) {
                case 1:
                    fragment.setNextAnim(aVar.f1671f);
                    this.r.Z0(fragment, true);
                    this.r.Q0(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1666a);
                case 3:
                    fragment.setNextAnim(aVar.f1670e);
                    this.r.d(fragment);
                    break;
                case 4:
                    fragment.setNextAnim(aVar.f1670e);
                    this.r.e1(fragment);
                    break;
                case 5:
                    fragment.setNextAnim(aVar.f1671f);
                    this.r.Z0(fragment, true);
                    this.r.r0(fragment);
                    break;
                case 6:
                    fragment.setNextAnim(aVar.f1670e);
                    this.r.i(fragment);
                    break;
                case 7:
                    fragment.setNextAnim(aVar.f1671f);
                    this.r.Z0(fragment, true);
                    this.r.r(fragment);
                    break;
                case 8:
                    this.r.c1(null);
                    break;
                case 9:
                    this.r.c1(fragment);
                    break;
                case 10:
                    this.r.b1(fragment, aVar.g);
                    break;
            }
            if (!this.p && aVar.f1666a != 3 && fragment != null) {
                this.r.C0(fragment);
            }
        }
        if (this.p || !z) {
            return;
        }
        l lVar = this.r;
        lVar.D0(lVar.n, true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    Fragment C(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.f1660a.size()) {
            s.a aVar = this.f1660a.get(i);
            int i2 = aVar.f1666a;
            if (i2 == 1) {
                arrayList.add(aVar.f1667b);
            } else if (i2 == 2) {
                Fragment fragment3 = aVar.f1667b;
                int i3 = fragment3.mContainerId;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i3) {
                        if (fragment4 == fragment3) {
                            z = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f1660a.add(i, new s.a(9, fragment4));
                                i++;
                                fragment2 = null;
                            }
                            s.a aVar2 = new s.a(3, fragment4);
                            aVar2.f1668c = aVar.f1668c;
                            aVar2.f1670e = aVar.f1670e;
                            aVar2.f1669d = aVar.f1669d;
                            aVar2.f1671f = aVar.f1671f;
                            this.f1660a.add(i, aVar2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z) {
                    this.f1660a.remove(i);
                    i--;
                } else {
                    aVar.f1666a = 1;
                    arrayList.add(fragment3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(aVar.f1667b);
                Fragment fragment5 = aVar.f1667b;
                if (fragment5 == fragment2) {
                    this.f1660a.add(i, new s.a(9, fragment5));
                    i++;
                    fragment2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(aVar.f1667b);
            } else if (i2 == 8) {
                this.f1660a.add(i, new s.a(9, fragment2));
                i++;
                fragment2 = aVar.f1667b;
            }
            i++;
        }
        return fragment2;
    }

    boolean D(int i) {
        int size = this.f1660a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.f1660a.get(i2).f1667b;
            int i3 = fragment != null ? fragment.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    boolean E(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.f1660a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.f1660a.get(i4).f1667b;
            int i5 = fragment != null ? fragment.mContainerId : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.f1660a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.f1660a.get(i7).f1667b;
                        if ((fragment2 != null ? fragment2.mContainerId : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    boolean G() {
        for (int i = 0; i < this.f1660a.size(); i++) {
            if (F(this.f1660a.get(i))) {
                return true;
            }
        }
        return false;
    }

    public void H() {
        if (this.q != null) {
            for (int i = 0; i < this.q.size(); i++) {
                this.q.get(i).run();
            }
            this.q = null;
        }
    }

    void I(Fragment.e eVar) {
        for (int i = 0; i < this.f1660a.size(); i++) {
            s.a aVar = this.f1660a.get(i);
            if (F(aVar)) {
                aVar.f1667b.setOnStartEnterTransitionListener(eVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment J(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f1660a.size() - 1; size >= 0; size--) {
            s.a aVar = this.f1660a.get(size);
            int i = aVar.f1666a;
            if (i == 1) {
                arrayList.remove(aVar.f1667b);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(aVar.f1667b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f1667b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f1667b;
                        break;
                    case 10:
                        aVar.h = aVar.g;
                        break;
                }
            } else {
                arrayList.add(aVar.f1667b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.l.i
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (l.t0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.r.b(this);
        return true;
    }

    @Override // androidx.fragment.app.l.f
    public int c() {
        return this.t;
    }

    @Override // androidx.fragment.app.l.f
    public String getName() {
        return this.i;
    }

    @Override // androidx.fragment.app.s
    public int j() {
        return x(false);
    }

    @Override // androidx.fragment.app.s
    public int k() {
        return x(true);
    }

    @Override // androidx.fragment.app.s
    public void l() {
        o();
        this.r.S(this, false);
    }

    @Override // androidx.fragment.app.s
    public void m() {
        o();
        this.r.S(this, true);
    }

    @Override // androidx.fragment.app.s
    public s n(Fragment fragment) {
        l lVar = fragment.mFragmentManager;
        if (lVar == null || lVar == this.r) {
            super.n(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.s
    void p(int i, Fragment fragment, String str, int i2) {
        super.p(i, fragment, str, i2);
        fragment.mFragmentManager = this.r;
    }

    @Override // androidx.fragment.app.s
    public s q(Fragment fragment) {
        l lVar = fragment.mFragmentManager;
        if (lVar == null || lVar == this.r) {
            super.q(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.s
    public s t(Fragment fragment, androidx.lifecycle.g.b bVar) {
        if (fragment.mFragmentManager != this.r) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.r);
        }
        androidx.lifecycle.g.b bVar2 = androidx.lifecycle.g.b.CREATED;
        if (bVar.a(bVar2)) {
            super.t(fragment, bVar);
            return this;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle below " + bVar2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.t >= 0) {
            sb.append(" #");
            sb.append(this.t);
        }
        if (this.i != null) {
            sb.append(" ");
            sb.append(this.i);
        }
        sb.append("}");
        return sb.toString();
    }

    void w(int i) {
        if (this.g) {
            if (l.t0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.f1660a.size();
            for (int i2 = 0; i2 < size; i2++) {
                s.a aVar = this.f1660a.get(i2);
                Fragment fragment = aVar.f1667b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                    if (l.t0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f1667b + " to " + aVar.f1667b.mBackStackNesting);
                    }
                }
            }
        }
    }

    int x(boolean z) {
        if (this.s) {
            throw new IllegalStateException("commit already called");
        }
        if (l.t0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new a.h.k.b("FragmentManager"));
            y("  ", printWriter);
            printWriter.close();
        }
        this.s = true;
        if (this.g) {
            this.t = this.r.g();
        } else {
            this.t = -1;
        }
        this.r.P(this, z);
        return this.t;
    }

    public void y(String str, PrintWriter printWriter) {
        z(str, printWriter, true);
    }

    public void z(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.i);
            printWriter.print(" mIndex=");
            printWriter.print(this.t);
            printWriter.print(" mCommitted=");
            printWriter.println(this.s);
            if (this.f1665f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f1665f));
            }
            if (this.f1661b != 0 || this.f1662c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1661b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1662c));
            }
            if (this.f1663d != 0 || this.f1664e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1663d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1664e));
            }
            if (this.j != 0 || this.k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.k);
            }
            if (this.l != 0 || this.m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.m);
            }
        }
        if (this.f1660a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f1660a.size();
        for (int i = 0; i < size; i++) {
            s.a aVar = this.f1660a.get(i);
            switch (aVar.f1666a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f1666a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f1667b);
            if (z) {
                if (aVar.f1668c != 0 || aVar.f1669d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1668c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1669d));
                }
                if (aVar.f1670e != 0 || aVar.f1671f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1670e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1671f));
                }
            }
        }
    }
}
