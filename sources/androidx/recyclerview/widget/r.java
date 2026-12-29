package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends a.h.l.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f2033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f2034e;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends a.h.l.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final r f2035d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<View, a.h.l.a> f2036e = new WeakHashMap();

        public a(r rVar) {
            this.f2035d = rVar;
        }

        @Override // a.h.l.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            a.h.l.a aVar = this.f2036e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // a.h.l.a
        public a.h.l.d0.d b(View view) {
            a.h.l.a aVar = this.f2036e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // a.h.l.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            a.h.l.a aVar = this.f2036e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // a.h.l.a
        public void g(View view, a.h.l.d0.c cVar) {
            if (this.f2035d.o() || this.f2035d.f2033d.getLayoutManager() == null) {
                super.g(view, cVar);
                return;
            }
            this.f2035d.f2033d.getLayoutManager().O0(view, cVar);
            a.h.l.a aVar = this.f2036e.get(view);
            if (aVar != null) {
                aVar.g(view, cVar);
            } else {
                super.g(view, cVar);
            }
        }

        @Override // a.h.l.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            a.h.l.a aVar = this.f2036e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // a.h.l.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            a.h.l.a aVar = this.f2036e.get(viewGroup);
            return aVar != null ? aVar.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // a.h.l.a
        public boolean j(View view, int i, Bundle bundle) {
            if (this.f2035d.o() || this.f2035d.f2033d.getLayoutManager() == null) {
                return super.j(view, i, bundle);
            }
            a.h.l.a aVar = this.f2036e.get(view);
            if (aVar != null) {
                if (aVar.j(view, i, bundle)) {
                    return true;
                }
            } else if (super.j(view, i, bundle)) {
                return true;
            }
            return this.f2035d.f2033d.getLayoutManager().i1(view, i, bundle);
        }

        @Override // a.h.l.a
        public void l(View view, int i) {
            a.h.l.a aVar = this.f2036e.get(view);
            if (aVar != null) {
                aVar.l(view, i);
            } else {
                super.l(view, i);
            }
        }

        @Override // a.h.l.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            a.h.l.a aVar = this.f2036e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        a.h.l.a n(View view) {
            return this.f2036e.remove(view);
        }

        void o(View view) {
            a.h.l.a aVarL = a.h.l.u.l(view);
            if (aVarL == null || aVarL == this) {
                return;
            }
            this.f2036e.put(view, aVarL);
        }
    }

    public r(RecyclerView recyclerView) {
        this.f2033d = recyclerView;
        a.h.l.a aVarN = n();
        if (aVarN == null || !(aVarN instanceof a)) {
            this.f2034e = new a(this);
        } else {
            this.f2034e = (a) aVarN;
        }
    }

    @Override // a.h.l.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().K0(accessibilityEvent);
        }
    }

    @Override // a.h.l.a
    public void g(View view, a.h.l.d0.c cVar) {
        super.g(view, cVar);
        if (o() || this.f2033d.getLayoutManager() == null) {
            return;
        }
        this.f2033d.getLayoutManager().M0(cVar);
    }

    @Override // a.h.l.a
    public boolean j(View view, int i, Bundle bundle) {
        if (super.j(view, i, bundle)) {
            return true;
        }
        if (o() || this.f2033d.getLayoutManager() == null) {
            return false;
        }
        return this.f2033d.getLayoutManager().g1(i, bundle);
    }

    public a.h.l.a n() {
        return this.f2034e;
    }

    boolean o() {
        return this.f2033d.l0();
    }
}
