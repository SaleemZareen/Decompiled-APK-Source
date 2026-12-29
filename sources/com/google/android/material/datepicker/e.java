package com.google.android.material.datepicker;

import a.h.l.u;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: compiled from: MaterialCalendar.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<S> extends com.google.android.material.datepicker.l<S> {
    static final Object q = "MONTHS_VIEW_GROUP_TAG";
    static final Object r = "NAVIGATION_PREV_TAG";
    static final Object s = "NAVIGATION_NEXT_TAG";
    static final Object t = "SELECTOR_TOGGLE_TAG";
    private int g;
    private DateSelector<S> h;
    private CalendarConstraints i;
    private Month j;
    private k k;
    private com.google.android.material.datepicker.b l;
    private RecyclerView m;
    private RecyclerView n;
    private View o;
    private View p;

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f7387f;

        a(int i) {
            this.f7387f = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.n.o1(this.f7387f);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class b extends a.h.l.a {
        b(e eVar) {
        }

        @Override // a.h.l.a
        public void g(View view, a.h.l.d0.c cVar) {
            super.g(view, cVar);
            cVar.c0(null);
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class c extends m {
        final /* synthetic */ int I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.I = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void M1(RecyclerView.z zVar, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = e.this.n.getWidth();
                iArr[1] = e.this.n.getWidth();
            } else {
                iArr[0] = e.this.n.getHeight();
                iArr[1] = e.this.n.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class d implements l {
        d() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.e.l
        public void a(long j) {
            if (e.this.i.f().b0(j)) {
                e.this.h.x1(j);
                Iterator<com.google.android.material.datepicker.k<S>> it = e.this.f7415f.iterator();
                while (it.hasNext()) {
                    it.next().a(e.this.h.P0());
                }
                e.this.n.getAdapter().notifyDataSetChanged();
                if (e.this.m != null) {
                    e.this.m.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCalendar.java */
    class C0215e extends RecyclerView.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f7389a = o.k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f7390b = o.k();

        C0215e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
            if ((recyclerView.getAdapter() instanceof p) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                p pVar = (p) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (a.h.k.d<Long, Long> dVar : e.this.h.a0()) {
                    Long l = dVar.f421a;
                    if (l != null && dVar.f422b != null) {
                        this.f7389a.setTimeInMillis(l.longValue());
                        this.f7390b.setTimeInMillis(dVar.f422b.longValue());
                        int iC = pVar.c(this.f7389a.get(1));
                        int iC2 = pVar.c(this.f7390b.get(1));
                        View viewC = gridLayoutManager.C(iC);
                        View viewC2 = gridLayoutManager.C(iC2);
                        int iX2 = iC / gridLayoutManager.X2();
                        int iX3 = iC2 / gridLayoutManager.X2();
                        int i = iX2;
                        while (i <= iX3) {
                            View viewC3 = gridLayoutManager.C(gridLayoutManager.X2() * i);
                            if (viewC3 != null) {
                                canvas.drawRect(i == iX2 ? viewC.getLeft() + (viewC.getWidth() / 2) : 0, viewC3.getTop() + e.this.l.f7383d.c(), i == iX3 ? viewC2.getLeft() + (viewC2.getWidth() / 2) : recyclerView.getWidth(), viewC3.getBottom() - e.this.l.f7383d.b(), e.this.l.h);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class f extends a.h.l.a {
        f() {
        }

        @Override // a.h.l.a
        public void g(View view, a.h.l.d0.c cVar) {
            super.g(view, cVar);
            cVar.l0(e.this.p.getVisibility() == 0 ? e.this.getString(b.d.a.d.j.s) : e.this.getString(b.d.a.d.j.q));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class g extends RecyclerView.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.j f7393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f7394b;

        g(com.google.android.material.datepicker.j jVar, MaterialButton materialButton) {
            this.f7393a = jVar;
            this.f7394b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                CharSequence text = this.f7394b.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(RecyclerView.l.FLAG_MOVED);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int iZ1 = i < 0 ? e.this.Q().Z1() : e.this.Q().c2();
            e.this.j = this.f7393a.b(iZ1);
            this.f7394b.setText(this.f7393a.c(iZ1));
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.V();
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class i implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.j f7397f;

        i(com.google.android.material.datepicker.j jVar) {
            this.f7397f = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iZ1 = e.this.Q().Z1() + 1;
            if (iZ1 < e.this.n.getAdapter().getItemCount()) {
                e.this.T(this.f7397f.b(iZ1));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    class j implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.datepicker.j f7398f;

        j(com.google.android.material.datepicker.j jVar) {
            this.f7398f = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = e.this.Q().c2() - 1;
            if (iC2 >= 0) {
                e.this.T(this.f7398f.b(iC2));
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    enum k {
        DAY,
        YEAR
    }

    /* JADX INFO: compiled from: MaterialCalendar.java */
    interface l {
        void a(long j);
    }

    private void J(View view, com.google.android.material.datepicker.j jVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(b.d.a.d.f.p);
        materialButton.setTag(t);
        u.m0(materialButton, new f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(b.d.a.d.f.r);
        materialButton2.setTag(r);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(b.d.a.d.f.q);
        materialButton3.setTag(s);
        this.o = view.findViewById(b.d.a.d.f.z);
        this.p = view.findViewById(b.d.a.d.f.u);
        U(k.DAY);
        materialButton.setText(this.j.u(view.getContext()));
        this.n.k(new g(jVar, materialButton));
        materialButton.setOnClickListener(new h());
        materialButton3.setOnClickListener(new i(jVar));
        materialButton2.setOnClickListener(new j(jVar));
    }

    private RecyclerView.n K() {
        return new C0215e();
    }

    static int P(Context context) {
        return context.getResources().getDimensionPixelSize(b.d.a.d.d.G);
    }

    public static <T> e<T> R(DateSelector<T> dateSelector, int i2, CalendarConstraints calendarConstraints) {
        e<T> eVar = new e<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i2);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.i());
        eVar.setArguments(bundle);
        return eVar;
    }

    private void S(int i2) {
        this.n.post(new a(i2));
    }

    @Override // com.google.android.material.datepicker.l
    public boolean A(com.google.android.material.datepicker.k<S> kVar) {
        return super.A(kVar);
    }

    CalendarConstraints L() {
        return this.i;
    }

    com.google.android.material.datepicker.b M() {
        return this.l;
    }

    Month N() {
        return this.j;
    }

    public DateSelector<S> O() {
        return this.h;
    }

    LinearLayoutManager Q() {
        return (LinearLayoutManager) this.n.getLayoutManager();
    }

    void T(Month month) {
        com.google.android.material.datepicker.j jVar = (com.google.android.material.datepicker.j) this.n.getAdapter();
        int iD = jVar.d(month);
        int iD2 = iD - jVar.d(this.j);
        boolean z = Math.abs(iD2) > 3;
        boolean z2 = iD2 > 0;
        this.j = month;
        if (z && z2) {
            this.n.g1(iD - 3);
            S(iD);
        } else if (!z) {
            S(iD);
        } else {
            this.n.g1(iD + 3);
            S(iD);
        }
    }

    void U(k kVar) {
        this.k = kVar;
        if (kVar == k.YEAR) {
            this.m.getLayoutManager().x1(((p) this.m.getAdapter()).c(this.j.h));
            this.o.setVisibility(0);
            this.p.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.o.setVisibility(8);
            this.p.setVisibility(0);
            T(this.j);
        }
    }

    void V() {
        k kVar = this.k;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            U(k.DAY);
        } else if (kVar == k.DAY) {
            U(kVar2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.g = bundle.getInt("THEME_RES_ID_KEY");
        this.h = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.i = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.j = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        int i3;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.g);
        this.l = new com.google.android.material.datepicker.b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthJ = this.i.j();
        if (com.google.android.material.datepicker.f.P(contextThemeWrapper)) {
            i2 = b.d.a.d.h.w;
            i3 = 1;
        } else {
            i2 = b.d.a.d.h.u;
            i3 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i2, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(b.d.a.d.f.v);
        u.m0(gridView, new b(this));
        gridView.setAdapter((ListAdapter) new com.google.android.material.datepicker.d());
        gridView.setNumColumns(monthJ.i);
        gridView.setEnabled(false);
        this.n = (RecyclerView) viewInflate.findViewById(b.d.a.d.f.y);
        this.n.setLayoutManager(new c(getContext(), i3, false, i3));
        this.n.setTag(q);
        com.google.android.material.datepicker.j jVar = new com.google.android.material.datepicker.j(contextThemeWrapper, this.h, this.i, new d());
        this.n.setAdapter(jVar);
        int integer = contextThemeWrapper.getResources().getInteger(b.d.a.d.g.f2597b);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(b.d.a.d.f.z);
        this.m = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.m.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.m.setAdapter(new p(this));
            this.m.h(K());
        }
        if (viewInflate.findViewById(b.d.a.d.f.p) != null) {
            J(viewInflate, jVar);
        }
        if (!com.google.android.material.datepicker.f.P(contextThemeWrapper)) {
            new q().b(this.n);
        }
        this.n.g1(jVar.d(this.j));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.g);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.h);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.i);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.j);
    }
}
