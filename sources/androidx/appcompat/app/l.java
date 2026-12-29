package androidx.appcompat.app;

import a.h.l.u;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.t0;
import androidx.appcompat.widget.y;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: ToolbarActionBar.java */
/* JADX INFO: loaded from: classes.dex */
class l extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    y f928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Window.Callback f930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<androidx.appcompat.app.a.b> f933f = new ArrayList<>();
    private final Runnable g = new a();
    private final Toolbar.f h;

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.z();
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    class b implements Toolbar.f {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.f
        public boolean onMenuItemClick(MenuItem menuItem) {
            return l.this.f930c.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class c implements androidx.appcompat.view.menu.m.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f936f;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z) {
            if (this.f936f) {
                return;
            }
            this.f936f = true;
            l.this.f928a.i();
            Window.Callback callback = l.this.f930c;
            if (callback != null) {
                callback.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            }
            this.f936f = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callback = l.this.f930c;
            if (callback == null) {
                return false;
            }
            callback.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private final class d implements androidx.appcompat.view.menu.g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            l lVar = l.this;
            if (lVar.f930c != null) {
                if (lVar.f928a.b()) {
                    l.this.f930c.onPanelClosed(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
                } else if (l.this.f930c.onPreparePanel(0, null, gVar)) {
                    l.this.f930c.onMenuOpened(R.styleable.AppCompatTheme_textColorAlertDialogListItem, gVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: ToolbarActionBar.java */
    private class e extends a.a.o.i {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // a.a.o.i, android.view.Window.Callback
        public View onCreatePanelView(int i) {
            return i == 0 ? new View(l.this.f928a.c()) : super.onCreatePanelView(i);
        }

        @Override // a.a.o.i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (zOnPreparePanel) {
                l lVar = l.this;
                if (!lVar.f929b) {
                    lVar.f928a.d();
                    l.this.f929b = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    l(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.h = bVar;
        this.f928a = new t0(toolbar, false);
        e eVar = new e(callback);
        this.f930c = eVar;
        this.f928a.setWindowCallback(eVar);
        toolbar.setOnMenuItemClickListener(bVar);
        this.f928a.setWindowTitle(charSequence);
    }

    private Menu x() {
        if (!this.f931d) {
            this.f928a.j(new c(), new d());
            this.f931d = true;
        }
        return this.f928a.r();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        return this.f928a.f();
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        if (!this.f928a.o()) {
            return false;
        }
        this.f928a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z) {
        if (z == this.f932e) {
            return;
        }
        this.f932e = z;
        int size = this.f933f.size();
        for (int i = 0; i < size; i++) {
            this.f933f.get(i).a(z);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f928a.q();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        return this.f928a.c();
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f928a.m().removeCallbacks(this.g);
        u.e0(this.f928a.m(), this.g);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.a
    void n() {
        this.f928a.m().removeCallbacks(this.g);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i, KeyEvent keyEvent) {
        Menu menuX = x();
        if (menuX == null) {
            return false;
        }
        menuX.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuX.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean q() {
        return this.f928a.g();
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void s(int i) {
        this.f928a.t(i);
    }

    @Override // androidx.appcompat.app.a
    public void t(Drawable drawable) {
        this.f928a.y(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z) {
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f928a.setWindowTitle(charSequence);
    }

    public Window.Callback y() {
        return this.f930c;
    }

    void z() {
        Menu menuX = x();
        androidx.appcompat.view.menu.g gVar = menuX instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menuX : null;
        if (gVar != null) {
            gVar.h0();
        }
        try {
            menuX.clear();
            if (!this.f930c.onCreatePanelMenu(0, menuX) || !this.f930c.onPreparePanel(0, null, menuX)) {
                menuX.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.g0();
            }
        }
    }
}
