package androidx.appcompat.view.menu;

import a.h.l.u;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.g0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int G = a.a.g.f35e;
    private boolean B;
    private m.a C;
    ViewTreeObserver D;
    private PopupWindow.OnDismissListener E;
    boolean F;
    private final Context g;
    private final int h;
    private final int i;
    private final int j;
    private final boolean k;
    final Handler l;
    private View t;
    View u;
    private boolean w;
    private boolean x;
    private int y;
    private int z;
    private final List<g> m = new ArrayList();
    final List<C0047d> n = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener o = new a();
    private final View.OnAttachStateChangeListener p = new b();
    private final f0 q = new c();
    private int r = 0;
    private int s = 0;
    private boolean A = false;
    private int v = G();

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.d() || d.this.n.size() <= 0 || d.this.n.get(0).f977a.B()) {
                return;
            }
            View view = d.this.u;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator<C0047d> it = d.this.n.iterator();
            while (it.hasNext()) {
                it.next().f977a.a();
            }
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.D;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.D = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.D.removeGlobalOnLayoutListener(dVar.o);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    class c implements f0 {

        /* JADX INFO: compiled from: CascadingMenuPopup.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ C0047d f976f;
            final /* synthetic */ MenuItem g;
            final /* synthetic */ g h;

            a(C0047d c0047d, MenuItem menuItem, g gVar) {
                this.f976f = c0047d;
                this.g = menuItem;
                this.h = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0047d c0047d = this.f976f;
                if (c0047d != null) {
                    d.this.F = true;
                    c0047d.f978b.e(false);
                    d.this.F = false;
                }
                if (this.g.isEnabled() && this.g.hasSubMenu()) {
                    this.h.N(this.g, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.f0
        public void e(g gVar, MenuItem menuItem) {
            d.this.l.removeCallbacksAndMessages(null);
            int size = d.this.n.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.n.get(i).f978b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            d.this.l.postAtTime(new a(i2 < d.this.n.size() ? d.this.n.get(i2) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.f0
        public void f(g gVar, MenuItem menuItem) {
            d.this.l.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CascadingMenuPopup.java */
    private static class C0047d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g0 f977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f979c;

        public C0047d(g0 g0Var, g gVar, int i) {
            this.f977a = g0Var;
            this.f978b = gVar;
            this.f979c = i;
        }

        public ListView a() {
            return this.f977a.h();
        }
    }

    public d(Context context, View view, int i, int i2, boolean z) {
        this.g = context;
        this.t = view;
        this.i = i;
        this.j = i2;
        this.k = z;
        Resources resources = context.getResources();
        this.h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.a.d.f16d));
        this.l = new Handler();
    }

    private g0 C() {
        g0 g0Var = new g0(this.g, null, this.i, this.j);
        g0Var.T(this.q);
        g0Var.L(this);
        g0Var.K(this);
        g0Var.D(this.t);
        g0Var.G(this.s);
        g0Var.J(true);
        g0Var.I(2);
        return g0Var;
    }

    private int D(g gVar) {
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            if (gVar == this.n.get(i).f978b) {
                return i;
            }
        }
        return -1;
    }

    private MenuItem E(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = gVar.getItem(i);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View F(C0047d c0047d, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemE = E(c0047d.f978b, gVar);
        if (menuItemE == null) {
            return null;
        }
        ListView listViewA = c0047d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            headersCount = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemE == fVar.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int G() {
        return u.B(this.t) == 1 ? 0 : 1;
    }

    private int H(int i) {
        List<C0047d> list = this.n;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.u.getWindowVisibleDisplayFrame(rect);
        if (this.v == 1) {
            return (iArr[0] + listViewA.getWidth()) + i > rect.right ? 0 : 1;
        }
        return iArr[0] - i < 0 ? 1 : 0;
    }

    private void I(g gVar) {
        C0047d c0047d;
        View viewF;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.g);
        f fVar = new f(gVar, layoutInflaterFrom, this.k, G);
        if (!d() && this.A) {
            fVar.d(true);
        } else if (d()) {
            fVar.d(k.A(gVar));
        }
        int iR = k.r(fVar, null, this.g, this.h);
        g0 g0VarC = C();
        g0VarC.p(fVar);
        g0VarC.F(iR);
        g0VarC.G(this.s);
        if (this.n.size() > 0) {
            List<C0047d> list = this.n;
            c0047d = list.get(list.size() - 1);
            viewF = F(c0047d, gVar);
        } else {
            c0047d = null;
            viewF = null;
        }
        if (viewF != null) {
            g0VarC.U(false);
            g0VarC.R(null);
            int iH = H(iR);
            boolean z = iH == 1;
            this.v = iH;
            if (Build.VERSION.SDK_INT >= 26) {
                g0VarC.D(viewF);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.t.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewF.getLocationOnScreen(iArr2);
                if ((this.s & 7) == 5) {
                    iArr[0] = iArr[0] + this.t.getWidth();
                    iArr2[0] = iArr2[0] + viewF.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.s & 5) == 5) {
                if (z) {
                    i3 = i + iR;
                } else {
                    iR = viewF.getWidth();
                    i3 = i - iR;
                }
            } else if (z) {
                iR = viewF.getWidth();
                i3 = i + iR;
            } else {
                i3 = i - iR;
            }
            g0VarC.l(i3);
            g0VarC.M(true);
            g0VarC.j(i2);
        } else {
            if (this.w) {
                g0VarC.l(this.y);
            }
            if (this.x) {
                g0VarC.j(this.z);
            }
            g0VarC.H(q());
        }
        this.n.add(new C0047d(g0VarC, gVar, this.v));
        g0VarC.a();
        ListView listViewH = g0VarC.h();
        listViewH.setOnKeyListener(this);
        if (c0047d == null && this.B && gVar.z() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(a.a.g.l, (ViewGroup) listViewH, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.z());
            listViewH.addHeaderView(frameLayout, null, false);
            g0VarC.a();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        if (d()) {
            return;
        }
        Iterator<g> it = this.m.iterator();
        while (it.hasNext()) {
            I(it.next());
        }
        this.m.clear();
        View view = this.t;
        this.u = view;
        if (view != null) {
            boolean z = this.D == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.D = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.o);
            }
            this.u.addOnAttachStateChangeListener(this.p);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void b(g gVar, boolean z) {
        int iD = D(gVar);
        if (iD < 0) {
            return;
        }
        int i = iD + 1;
        if (i < this.n.size()) {
            this.n.get(i).f978b.e(false);
        }
        C0047d c0047dRemove = this.n.remove(iD);
        c0047dRemove.f978b.Q(this);
        if (this.F) {
            c0047dRemove.f977a.S(null);
            c0047dRemove.f977a.E(0);
        }
        c0047dRemove.f977a.dismiss();
        int size = this.n.size();
        if (size > 0) {
            this.v = this.n.get(size - 1).f979c;
        } else {
            this.v = G();
        }
        if (size != 0) {
            if (z) {
                this.n.get(0).f978b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.C;
        if (aVar != null) {
            aVar.b(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.D;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.D.removeGlobalOnLayoutListener(this.o);
            }
            this.D = null;
        }
        this.u.removeOnAttachStateChangeListener(this.p);
        this.E.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean d() {
        return this.n.size() > 0 && this.n.get(0).f977a.d();
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.n.size();
        if (size > 0) {
            C0047d[] c0047dArr = (C0047d[]) this.n.toArray(new C0047d[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0047d c0047d = c0047dArr[i];
                if (c0047d.f977a.d()) {
                    c0047d.f977a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(r rVar) {
        for (C0047d c0047d : this.n) {
            if (rVar == c0047d.f978b) {
                c0047d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        o(rVar);
        m.a aVar = this.C;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView h() {
        if (this.n.isEmpty()) {
            return null;
        }
        List<C0047d> list = this.n;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(boolean z) {
        Iterator<C0047d> it = this.n.iterator();
        while (it.hasNext()) {
            k.B(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable k() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public void n(m.a aVar) {
        this.C = aVar;
    }

    @Override // androidx.appcompat.view.menu.k
    public void o(g gVar) {
        gVar.c(this, this.g);
        if (d()) {
            I(gVar);
        } else {
            this.m.add(gVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0047d c0047d;
        int size = this.n.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c0047d = null;
                break;
            }
            c0047d = this.n.get(i);
            if (!c0047d.f977a.d()) {
                break;
            } else {
                i++;
            }
        }
        if (c0047d != null) {
            c0047d.f978b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean p() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(View view) {
        if (this.t != view) {
            this.t = view;
            this.s = a.h.l.e.b(this.r, u.B(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(boolean z) {
        this.A = z;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(int i) {
        if (this.r != i) {
            this.r = i;
            this.s = a.h.l.e.b(i, u.B(this.t));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i) {
        this.w = true;
        this.y = i;
    }

    @Override // androidx.appcompat.view.menu.k
    public void x(PopupWindow.OnDismissListener onDismissListener) {
        this.E = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void y(boolean z) {
        this.B = z;
    }

    @Override // androidx.appcompat.view.menu.k
    public void z(int i) {
        this.x = true;
        this.z = i;
    }
}
