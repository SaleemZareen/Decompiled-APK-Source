package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: FragmentTransition.java */
/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f1672a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v f1673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v f1674c;

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g f1675f;
        final /* synthetic */ Fragment g;
        final /* synthetic */ androidx.core.os.a h;

        a(g gVar, Fragment fragment, androidx.core.os.a aVar) {
            this.f1675f = gVar;
            this.g = fragment;
            this.h = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1675f.a(this.g, this.h);
        }
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f1676f;

        b(ArrayList arrayList) {
            this.f1676f = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.B(this.f1676f, 4);
        }
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ g f1677f;
        final /* synthetic */ Fragment g;
        final /* synthetic */ androidx.core.os.a h;

        c(g gVar, Fragment fragment, androidx.core.os.a aVar) {
            this.f1677f = gVar;
            this.g = fragment;
            this.h = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1677f.a(this.g, this.h);
        }
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f1678f;
        final /* synthetic */ v g;
        final /* synthetic */ View h;
        final /* synthetic */ Fragment i;
        final /* synthetic */ ArrayList j;
        final /* synthetic */ ArrayList k;
        final /* synthetic */ ArrayList l;
        final /* synthetic */ Object m;

        d(Object obj, v vVar, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
            this.f1678f = obj;
            this.g = vVar;
            this.h = view;
            this.i = fragment;
            this.j = arrayList;
            this.k = arrayList2;
            this.l = arrayList3;
            this.m = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj = this.f1678f;
            if (obj != null) {
                this.g.p(obj, this.h);
                this.k.addAll(t.k(this.g, this.f1678f, this.i, this.j, this.h));
            }
            if (this.l != null) {
                if (this.m != null) {
                    ArrayList<View> arrayList = new ArrayList<>();
                    arrayList.add(this.h);
                    this.g.q(this.m, this.l, arrayList);
                }
                this.l.clear();
                this.l.add(this.h);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class e implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Fragment f1679f;
        final /* synthetic */ Fragment g;
        final /* synthetic */ boolean h;
        final /* synthetic */ a.e.a i;
        final /* synthetic */ View j;
        final /* synthetic */ v k;
        final /* synthetic */ Rect l;

        e(Fragment fragment, Fragment fragment2, boolean z, a.e.a aVar, View view, v vVar, Rect rect) {
            this.f1679f = fragment;
            this.g = fragment2;
            this.h = z;
            this.i = aVar;
            this.j = view;
            this.k = vVar;
            this.l = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.f(this.f1679f, this.g, this.h, this.i, false);
            View view = this.j;
            if (view != null) {
                this.k.k(view, this.l);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class f implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ v f1680f;
        final /* synthetic */ a.e.a g;
        final /* synthetic */ Object h;
        final /* synthetic */ h i;
        final /* synthetic */ ArrayList j;
        final /* synthetic */ View k;
        final /* synthetic */ Fragment l;
        final /* synthetic */ Fragment m;
        final /* synthetic */ boolean n;
        final /* synthetic */ ArrayList o;
        final /* synthetic */ Object p;
        final /* synthetic */ Rect q;

        f(v vVar, a.e.a aVar, Object obj, h hVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z, ArrayList arrayList2, Object obj2, Rect rect) {
            this.f1680f = vVar;
            this.g = aVar;
            this.h = obj;
            this.i = hVar;
            this.j = arrayList;
            this.k = view;
            this.l = fragment;
            this.m = fragment2;
            this.n = z;
            this.o = arrayList2;
            this.p = obj2;
            this.q = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.e.a<String, View> aVarH = t.h(this.f1680f, this.g, this.h, this.i);
            if (aVarH != null) {
                this.j.addAll(aVarH.values());
                this.j.add(this.k);
            }
            t.f(this.l, this.m, this.n, aVarH, false);
            Object obj = this.h;
            if (obj != null) {
                this.f1680f.A(obj, this.o, this.j);
                View viewT = t.t(aVarH, this.i, this.p, this.n);
                if (viewT != null) {
                    this.f1680f.k(viewT, this.q);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    interface g {
        void a(Fragment fragment, androidx.core.os.a aVar);

        void b(Fragment fragment, androidx.core.os.a aVar);
    }

    /* JADX INFO: compiled from: FragmentTransition.java */
    static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Fragment f1681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.fragment.app.a f1683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fragment f1684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1685e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.fragment.app.a f1686f;

        h() {
        }
    }

    static {
        f1673b = Build.VERSION.SDK_INT >= 21 ? new u() : null;
        f1674c = x();
    }

    private static void A(v vVar, Object obj, Object obj2, a.e.a<String, View> aVar, boolean z, androidx.fragment.app.a aVar2) {
        ArrayList<String> arrayList = aVar2.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = aVar.get(z ? aVar2.o.get(0) : aVar2.n.get(0));
        vVar.v(obj, view);
        if (obj2 != null) {
            vVar.v(obj2, view);
        }
    }

    static void B(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    static void C(l lVar, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, boolean z, g gVar) {
        if (lVar.n < 1) {
            return;
        }
        SparseArray sparseArray = new SparseArray();
        for (int i3 = i; i3 < i2; i3++) {
            androidx.fragment.app.a aVar = arrayList.get(i3);
            if (arrayList2.get(i3).booleanValue()) {
                e(aVar, sparseArray, z);
            } else {
                c(aVar, sparseArray, z);
            }
        }
        if (sparseArray.size() != 0) {
            View view = new View(lVar.o.e());
            int size = sparseArray.size();
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = sparseArray.keyAt(i4);
                a.e.a<String, String> aVarD = d(iKeyAt, arrayList, arrayList2, i, i2);
                h hVar = (h) sparseArray.valueAt(i4);
                if (z) {
                    o(lVar, iKeyAt, hVar, view, aVarD, gVar);
                } else {
                    n(lVar, iKeyAt, hVar, view, aVarD, gVar);
                }
            }
        }
    }

    private static void a(ArrayList<View> arrayList, a.e.a<String, View> aVar, Collection<String> collection) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewM = aVar.m(size);
            if (collection.contains(a.h.l.u.K(viewM))) {
                arrayList.add(viewM);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x006e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0070  */
    /* JADX WARN: Code duplicated, block: B:64:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0081  */
    /* JADX WARN: Code duplicated, block: B:66:0x0084  */
    /* JADX WARN: Code duplicated, block: B:70:0x008c  */
    /* JADX WARN: Code duplicated, block: B:71:0x008e  */
    private static void b(androidx.fragment.app.a aVar, s.a aVar2, SparseArray<h> sparseArray, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        View view;
        boolean z7;
        Fragment fragment = aVar2.f1667b;
        if (fragment == null || (i = fragment.mContainerId) == 0) {
            return;
        }
        int i2 = z ? f1672a[aVar2.f1666a] : aVar2.f1666a;
        boolean z8 = false;
        if (i2 == 1) {
            if (z2) {
                z3 = fragment.mIsNewlyAdded;
            } else if (!fragment.mAdded || fragment.mHidden) {
                z3 = false;
            } else {
                z3 = true;
            }
            z8 = z3;
            z4 = true;
            z6 = false;
            z5 = false;
        } else if (i2 == 3) {
            if (z2 ? !fragment.mAdded || fragment.mHidden : fragment.mAdded || (view = fragment.mView) == null || view.getVisibility() != 0 || fragment.mPostponedAlpha < 0.0f) {
                z7 = false;
            } else {
                z7 = true;
            }
            z5 = z7;
            z4 = false;
            z6 = true;
        } else if (i2 != 4) {
            if (i2 != 5) {
                if (i2 != 6) {
                    if (i2 != 7) {
                        z4 = false;
                    } else {
                        if (z2) {
                            z3 = fragment.mIsNewlyAdded;
                        } else {
                            if (fragment.mAdded) {
                            }
                            z3 = false;
                        }
                        z8 = z3;
                        z4 = true;
                    }
                }
                if (z2) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                z5 = z7;
                z4 = false;
                z6 = true;
            } else {
                if (!z2) {
                    z3 = fragment.mHidden;
                } else if (fragment.mHiddenChanged && !fragment.mHidden && fragment.mAdded) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z8 = z3;
                z4 = true;
            }
            z6 = false;
            z5 = false;
        } else {
            if (!z2 ? !(!fragment.mAdded || fragment.mHidden) : fragment.mHiddenChanged && fragment.mAdded && fragment.mHidden) {
                z7 = false;
            } else {
                z7 = true;
            }
            z5 = z7;
            z4 = false;
            z6 = true;
        }
        h hVarP = sparseArray.get(i);
        if (z8) {
            hVarP = p(hVarP, sparseArray, i);
            hVarP.f1681a = fragment;
            hVarP.f1682b = z;
            hVarP.f1683c = aVar;
        }
        if (!z2 && z4) {
            if (hVarP != null && hVarP.f1684d == fragment) {
                hVarP.f1684d = null;
            }
            l lVar = aVar.r;
            if (fragment.mState < 1 && lVar.n >= 1 && !aVar.p) {
                lVar.z0(fragment);
                lVar.F0(fragment, 1);
            }
        }
        if (z5 && (hVarP == null || hVarP.f1684d == null)) {
            hVarP = p(hVarP, sparseArray, i);
            hVarP.f1684d = fragment;
            hVarP.f1685e = z;
            hVarP.f1686f = aVar;
        }
        if (z2 || !z6 || hVarP == null || hVarP.f1681a != fragment) {
            return;
        }
        hVarP.f1681a = null;
    }

    public static void c(androidx.fragment.app.a aVar, SparseArray<h> sparseArray, boolean z) {
        int size = aVar.f1660a.size();
        for (int i = 0; i < size; i++) {
            b(aVar, aVar.f1660a.get(i), sparseArray, false, z);
        }
    }

    private static a.e.a<String, String> d(int i, ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        a.e.a<String, String> aVar = new a.e.a<>();
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            androidx.fragment.app.a aVar2 = arrayList.get(i4);
            if (aVar2.D(i)) {
                boolean zBooleanValue = arrayList2.get(i4).booleanValue();
                ArrayList<String> arrayList5 = aVar2.n;
                if (arrayList5 != null) {
                    int size = arrayList5.size();
                    if (zBooleanValue) {
                        arrayList3 = aVar2.n;
                        arrayList4 = aVar2.o;
                    } else {
                        ArrayList<String> arrayList6 = aVar2.n;
                        arrayList3 = aVar2.o;
                        arrayList4 = arrayList6;
                    }
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = arrayList4.get(i5);
                        String str2 = arrayList3.get(i5);
                        String strRemove = aVar.remove(str2);
                        if (strRemove != null) {
                            aVar.put(str, strRemove);
                        } else {
                            aVar.put(str, str2);
                        }
                    }
                }
            }
        }
        return aVar;
    }

    public static void e(androidx.fragment.app.a aVar, SparseArray<h> sparseArray, boolean z) {
        if (aVar.r.p.c()) {
            for (int size = aVar.f1660a.size() - 1; size >= 0; size--) {
                b(aVar, aVar.f1660a.get(size), sparseArray, true, z);
            }
        }
    }

    static void f(Fragment fragment, Fragment fragment2, boolean z, a.e.a<String, View> aVar, boolean z2) {
        androidx.core.app.m enterTransitionCallback = z ? fragment2.getEnterTransitionCallback() : fragment.getEnterTransitionCallback();
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = aVar == null ? 0 : aVar.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(aVar.i(i));
                arrayList.add(aVar.m(i));
            }
            if (z2) {
                enterTransitionCallback.f(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.e(arrayList2, arrayList, null);
            }
        }
    }

    private static boolean g(v vVar, List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!vVar.e(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    static a.e.a<String, View> h(v vVar, a.e.a<String, String> aVar, Object obj, h hVar) {
        androidx.core.app.m enterTransitionCallback;
        ArrayList<String> arrayList;
        String strQ;
        Fragment fragment = hVar.f1681a;
        View view = fragment.getView();
        if (aVar.isEmpty() || obj == null || view == null) {
            aVar.clear();
            return null;
        }
        a.e.a<String, View> aVar2 = new a.e.a<>();
        vVar.j(aVar2, view);
        androidx.fragment.app.a aVar3 = hVar.f1683c;
        if (hVar.f1682b) {
            enterTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = aVar3.n;
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = aVar3.o;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
            aVar2.o(aVar.values());
        }
        if (enterTransitionCallback != null) {
            enterTransitionCallback.c(arrayList, aVar2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view2 = aVar2.get(str);
                if (view2 == null) {
                    String strQ2 = q(aVar, str);
                    if (strQ2 != null) {
                        aVar.remove(strQ2);
                    }
                } else if (!str.equals(a.h.l.u.K(view2)) && (strQ = q(aVar, str)) != null) {
                    aVar.put(strQ, a.h.l.u.K(view2));
                }
            }
        } else {
            y(aVar, aVar2);
        }
        return aVar2;
    }

    private static a.e.a<String, View> i(v vVar, a.e.a<String, String> aVar, Object obj, h hVar) {
        androidx.core.app.m exitTransitionCallback;
        ArrayList<String> arrayList;
        if (aVar.isEmpty() || obj == null) {
            aVar.clear();
            return null;
        }
        Fragment fragment = hVar.f1684d;
        a.e.a<String, View> aVar2 = new a.e.a<>();
        vVar.j(aVar2, fragment.requireView());
        androidx.fragment.app.a aVar3 = hVar.f1686f;
        if (hVar.f1685e) {
            exitTransitionCallback = fragment.getEnterTransitionCallback();
            arrayList = aVar3.o;
        } else {
            exitTransitionCallback = fragment.getExitTransitionCallback();
            arrayList = aVar3.n;
        }
        if (arrayList != null) {
            aVar2.o(arrayList);
        }
        if (exitTransitionCallback != null) {
            exitTransitionCallback.c(arrayList, aVar2);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                String str = arrayList.get(size);
                View view = aVar2.get(str);
                if (view == null) {
                    aVar.remove(str);
                } else if (!str.equals(a.h.l.u.K(view))) {
                    aVar.put(a.h.l.u.K(view), aVar.remove(str));
                }
            }
        } else {
            aVar.o(aVar2.keySet());
        }
        return aVar2;
    }

    private static v j(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object exitTransition = fragment.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fragment.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = fragment.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (fragment2 != null) {
            Object enterTransition = fragment2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fragment2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = fragment2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        v vVar = f1673b;
        if (vVar != null && g(vVar, arrayList)) {
            return vVar;
        }
        v vVar2 = f1674c;
        if (vVar2 != null && g(vVar2, arrayList)) {
            return vVar2;
        }
        if (vVar == null && vVar2 == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    static ArrayList<View> k(v vVar, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        View view2 = fragment.getView();
        if (view2 != null) {
            vVar.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        vVar.b(obj, arrayList2);
        return arrayList2;
    }

    private static Object l(v vVar, ViewGroup viewGroup, View view, a.e.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        Rect rect;
        Fragment fragment = hVar.f1681a;
        Fragment fragment2 = hVar.f1684d;
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = hVar.f1682b;
        Object objU = aVar.isEmpty() ? null : u(vVar, fragment, fragment2, z);
        a.e.a<String, View> aVarI = i(vVar, aVar, objU, hVar);
        if (aVar.isEmpty()) {
            obj3 = null;
        } else {
            arrayList.addAll(aVarI.values());
            obj3 = objU;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z, aVarI, true);
        if (obj3 != null) {
            rect = new Rect();
            vVar.z(obj3, view, arrayList);
            A(vVar, obj3, obj2, aVarI, hVar.f1685e, hVar.f1686f);
            if (obj != null) {
                vVar.u(obj, rect);
            }
        } else {
            rect = null;
        }
        a.h.l.r.a(viewGroup, new f(vVar, aVar, obj3, hVar, arrayList2, view, fragment, fragment2, z, arrayList, obj, rect));
        return obj3;
    }

    private static Object m(v vVar, ViewGroup viewGroup, View view, a.e.a<String, String> aVar, h hVar, ArrayList<View> arrayList, ArrayList<View> arrayList2, Object obj, Object obj2) {
        Object obj3;
        View view2;
        Rect rect;
        Fragment fragment = hVar.f1681a;
        Fragment fragment2 = hVar.f1684d;
        if (fragment != null) {
            fragment.requireView().setVisibility(0);
        }
        if (fragment == null || fragment2 == null) {
            return null;
        }
        boolean z = hVar.f1682b;
        Object objU = aVar.isEmpty() ? null : u(vVar, fragment, fragment2, z);
        a.e.a<String, View> aVarI = i(vVar, aVar, objU, hVar);
        a.e.a<String, View> aVarH = h(vVar, aVar, objU, hVar);
        if (aVar.isEmpty()) {
            if (aVarI != null) {
                aVarI.clear();
            }
            if (aVarH != null) {
                aVarH.clear();
            }
            obj3 = null;
        } else {
            a(arrayList, aVarI, aVar.keySet());
            a(arrayList2, aVarH, aVar.values());
            obj3 = objU;
        }
        if (obj == null && obj2 == null && obj3 == null) {
            return null;
        }
        f(fragment, fragment2, z, aVarI, true);
        if (obj3 != null) {
            arrayList2.add(view);
            vVar.z(obj3, view, arrayList);
            A(vVar, obj3, obj2, aVarI, hVar.f1685e, hVar.f1686f);
            Rect rect2 = new Rect();
            View viewT = t(aVarH, hVar, obj, z);
            if (viewT != null) {
                vVar.u(obj, rect2);
            }
            rect = rect2;
            view2 = viewT;
        } else {
            view2 = null;
            rect = null;
        }
        a.h.l.r.a(viewGroup, new e(fragment, fragment2, z, aVarH, view2, vVar, rect));
        return obj3;
    }

    private static void n(l lVar, int i, h hVar, View view, a.e.a<String, String> aVar, g gVar) {
        Fragment fragment;
        Fragment fragment2;
        v vVarJ;
        Object obj;
        ViewGroup viewGroup = lVar.p.c() ? (ViewGroup) lVar.p.b(i) : null;
        if (viewGroup == null || (vVarJ = j((fragment2 = hVar.f1684d), (fragment = hVar.f1681a))) == null) {
            return;
        }
        boolean z = hVar.f1682b;
        boolean z2 = hVar.f1685e;
        Object objR = r(vVarJ, fragment, z);
        Object objS = s(vVarJ, fragment2, z2);
        ArrayList arrayList = new ArrayList();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objL = l(vVarJ, viewGroup, view, aVar, hVar, arrayList, arrayList2, objR, objS);
        if (objR == null && objL == null) {
            obj = objS;
            if (obj == null) {
                return;
            }
        } else {
            obj = objS;
        }
        ArrayList<View> arrayListK = k(vVarJ, obj, fragment2, arrayList, view);
        Object obj2 = (arrayListK == null || arrayListK.isEmpty()) ? null : obj;
        vVarJ.a(objR, view);
        Object objV = v(vVarJ, objR, obj2, objL, fragment, hVar.f1682b);
        if (fragment2 != null && arrayListK != null && (arrayListK.size() > 0 || arrayList.size() > 0)) {
            androidx.core.os.a aVar2 = new androidx.core.os.a();
            gVar.b(fragment2, aVar2);
            vVarJ.w(fragment2, objV, aVar2, new c(gVar, fragment2, aVar2));
        }
        if (objV != null) {
            ArrayList<View> arrayList3 = new ArrayList<>();
            vVarJ.t(objV, objR, arrayList3, obj2, arrayListK, objL, arrayList2);
            z(vVarJ, viewGroup, fragment, view, arrayList2, objR, arrayList3, obj2, arrayListK);
            vVarJ.x(viewGroup, arrayList2, aVar);
            vVarJ.c(viewGroup, objV);
            vVarJ.s(viewGroup, arrayList2, aVar);
        }
    }

    private static void o(l lVar, int i, h hVar, View view, a.e.a<String, String> aVar, g gVar) {
        Fragment fragment;
        Fragment fragment2;
        v vVarJ;
        Object obj;
        ViewGroup viewGroup = lVar.p.c() ? (ViewGroup) lVar.p.b(i) : null;
        if (viewGroup == null || (vVarJ = j((fragment2 = hVar.f1684d), (fragment = hVar.f1681a))) == null) {
            return;
        }
        boolean z = hVar.f1682b;
        boolean z2 = hVar.f1685e;
        ArrayList<View> arrayList = new ArrayList<>();
        ArrayList<View> arrayList2 = new ArrayList<>();
        Object objR = r(vVarJ, fragment, z);
        Object objS = s(vVarJ, fragment2, z2);
        Object objM = m(vVarJ, viewGroup, view, aVar, hVar, arrayList2, arrayList, objR, objS);
        if (objR == null && objM == null) {
            obj = objS;
            if (obj == null) {
                return;
            }
        } else {
            obj = objS;
        }
        ArrayList<View> arrayListK = k(vVarJ, obj, fragment2, arrayList2, view);
        ArrayList<View> arrayListK2 = k(vVarJ, objR, fragment, arrayList, view);
        B(arrayListK2, 4);
        Object objV = v(vVarJ, objR, obj, objM, fragment, z);
        if (fragment2 != null && arrayListK != null && (arrayListK.size() > 0 || arrayList2.size() > 0)) {
            androidx.core.os.a aVar2 = new androidx.core.os.a();
            gVar.b(fragment2, aVar2);
            vVarJ.w(fragment2, objV, aVar2, new a(gVar, fragment2, aVar2));
        }
        if (objV != null) {
            w(vVarJ, obj, fragment2, arrayListK);
            ArrayList<String> arrayListO = vVarJ.o(arrayList);
            vVarJ.t(objV, objR, arrayListK2, obj, arrayListK, objM, arrayList);
            vVarJ.c(viewGroup, objV);
            vVarJ.y(viewGroup, arrayList2, arrayList, arrayListO, aVar);
            B(arrayListK2, 0);
            vVarJ.A(objM, arrayList2, arrayList);
        }
    }

    private static h p(h hVar, SparseArray<h> sparseArray, int i) {
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h();
        sparseArray.put(i, hVar2);
        return hVar2;
    }

    private static String q(a.e.a<String, String> aVar, String str) {
        int size = aVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(aVar.m(i))) {
                return aVar.i(i);
            }
        }
        return null;
    }

    private static Object r(v vVar, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return vVar.g(z ? fragment.getReenterTransition() : fragment.getEnterTransition());
    }

    private static Object s(v vVar, Fragment fragment, boolean z) {
        if (fragment == null) {
            return null;
        }
        return vVar.g(z ? fragment.getReturnTransition() : fragment.getExitTransition());
    }

    static View t(a.e.a<String, View> aVar, h hVar, Object obj, boolean z) {
        ArrayList<String> arrayList;
        androidx.fragment.app.a aVar2 = hVar.f1683c;
        if (obj == null || aVar == null || (arrayList = aVar2.n) == null || arrayList.isEmpty()) {
            return null;
        }
        return aVar.get(z ? aVar2.n.get(0) : aVar2.o.get(0));
    }

    private static Object u(v vVar, Fragment fragment, Fragment fragment2, boolean z) {
        if (fragment == null || fragment2 == null) {
            return null;
        }
        return vVar.B(vVar.g(z ? fragment2.getSharedElementReturnTransition() : fragment.getSharedElementEnterTransition()));
    }

    private static Object v(v vVar, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean allowReturnTransitionOverlap;
        if (obj == null || obj2 == null || fragment == null) {
            allowReturnTransitionOverlap = true;
        } else {
            allowReturnTransitionOverlap = z ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap();
        }
        return allowReturnTransitionOverlap ? vVar.n(obj2, obj, obj3) : vVar.m(obj2, obj, obj3);
    }

    private static void w(v vVar, Object obj, Fragment fragment, ArrayList<View> arrayList) {
        if (fragment != null && obj != null && fragment.mAdded && fragment.mHidden && fragment.mHiddenChanged) {
            fragment.setHideReplaced(true);
            vVar.r(obj, fragment.getView(), arrayList);
            a.h.l.r.a(fragment.mContainer, new b(arrayList));
        }
    }

    private static v x() {
        try {
            return (v) Class.forName("a.t.e").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void y(a.e.a<String, String> aVar, a.e.a<String, View> aVar2) {
        for (int size = aVar.size() - 1; size >= 0; size--) {
            if (!aVar2.containsKey(aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    private static void z(v vVar, ViewGroup viewGroup, Fragment fragment, View view, ArrayList<View> arrayList, Object obj, ArrayList<View> arrayList2, Object obj2, ArrayList<View> arrayList3) {
        a.h.l.r.a(viewGroup, new d(obj, vVar, view, fragment, arrayList, arrayList2, arrayList3, obj2));
    }
}
