package androidx.appcompat.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: ActionBarDrawerToggle.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements DrawerLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0045b f868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DrawerLayout f869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.a.l.a.d f870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f873f;
    private final int g;
    View.OnClickListener h;
    private boolean i;

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b bVar = b.this;
            if (bVar.f872e) {
                bVar.j();
                return;
            }
            View.OnClickListener onClickListener = bVar.h;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    public interface InterfaceC0045b {
        void a(Drawable drawable, int i);

        boolean b();

        Drawable c();

        void d(int i);

        Context e();
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    public interface c {
        InterfaceC0045b getDrawerToggleDelegate();
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    private static class d implements InterfaceC0045b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.app.c.a f876b;

        d(Activity activity) {
            this.f875a = activity;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public void a(Drawable drawable, int i) {
            ActionBar actionBar = this.f875a.getActionBar();
            if (actionBar != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    actionBar.setHomeAsUpIndicator(drawable);
                    actionBar.setHomeActionContentDescription(i);
                } else {
                    actionBar.setDisplayShowHomeEnabled(true);
                    this.f876b = androidx.appcompat.app.c.c(this.f875a, drawable, i);
                    actionBar.setDisplayShowHomeEnabled(false);
                }
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public boolean b() {
            ActionBar actionBar = this.f875a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public Drawable c() {
            if (Build.VERSION.SDK_INT < 18) {
                return androidx.appcompat.app.c.a(this.f875a);
            }
            TypedArray typedArrayObtainStyledAttributes = e().obtainStyledAttributes(null, new int[]{R.attr.homeAsUpIndicator}, R.attr.actionBarStyle, 0);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public void d(int i) {
            if (Build.VERSION.SDK_INT < 18) {
                this.f876b = androidx.appcompat.app.c.b(this.f876b, this.f875a, i);
                return;
            }
            ActionBar actionBar = this.f875a.getActionBar();
            if (actionBar != null) {
                actionBar.setHomeActionContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public Context e() {
            ActionBar actionBar = this.f875a.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.f875a;
        }
    }

    /* JADX INFO: compiled from: ActionBarDrawerToggle.java */
    static class e implements InterfaceC0045b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Toolbar f877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Drawable f878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f879c;

        e(Toolbar toolbar) {
            this.f877a = toolbar;
            this.f878b = toolbar.getNavigationIcon();
            this.f879c = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public void a(Drawable drawable, int i) {
            this.f877a.setNavigationIcon(drawable);
            d(i);
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public boolean b() {
            return true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public Drawable c() {
            return this.f878b;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public void d(int i) {
            if (i == 0) {
                this.f877a.setNavigationContentDescription(this.f879c);
            } else {
                this.f877a.setNavigationContentDescription(i);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0045b
        public Context e() {
            return this.f877a.getContext();
        }
    }

    public b(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, int i, int i2) {
        this(activity, toolbar, drawerLayout, null, i, i2);
    }

    private void h(float f2) {
        if (f2 == 1.0f) {
            this.f870c.g(true);
        } else if (f2 == 0.0f) {
            this.f870c.g(false);
        }
        this.f870c.e(f2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void a(int i) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void b(View view, float f2) {
        if (this.f871d) {
            h(Math.min(1.0f, Math.max(0.0f, f2)));
        } else {
            h(0.0f);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void c(View view) {
        h(1.0f);
        if (this.f872e) {
            f(this.g);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void d(View view) {
        h(0.0f);
        if (this.f872e) {
            f(this.f873f);
        }
    }

    Drawable e() {
        return this.f868a.c();
    }

    void f(int i) {
        this.f868a.d(i);
    }

    void g(Drawable drawable, int i) {
        if (!this.i && !this.f868a.b()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.i = true;
        }
        this.f868a.a(drawable, i);
    }

    public void i() {
        if (this.f869b.C(8388611)) {
            h(1.0f);
        } else {
            h(0.0f);
        }
        if (this.f872e) {
            g(this.f870c, this.f869b.C(8388611) ? this.g : this.f873f);
        }
    }

    void j() {
        int iQ = this.f869b.q(8388611);
        if (this.f869b.F(8388611) && iQ != 2) {
            this.f869b.d(8388611);
        } else if (iQ != 1) {
            this.f869b.K(8388611);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    b(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, a.a.l.a.d dVar, int i, int i2) {
        this.f871d = true;
        this.f872e = true;
        this.i = false;
        if (toolbar != null) {
            this.f868a = new e(toolbar);
            toolbar.setNavigationOnClickListener(new a());
        } else if (activity instanceof c) {
            this.f868a = ((c) activity).getDrawerToggleDelegate();
        } else {
            this.f868a = new d(activity);
        }
        this.f869b = drawerLayout;
        this.f873f = i;
        this.g = i2;
        if (dVar == null) {
            this.f870c = new a.a.l.a.d(this.f868a.e());
        } else {
            this.f870c = dVar;
        }
        e();
    }
}
