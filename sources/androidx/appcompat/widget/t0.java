package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class t0 implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1204f;
    private Drawable g;
    private boolean h;
    CharSequence i;
    private CharSequence j;
    private CharSequence k;
    Window.Callback l;
    boolean m;
    private ActionMenuPresenter n;
    private int o;
    private int p;
    private Drawable q;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1205f;

        a() {
            this.f1205f = new androidx.appcompat.view.menu.a(t0.this.f1199a.getContext(), 0, R.id.home, 0, 0, t0.this.i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t0 t0Var = t0.this;
            Window.Callback callback = t0Var.l;
            if (callback == null || !t0Var.m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1205f);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    class b extends a.h.l.a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1206a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1207b;

        b(int i) {
            this.f1207b = i;
        }

        @Override // a.h.l.a0, a.h.l.z
        public void a(View view) {
            this.f1206a = true;
        }

        @Override // a.h.l.z
        public void b(View view) {
            if (this.f1206a) {
                return;
            }
            t0.this.f1199a.setVisibility(this.f1207b);
        }

        @Override // a.h.l.a0, a.h.l.z
        public void c(View view) {
            t0.this.f1199a.setVisibility(0);
        }
    }

    public t0(Toolbar toolbar, boolean z) {
        this(toolbar, z, a.a.h.f37a, a.a.e.n);
    }

    private int A() {
        if (this.f1199a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.f1199a.getNavigationIcon();
        return 15;
    }

    private void H(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.f1200b & 8) != 0) {
            this.f1199a.setTitle(charSequence);
        }
    }

    private void I() {
        if ((this.f1200b & 4) != 0) {
            if (TextUtils.isEmpty(this.k)) {
                this.f1199a.setNavigationContentDescription(this.p);
            } else {
                this.f1199a.setNavigationContentDescription(this.k);
            }
        }
    }

    private void J() {
        if ((this.f1200b & 4) == 0) {
            this.f1199a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1199a;
        Drawable drawable = this.g;
        if (drawable == null) {
            drawable = this.q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void K() {
        Drawable drawable;
        int i = this.f1200b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f1204f) == null) {
            drawable = this.f1203e;
        }
        this.f1199a.setLogo(drawable);
    }

    public void B(View view) {
        View view2 = this.f1202d;
        if (view2 != null && (this.f1200b & 16) != 0) {
            this.f1199a.removeView(view2);
        }
        this.f1202d = view;
        if (view == null || (this.f1200b & 16) == 0) {
            return;
        }
        this.f1199a.addView(view);
    }

    public void C(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.f1199a.getNavigationContentDescription())) {
            t(this.p);
        }
    }

    public void D(Drawable drawable) {
        this.f1204f = drawable;
        K();
    }

    public void E(CharSequence charSequence) {
        this.k = charSequence;
        I();
    }

    public void F(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.f1200b & 8) != 0) {
            this.f1199a.setSubtitle(charSequence);
        }
    }

    public void G(CharSequence charSequence) {
        this.h = true;
        H(charSequence);
    }

    @Override // androidx.appcompat.widget.y
    public void a(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        if (this.n == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1199a.getContext());
            this.n = actionMenuPresenter;
            actionMenuPresenter.s(a.a.f.g);
        }
        this.n.n(aVar);
        this.f1199a.I((androidx.appcompat.view.menu.g) menu, this.n);
    }

    @Override // androidx.appcompat.widget.y
    public boolean b() {
        return this.f1199a.A();
    }

    @Override // androidx.appcompat.widget.y
    public Context c() {
        return this.f1199a.getContext();
    }

    @Override // androidx.appcompat.widget.y
    public void collapseActionView() {
        this.f1199a.e();
    }

    @Override // androidx.appcompat.widget.y
    public void d() {
        this.m = true;
    }

    @Override // androidx.appcompat.widget.y
    public boolean e() {
        return this.f1199a.z();
    }

    @Override // androidx.appcompat.widget.y
    public boolean f() {
        return this.f1199a.w();
    }

    @Override // androidx.appcompat.widget.y
    public boolean g() {
        return this.f1199a.O();
    }

    @Override // androidx.appcompat.widget.y
    public CharSequence getTitle() {
        return this.f1199a.getTitle();
    }

    @Override // androidx.appcompat.widget.y
    public boolean h() {
        return this.f1199a.d();
    }

    @Override // androidx.appcompat.widget.y
    public void i() {
        this.f1199a.f();
    }

    @Override // androidx.appcompat.widget.y
    public void j(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f1199a.J(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.y
    public void k(int i) {
        this.f1199a.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.y
    public void l(l0 l0Var) {
        View view = this.f1201c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1199a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1201c);
            }
        }
        this.f1201c = l0Var;
        if (l0Var == null || this.o != 2) {
            return;
        }
        this.f1199a.addView(l0Var, 0);
        Toolbar.e eVar = (Toolbar.e) this.f1201c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) eVar).width = -2;
        ((ViewGroup.MarginLayoutParams) eVar).height = -2;
        eVar.f867a = 8388691;
        l0Var.setAllowCollapse(true);
    }

    @Override // androidx.appcompat.widget.y
    public ViewGroup m() {
        return this.f1199a;
    }

    @Override // androidx.appcompat.widget.y
    public void n(boolean z) {
    }

    @Override // androidx.appcompat.widget.y
    public boolean o() {
        return this.f1199a.v();
    }

    @Override // androidx.appcompat.widget.y
    public void p(int i) {
        View view;
        int i2 = this.f1200b ^ i;
        this.f1200b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    I();
                }
                J();
            }
            if ((i2 & 3) != 0) {
                K();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1199a.setTitle(this.i);
                    this.f1199a.setSubtitle(this.j);
                } else {
                    this.f1199a.setTitle((CharSequence) null);
                    this.f1199a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f1202d) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f1199a.addView(view);
            } else {
                this.f1199a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.y
    public int q() {
        return this.f1200b;
    }

    @Override // androidx.appcompat.widget.y
    public Menu r() {
        return this.f1199a.getMenu();
    }

    @Override // androidx.appcompat.widget.y
    public void s(int i) {
        D(i != 0 ? a.a.k.a.a.d(c(), i) : null);
    }

    @Override // androidx.appcompat.widget.y
    public void setIcon(int i) {
        setIcon(i != 0 ? a.a.k.a.a.d(c(), i) : null);
    }

    @Override // androidx.appcompat.widget.y
    public void setWindowCallback(Window.Callback callback) {
        this.l = callback;
    }

    @Override // androidx.appcompat.widget.y
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        H(charSequence);
    }

    @Override // androidx.appcompat.widget.y
    public void t(int i) {
        E(i == 0 ? null : c().getString(i));
    }

    @Override // androidx.appcompat.widget.y
    public int u() {
        return this.o;
    }

    @Override // androidx.appcompat.widget.y
    public a.h.l.y v(int i, long j) {
        a.h.l.y yVarD = a.h.l.u.d(this.f1199a);
        yVarD.a(i == 0 ? 1.0f : 0.0f);
        yVarD.d(j);
        yVarD.f(new b(i));
        return yVarD;
    }

    @Override // androidx.appcompat.widget.y
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.y
    public void x() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.y
    public void y(Drawable drawable) {
        this.g = drawable;
        J();
    }

    @Override // androidx.appcompat.widget.y
    public void z(boolean z) {
        this.f1199a.setCollapsible(z);
    }

    public t0(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.o = 0;
        this.p = 0;
        this.f1199a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        s0 s0VarV = s0.v(toolbar.getContext(), null, a.a.j.f49a, a.a.a.f2c, 0);
        this.q = s0VarV.g(a.a.j.l);
        if (z) {
            CharSequence charSequenceP = s0VarV.p(a.a.j.r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                G(charSequenceP);
            }
            CharSequence charSequenceP2 = s0VarV.p(a.a.j.p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                F(charSequenceP2);
            }
            Drawable drawableG = s0VarV.g(a.a.j.n);
            if (drawableG != null) {
                D(drawableG);
            }
            Drawable drawableG2 = s0VarV.g(a.a.j.m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.g == null && (drawable = this.q) != null) {
                y(drawable);
            }
            p(s0VarV.k(a.a.j.h, 0));
            int iN = s0VarV.n(a.a.j.g, 0);
            if (iN != 0) {
                B(LayoutInflater.from(this.f1199a.getContext()).inflate(iN, (ViewGroup) this.f1199a, false));
                p(this.f1200b | 16);
            }
            int iM = s0VarV.m(a.a.j.j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1199a.getLayoutParams();
                layoutParams.height = iM;
                this.f1199a.setLayoutParams(layoutParams);
            }
            int iE = s0VarV.e(a.a.j.f54f, -1);
            int iE2 = s0VarV.e(a.a.j.f53e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1199a.H(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = s0VarV.n(a.a.j.s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1199a;
                toolbar2.L(toolbar2.getContext(), iN2);
            }
            int iN3 = s0VarV.n(a.a.j.q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1199a;
                toolbar3.K(toolbar3.getContext(), iN3);
            }
            int iN4 = s0VarV.n(a.a.j.o, 0);
            if (iN4 != 0) {
                this.f1199a.setPopupTheme(iN4);
            }
        } else {
            this.f1200b = A();
        }
        s0VarV.w();
        C(i);
        this.k = this.f1199a.getNavigationContentDescription();
        this.f1199a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.y
    public void setIcon(Drawable drawable) {
        this.f1203e = drawable;
        K();
    }
}
