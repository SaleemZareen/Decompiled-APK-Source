package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: PopupMenu.java */
/* JADX INFO: loaded from: classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.view.menu.g f1123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final androidx.appcompat.view.menu.l f1124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f1125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    c f1126e;

    /* JADX INFO: compiled from: PopupMenu.java */
    class a implements androidx.appcompat.view.menu.g.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            d dVar = h0.this.f1125d;
            if (dVar != null) {
                return dVar.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
        }
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            h0 h0Var = h0.this;
            c cVar = h0Var.f1126e;
            if (cVar != null) {
                cVar.a(h0Var);
            }
        }
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    public interface c {
        void a(h0 h0Var);
    }

    /* JADX INFO: compiled from: PopupMenu.java */
    public interface d {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public h0(Context context, View view) {
        this(context, view, 0);
    }

    public Menu a() {
        return this.f1123b;
    }

    public MenuInflater b() {
        return new a.a.o.g(this.f1122a);
    }

    public void c() {
        this.f1124c.k();
    }

    public h0(Context context, View view, int i) {
        this(context, view, i, a.a.a.I, 0);
    }

    public h0(Context context, View view, int i, int i2, int i3) {
        this.f1122a = context;
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        this.f1123b = gVar;
        gVar.V(new a());
        androidx.appcompat.view.menu.l lVar = new androidx.appcompat.view.menu.l(context, gVar, view, false, i2, i3);
        this.f1124c = lVar;
        lVar.h(i);
        lVar.i(new b());
    }
}
