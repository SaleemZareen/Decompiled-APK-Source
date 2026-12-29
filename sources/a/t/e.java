package a.t;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class e extends androidx.fragment.app.v {

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends m.e {
        a(e eVar, Rect rect) {
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f670b;

        b(e eVar, View view, ArrayList arrayList) {
            this.f669a = view;
            this.f670b = arrayList;
        }

        @Override // a.t.m.f
        public void a(m mVar) {
        }

        @Override // a.t.m.f
        public void b(m mVar) {
        }

        @Override // a.t.m.f
        public void c(m mVar) {
        }

        @Override // a.t.m.f
        public void d(m mVar) {
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            mVar.a0(this);
            this.f669a.setVisibility(8);
            int size = this.f670b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f670b.get(i)).setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f673c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f674d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f675e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f676f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f671a = obj;
            this.f672b = arrayList;
            this.f673c = obj2;
            this.f674d = arrayList2;
            this.f675e = obj3;
            this.f676f = arrayList3;
        }

        @Override // a.t.n, a.t.m.f
        public void a(m mVar) {
            Object obj = this.f671a;
            if (obj != null) {
                e.this.q(obj, this.f672b, null);
            }
            Object obj2 = this.f673c;
            if (obj2 != null) {
                e.this.q(obj2, this.f674d, null);
            }
            Object obj3 = this.f675e;
            if (obj3 != null) {
                e.this.q(obj3, this.f676f, null);
            }
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            mVar.a0(this);
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d extends m.e {
        d(e eVar, Rect rect) {
        }
    }

    private static boolean C(m mVar) {
        return (androidx.fragment.app.v.l(mVar.G()) && androidx.fragment.app.v.l(mVar.H()) && androidx.fragment.app.v.l(mVar.J())) ? false : true;
    }

    @Override // androidx.fragment.app.v
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.K().clear();
            qVar.K().addAll(arrayList2);
            q(qVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.v
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.t0((m) obj);
        return qVar;
    }

    @Override // androidx.fragment.app.v
    public void a(Object obj, View view) {
        if (obj != null) {
            ((m) obj).c(view);
        }
    }

    @Override // androidx.fragment.app.v
    public void b(Object obj, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        if (mVar == null) {
            return;
        }
        int i = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int iW0 = qVar.w0();
            while (i < iW0) {
                b(qVar.v0(i), arrayList);
                i++;
            }
            return;
        }
        if (C(mVar) || !androidx.fragment.app.v.l(mVar.K())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            mVar.c(arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.v
    public void c(ViewGroup viewGroup, Object obj) {
        o.a(viewGroup, (m) obj);
    }

    @Override // androidx.fragment.app.v
    public boolean e(Object obj) {
        return obj instanceof m;
    }

    @Override // androidx.fragment.app.v
    public Object g(Object obj) {
        if (obj != null) {
            return ((m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.v
    public Object m(Object obj, Object obj2, Object obj3) {
        m mVar = (m) obj;
        m mVar2 = (m) obj2;
        m mVar3 = (m) obj3;
        if (mVar != null && mVar2 != null) {
            q qVar = new q();
            qVar.t0(mVar);
            qVar.t0(mVar2);
            qVar.B0(1);
            mVar = qVar;
        } else if (mVar == null) {
            mVar = mVar2 != null ? mVar2 : null;
        }
        if (mVar3 == null) {
            return mVar;
        }
        q qVar2 = new q();
        if (mVar != null) {
            qVar2.t0(mVar);
        }
        qVar2.t0(mVar3);
        return qVar2;
    }

    @Override // androidx.fragment.app.v
    public Object n(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.t0((m) obj);
        }
        if (obj2 != null) {
            qVar.t0((m) obj2);
        }
        if (obj3 != null) {
            qVar.t0((m) obj3);
        }
        return qVar;
    }

    @Override // androidx.fragment.app.v
    public void p(Object obj, View view) {
        if (obj != null) {
            ((m) obj).b0(view);
        }
    }

    @Override // androidx.fragment.app.v
    public void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m mVar = (m) obj;
        int i = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int iW0 = qVar.w0();
            while (i < iW0) {
                q(qVar.v0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (C(mVar)) {
            return;
        }
        List<View> listK = mVar.K();
        if (listK.size() == arrayList.size() && listK.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                mVar.c(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                mVar.b0(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.v
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((m) obj).a(new b(this, view, arrayList));
    }

    @Override // androidx.fragment.app.v
    public void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((m) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.v
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((m) obj).h0(new d(this, rect));
        }
    }

    @Override // androidx.fragment.app.v
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((m) obj).h0(new a(this, rect));
        }
    }

    @Override // androidx.fragment.app.v
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        List<View> listK = qVar.K();
        listK.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            androidx.fragment.app.v.d(listK, arrayList.get(i));
        }
        listK.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }
}
