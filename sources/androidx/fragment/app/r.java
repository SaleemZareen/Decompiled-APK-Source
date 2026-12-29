package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: FragmentStore.java */
/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Fragment> f1658a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, p> f1659b = new HashMap<>();

    r() {
    }

    void a(Fragment fragment) {
        if (this.f1658a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f1658a) {
            this.f1658a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f1659b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f1659b.containsKey(str);
    }

    void d(int i) {
        Iterator<Fragment> it = this.f1658a.iterator();
        while (it.hasNext()) {
            p pVar = this.f1659b.get(it.next().mWho);
            if (pVar != null) {
                pVar.r(i);
            }
        }
        for (p pVar2 : this.f1659b.values()) {
            if (pVar2 != null) {
                pVar2.r(i);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f1659b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (p pVar : this.f1659b.values()) {
                printWriter.print(str);
                if (pVar != null) {
                    Fragment fragmentI = pVar.i();
                    printWriter.println(fragmentI);
                    fragmentI.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f1658a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                Fragment fragment = this.f1658a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        p pVar = this.f1659b.get(str);
        if (pVar != null) {
            return pVar.i();
        }
        return null;
    }

    Fragment g(int i) {
        for (int size = this.f1658a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f1658a.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (p pVar : this.f1659b.values()) {
            if (pVar != null) {
                Fragment fragmentI = pVar.i();
                if (fragmentI.mFragmentId == i) {
                    return fragmentI;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f1658a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f1658a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (p pVar : this.f1659b.values()) {
            if (pVar != null) {
                Fragment fragmentI = pVar.i();
                if (str.equals(fragmentI.mTag)) {
                    return fragmentI;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (p pVar : this.f1659b.values()) {
            if (pVar != null && (fragmentFindFragmentByWho = pVar.i().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    Fragment j(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        View view = fragment.mView;
        if (viewGroup != null && view != null) {
            for (int iIndexOf = this.f1658a.indexOf(fragment) - 1; iIndexOf >= 0; iIndexOf--) {
                Fragment fragment2 = this.f1658a.get(iIndexOf);
                if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    List<Fragment> k() {
        ArrayList arrayList = new ArrayList();
        for (p pVar : this.f1659b.values()) {
            if (pVar != null) {
                arrayList.add(pVar.i());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    p l(String str) {
        return this.f1659b.get(str);
    }

    List<Fragment> m() {
        ArrayList arrayList;
        if (this.f1658a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f1658a) {
            arrayList = new ArrayList(this.f1658a);
        }
        return arrayList;
    }

    void n(p pVar) {
        this.f1659b.put(pVar.i().mWho, pVar);
    }

    void o(p pVar) {
        Fragment fragmentI = pVar.i();
        for (p pVar2 : this.f1659b.values()) {
            if (pVar2 != null) {
                Fragment fragmentI2 = pVar2.i();
                if (fragmentI.mWho.equals(fragmentI2.mTargetWho)) {
                    fragmentI2.mTarget = fragmentI;
                    fragmentI2.mTargetWho = null;
                }
            }
        }
        this.f1659b.put(fragmentI.mWho, null);
        String str = fragmentI.mTargetWho;
        if (str != null) {
            fragmentI.mTarget = f(str);
        }
    }

    void p(Fragment fragment) {
        synchronized (this.f1658a) {
            this.f1658a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void q() {
        this.f1659b.clear();
    }

    void r(List<String> list) {
        this.f1658a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (l.t0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    ArrayList<FragmentState> s() {
        ArrayList<FragmentState> arrayList = new ArrayList<>(this.f1659b.size());
        for (p pVar : this.f1659b.values()) {
            if (pVar != null) {
                Fragment fragmentI = pVar.i();
                FragmentState fragmentStateP = pVar.p();
                arrayList.add(fragmentStateP);
                if (l.t0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentI + ": " + fragmentStateP.r);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> t() {
        synchronized (this.f1658a) {
            if (this.f1658a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f1658a.size());
            for (Fragment fragment : this.f1658a) {
                arrayList.add(fragment.mWho);
                if (l.t0(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                }
            }
            return arrayList;
        }
    }
}
