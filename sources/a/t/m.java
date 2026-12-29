package a.t;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements Cloneable {
    private static final int[] L = {2, 1, 3, 4};
    private static final g M = new a();
    private static ThreadLocal<a.e.a<Animator, d>> N = new ThreadLocal<>();
    p H;
    private e I;
    private a.e.a<String, String> J;
    private ArrayList<s> y;
    private ArrayList<s> z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f713f = getClass().getName();
    private long g = -1;
    long h = -1;
    private TimeInterpolator i = null;
    ArrayList<Integer> j = new ArrayList<>();
    ArrayList<View> k = new ArrayList<>();
    private ArrayList<String> l = null;
    private ArrayList<Class<?>> m = null;
    private ArrayList<Integer> n = null;
    private ArrayList<View> o = null;
    private ArrayList<Class<?>> p = null;
    private ArrayList<String> q = null;
    private ArrayList<Integer> r = null;
    private ArrayList<View> s = null;
    private ArrayList<Class<?>> t = null;
    private t u = new t();
    private t v = new t();
    q w = null;
    private int[] x = L;
    boolean A = false;
    ArrayList<Animator> B = new ArrayList<>();
    private int C = 0;
    private boolean D = false;
    private boolean E = false;
    private ArrayList<f> F = null;
    private ArrayList<Animator> G = new ArrayList<>();
    private g K = M;

    /* JADX INFO: compiled from: Transition.java */
    static class a extends g {
        a() {
        }

        @Override // a.t.g
        public Path a(float f2, float f3, float f4, float f5) {
            Path path = new Path();
            path.moveTo(f2, f3);
            path.lineTo(f4, f5);
            return path;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a.e.a f714a;

        b(a.e.a aVar) {
            this.f714a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f714a.remove(animator);
            m.this.B.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            m.this.B.add(animator);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m.this.t();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        View f717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        s f719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        m0 f720d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        m f721e;

        d(View view, String str, m mVar, m0 m0Var, s sVar) {
            this.f717a = view;
            this.f718b = str;
            this.f719c = sVar;
            this.f720d = m0Var;
            this.f721e = mVar;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static abstract class e {
    }

    /* JADX INFO: compiled from: Transition.java */
    public interface f {
        void a(m mVar);

        void b(m mVar);

        void c(m mVar);

        void d(m mVar);

        void e(m mVar);
    }

    private static a.e.a<Animator, d> C() {
        a.e.a<Animator, d> aVar = N.get();
        if (aVar != null) {
            return aVar;
        }
        a.e.a<Animator, d> aVar2 = new a.e.a<>();
        N.set(aVar2);
        return aVar2;
    }

    private static boolean Q(s sVar, s sVar2, String str) {
        Object obj = sVar.f733a.get(str);
        Object obj2 = sVar2.f733a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void S(a.e.a<View, s> aVar, a.e.a<View, s> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && P(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && P(view)) {
                s sVar = aVar.get(viewValueAt);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.y.add(sVar);
                    this.z.add(sVar2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void T(a.e.a<View, s> aVar, a.e.a<View, s> aVar2) {
        s sVarRemove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewI = aVar.i(size);
            if (viewI != null && P(viewI) && (sVarRemove = aVar2.remove(viewI)) != null && P(sVarRemove.f734b)) {
                this.y.add(aVar.k(size));
                this.z.add(sVarRemove);
            }
        }
    }

    private void U(a.e.a<View, s> aVar, a.e.a<View, s> aVar2, a.e.d<View> dVar, a.e.d<View> dVar2) {
        View viewG;
        int iQ = dVar.q();
        for (int i = 0; i < iQ; i++) {
            View viewR = dVar.r(i);
            if (viewR != null && P(viewR) && (viewG = dVar2.g(dVar.k(i))) != null && P(viewG)) {
                s sVar = aVar.get(viewR);
                s sVar2 = aVar2.get(viewG);
                if (sVar != null && sVar2 != null) {
                    this.y.add(sVar);
                    this.z.add(sVar2);
                    aVar.remove(viewR);
                    aVar2.remove(viewG);
                }
            }
        }
    }

    private void V(a.e.a<View, s> aVar, a.e.a<View, s> aVar2, a.e.a<String, View> aVar3, a.e.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View viewM = aVar3.m(i);
            if (viewM != null && P(viewM) && (view = aVar4.get(aVar3.i(i))) != null && P(view)) {
                s sVar = aVar.get(viewM);
                s sVar2 = aVar2.get(view);
                if (sVar != null && sVar2 != null) {
                    this.y.add(sVar);
                    this.z.add(sVar2);
                    aVar.remove(viewM);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void X(t tVar, t tVar2) {
        a.e.a<View, s> aVar = new a.e.a<>(tVar.f736a);
        a.e.a<View, s> aVar2 = new a.e.a<>(tVar2.f736a);
        int i = 0;
        while (true) {
            int[] iArr = this.x;
            if (i >= iArr.length) {
                d(aVar, aVar2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                T(aVar, aVar2);
            } else if (i2 == 2) {
                V(aVar, aVar2, tVar.f739d, tVar2.f739d);
            } else if (i2 == 3) {
                S(aVar, aVar2, tVar.f737b, tVar2.f737b);
            } else if (i2 == 4) {
                U(aVar, aVar2, tVar.f738c, tVar2.f738c);
            }
            i++;
        }
    }

    private void d(a.e.a<View, s> aVar, a.e.a<View, s> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            s sVarM = aVar.m(i);
            if (P(sVarM.f734b)) {
                this.y.add(sVarM);
                this.z.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            s sVarM2 = aVar2.m(i2);
            if (P(sVarM2.f734b)) {
                this.z.add(sVarM2);
                this.y.add(null);
            }
        }
    }

    private static void e(t tVar, View view, s sVar) {
        tVar.f736a.put(view, sVar);
        int id = view.getId();
        if (id >= 0) {
            if (tVar.f737b.indexOfKey(id) >= 0) {
                tVar.f737b.put(id, null);
            } else {
                tVar.f737b.put(id, view);
            }
        }
        String strK = a.h.l.u.K(view);
        if (strK != null) {
            if (tVar.f739d.containsKey(strK)) {
                tVar.f739d.put(strK, null);
            } else {
                tVar.f739d.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (tVar.f738c.i(itemIdAtPosition) < 0) {
                    a.h.l.u.v0(view, true);
                    tVar.f738c.l(itemIdAtPosition, view);
                    return;
                }
                View viewG = tVar.f738c.g(itemIdAtPosition);
                if (viewG != null) {
                    a.h.l.u.v0(viewG, false);
                    tVar.f738c.l(itemIdAtPosition, null);
                }
            }
        }
    }

    private void e0(Animator animator, a.e.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            g(animator);
        }
    }

    private void i(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.n;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.o;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.p;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.p.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    s sVar = new s(view);
                    if (z) {
                        l(sVar);
                    } else {
                        h(sVar);
                    }
                    sVar.f735c.add(this);
                    k(sVar);
                    if (z) {
                        e(this.u, view, sVar);
                    } else {
                        e(this.v, view, sVar);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.r;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.s;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.t;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.t.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                i(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    public g A() {
        return this.K;
    }

    public p B() {
        return this.H;
    }

    public long F() {
        return this.g;
    }

    public List<Integer> G() {
        return this.j;
    }

    public List<String> H() {
        return this.l;
    }

    public List<Class<?>> J() {
        return this.m;
    }

    public List<View> K() {
        return this.k;
    }

    public String[] L() {
        return null;
    }

    public s N(View view, boolean z) {
        q qVar = this.w;
        if (qVar != null) {
            return qVar.N(view, z);
        }
        return (z ? this.u : this.v).f736a.get(view);
    }

    public boolean O(s sVar, s sVar2) {
        if (sVar == null || sVar2 == null) {
            return false;
        }
        String[] strArrL = L();
        if (strArrL == null) {
            Iterator<String> it = sVar.f733a.keySet().iterator();
            while (it.hasNext()) {
                if (Q(sVar, sVar2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrL) {
            if (!Q(sVar, sVar2, str)) {
            }
        }
        return false;
        return true;
    }

    boolean P(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.n;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.o;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.p;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.p.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.q != null && a.h.l.u.K(view) != null && this.q.contains(a.h.l.u.K(view))) {
            return false;
        }
        if ((this.j.size() == 0 && this.k.size() == 0 && (((arrayList = this.m) == null || arrayList.isEmpty()) && ((arrayList2 = this.l) == null || arrayList2.isEmpty()))) || this.j.contains(Integer.valueOf(id)) || this.k.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.l;
        if (arrayList6 != null && arrayList6.contains(a.h.l.u.K(view))) {
            return true;
        }
        if (this.m != null) {
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                if (this.m.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void Y(View view) {
        if (this.E) {
            return;
        }
        a.e.a<Animator, d> aVarC = C();
        int size = aVarC.size();
        m0 m0VarD = c0.d(view);
        for (int i = size - 1; i >= 0; i--) {
            d dVarM = aVarC.m(i);
            if (dVarM.f717a != null && m0VarD.equals(dVarM.f720d)) {
                a.t.a.b(aVarC.i(i));
            }
        }
        ArrayList<f> arrayList = this.F;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.F.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((f) arrayList2.get(i2)).c(this);
            }
        }
        this.D = true;
    }

    void Z(ViewGroup viewGroup) {
        d dVar;
        this.y = new ArrayList<>();
        this.z = new ArrayList<>();
        X(this.u, this.v);
        a.e.a<Animator, d> aVarC = C();
        int size = aVarC.size();
        m0 m0VarD = c0.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorI = aVarC.i(i);
            if (animatorI != null && (dVar = aVarC.get(animatorI)) != null && dVar.f717a != null && m0VarD.equals(dVar.f720d)) {
                s sVar = dVar.f719c;
                View view = dVar.f717a;
                s sVarN = N(view, true);
                s sVarY = y(view, true);
                if (sVarN == null && sVarY == null) {
                    sVarY = this.v.f736a.get(view);
                }
                if (!(sVarN == null && sVarY == null) && dVar.f721e.O(sVar, sVarY)) {
                    if (animatorI.isRunning() || animatorI.isStarted()) {
                        animatorI.cancel();
                    } else {
                        aVarC.remove(animatorI);
                    }
                }
            }
        }
        s(viewGroup, this.u, this.v, this.y, this.z);
        f0();
    }

    public m a(f fVar) {
        if (this.F == null) {
            this.F = new ArrayList<>();
        }
        this.F.add(fVar);
        return this;
    }

    public m a0(f fVar) {
        ArrayList<f> arrayList = this.F;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.F.size() == 0) {
            this.F = null;
        }
        return this;
    }

    public m b0(View view) {
        this.k.remove(view);
        return this;
    }

    public m c(View view) {
        this.k.add(view);
        return this;
    }

    protected void cancel() {
        for (int size = this.B.size() - 1; size >= 0; size--) {
            this.B.get(size).cancel();
        }
        ArrayList<f> arrayList = this.F;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.F.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((f) arrayList2.get(i)).b(this);
        }
    }

    public void d0(View view) {
        if (this.D) {
            if (!this.E) {
                a.e.a<Animator, d> aVarC = C();
                int size = aVarC.size();
                m0 m0VarD = c0.d(view);
                for (int i = size - 1; i >= 0; i--) {
                    d dVarM = aVarC.m(i);
                    if (dVarM.f717a != null && m0VarD.equals(dVarM.f720d)) {
                        a.t.a.c(aVarC.i(i));
                    }
                }
                ArrayList<f> arrayList = this.F;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.F.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((f) arrayList2.get(i2)).d(this);
                    }
                }
            }
            this.D = false;
        }
    }

    protected void f0() {
        o0();
        a.e.a<Animator, d> aVarC = C();
        for (Animator animator : this.G) {
            if (aVarC.containsKey(animator)) {
                o0();
                e0(animator, aVarC);
            }
        }
        this.G.clear();
        t();
    }

    protected void g(Animator animator) {
        if (animator == null) {
            t();
            return;
        }
        if (u() >= 0) {
            animator.setDuration(u());
        }
        if (F() >= 0) {
            animator.setStartDelay(F() + animator.getStartDelay());
        }
        if (w() != null) {
            animator.setInterpolator(w());
        }
        animator.addListener(new c());
        animator.start();
    }

    public m g0(long j) {
        this.h = j;
        return this;
    }

    public abstract void h(s sVar);

    public void h0(e eVar) {
        this.I = eVar;
    }

    public m i0(TimeInterpolator timeInterpolator) {
        this.i = timeInterpolator;
        return this;
    }

    void k(s sVar) {
        String[] strArrB;
        if (this.H == null || sVar.f733a.isEmpty() || (strArrB = this.H.b()) == null) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= strArrB.length) {
                z = true;
                break;
            } else if (!sVar.f733a.containsKey(strArrB[i])) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        this.H.a(sVar);
    }

    public void k0(g gVar) {
        if (gVar == null) {
            this.K = M;
        } else {
            this.K = gVar;
        }
    }

    public abstract void l(s sVar);

    void m(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        a.e.a<String, String> aVar;
        p(z);
        if ((this.j.size() > 0 || this.k.size() > 0) && (((arrayList = this.l) == null || arrayList.isEmpty()) && ((arrayList2 = this.m) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.j.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.j.get(i).intValue());
                if (viewFindViewById != null) {
                    s sVar = new s(viewFindViewById);
                    if (z) {
                        l(sVar);
                    } else {
                        h(sVar);
                    }
                    sVar.f735c.add(this);
                    k(sVar);
                    if (z) {
                        e(this.u, viewFindViewById, sVar);
                    } else {
                        e(this.v, viewFindViewById, sVar);
                    }
                }
            }
            for (int i2 = 0; i2 < this.k.size(); i2++) {
                View view = this.k.get(i2);
                s sVar2 = new s(view);
                if (z) {
                    l(sVar2);
                } else {
                    h(sVar2);
                }
                sVar2.f735c.add(this);
                k(sVar2);
                if (z) {
                    e(this.u, view, sVar2);
                } else {
                    e(this.v, view, sVar2);
                }
            }
        } else {
            i(viewGroup, z);
        }
        if (z || (aVar = this.J) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.u.f739d.remove(this.J.i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.u.f739d.put(this.J.m(i4), view2);
            }
        }
    }

    public void m0(p pVar) {
    }

    public m n0(long j) {
        this.g = j;
        return this;
    }

    protected void o0() {
        if (this.C == 0) {
            ArrayList<f> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((f) arrayList2.get(i)).a(this);
                }
            }
            this.E = false;
        }
        this.C++;
    }

    void p(boolean z) {
        if (z) {
            this.u.f736a.clear();
            this.u.f737b.clear();
            this.u.f738c.c();
        } else {
            this.v.f736a.clear();
            this.v.f737b.clear();
            this.v.f738c.c();
        }
    }

    String p0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.h != -1) {
            str2 = str2 + "dur(" + this.h + ") ";
        }
        if (this.g != -1) {
            str2 = str2 + "dly(" + this.g + ") ";
        }
        if (this.i != null) {
            str2 = str2 + "interp(" + this.i + ") ";
        }
        if (this.j.size() <= 0 && this.k.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.j.size() > 0) {
            for (int i = 0; i < this.j.size(); i++) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.j.get(i);
            }
        }
        if (this.k.size() > 0) {
            for (int i2 = 0; i2 < this.k.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.k.get(i2);
            }
        }
        return str3 + ")";
    }

    @Override // 
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            mVar.G = new ArrayList<>();
            mVar.u = new t();
            mVar.v = new t();
            mVar.y = null;
            mVar.z = null;
            return mVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    protected void s(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        Animator animatorR;
        int i;
        int i2;
        View view;
        Animator animator;
        s sVar;
        Animator animator2;
        s sVar2;
        a.e.a<Animator, d> aVarC = C();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            s sVar3 = arrayList.get(i3);
            s sVar4 = arrayList2.get(i3);
            if (sVar3 != null && !sVar3.f735c.contains(this)) {
                sVar3 = null;
            }
            if (sVar4 != null && !sVar4.f735c.contains(this)) {
                sVar4 = null;
            }
            if (sVar3 == null && sVar4 == null) {
                i = size;
                i2 = i3;
            } else if (!(sVar3 == null || sVar4 == null || O(sVar3, sVar4)) || (animatorR = r(viewGroup, sVar3, sVar4)) == null) {
                i = size;
                i2 = i3;
            } else {
                if (sVar4 != null) {
                    view = sVar4.f734b;
                    String[] strArrL = L();
                    if (strArrL != null && strArrL.length > 0) {
                        sVar2 = new s(view);
                        i = size;
                        s sVar5 = tVar2.f736a.get(view);
                        if (sVar5 != null) {
                            int i4 = 0;
                            while (i4 < strArrL.length) {
                                sVar2.f733a.put(strArrL[i4], sVar5.f733a.get(strArrL[i4]));
                                i4++;
                                i3 = i3;
                                sVar5 = sVar5;
                            }
                        }
                        i2 = i3;
                        int size2 = aVarC.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size2) {
                                animator2 = animatorR;
                                break;
                            }
                            d dVar = aVarC.get(aVarC.i(i5));
                            if (dVar.f719c != null && dVar.f717a == view && dVar.f718b.equals(z()) && dVar.f719c.equals(sVar2)) {
                                animator2 = null;
                                break;
                            }
                            i5++;
                        }
                    } else {
                        i = size;
                        i2 = i3;
                        animator2 = animatorR;
                        sVar2 = null;
                    }
                    animator = animator2;
                    sVar = sVar2;
                } else {
                    i = size;
                    i2 = i3;
                    view = sVar3.f734b;
                    animator = animatorR;
                    sVar = null;
                }
                if (animator != null) {
                    p pVar = this.H;
                    if (pVar != null) {
                        long jC = pVar.c(viewGroup, this, sVar3, sVar4);
                        sparseIntArray.put(this.G.size(), (int) jC);
                        jMin = Math.min(jC, jMin);
                    }
                    aVarC.put(animator, new d(view, z(), this, c0.d(viewGroup), sVar));
                    this.G.add(animator);
                    jMin = jMin;
                }
            }
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator3 = this.G.get(sparseIntArray.keyAt(i6));
                animator3.setStartDelay((((long) sparseIntArray.valueAt(i6)) - jMin) + animator3.getStartDelay());
            }
        }
    }

    protected void t() {
        int i = this.C - 1;
        this.C = i;
        if (i == 0) {
            ArrayList<f> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((f) arrayList2.get(i2)).e(this);
                }
            }
            for (int i3 = 0; i3 < this.u.f738c.q(); i3++) {
                View viewR = this.u.f738c.r(i3);
                if (viewR != null) {
                    a.h.l.u.v0(viewR, false);
                }
            }
            for (int i4 = 0; i4 < this.v.f738c.q(); i4++) {
                View viewR2 = this.v.f738c.r(i4);
                if (viewR2 != null) {
                    a.h.l.u.v0(viewR2, false);
                }
            }
            this.E = true;
        }
    }

    public String toString() {
        return p0(BuildConfig.FLAVOR);
    }

    public long u() {
        return this.h;
    }

    public e v() {
        return this.I;
    }

    public TimeInterpolator w() {
        return this.i;
    }

    s y(View view, boolean z) {
        q qVar = this.w;
        if (qVar != null) {
            return qVar.y(view, z);
        }
        ArrayList<s> arrayList = z ? this.y : this.z;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = arrayList.get(i2);
            if (sVar == null) {
                return null;
            }
            if (sVar.f734b == view) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            return (z ? this.z : this.y).get(i);
        }
        return null;
    }

    public String z() {
        return this.f713f;
    }
}
