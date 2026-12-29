package a.a.o;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;

/* JADX INFO: compiled from: SupportActionModeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f98a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f99b;

    /* JADX INFO: compiled from: SupportActionModeWrapper.java */
    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<f> f102c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a.e.g<Menu, Menu> f103d = new a.e.g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f101b = context;
            this.f100a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f103d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f101b, (a.h.g.a.a) menu);
            this.f103d.put(menu, oVar);
            return oVar;
        }

        @Override // a.a.o.b.a
        public boolean a(b bVar, Menu menu) {
            return this.f100a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // a.a.o.b.a
        public void b(b bVar) {
            this.f100a.onDestroyActionMode(e(bVar));
        }

        @Override // a.a.o.b.a
        public boolean c(b bVar, MenuItem menuItem) {
            return this.f100a.onActionItemClicked(e(bVar), new j(this.f101b, (a.h.g.a.b) menuItem));
        }

        @Override // a.a.o.b.a
        public boolean d(b bVar, Menu menu) {
            return this.f100a.onCreateActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f102c.size();
            for (int i = 0; i < size; i++) {
                f fVar = this.f102c.get(i);
                if (fVar != null && fVar.f99b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f101b, bVar);
            this.f102c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f98a = context;
        this.f99b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f99b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f99b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f98a, (a.h.g.a.a) this.f99b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f99b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f99b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f99b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f99b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f99b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f99b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f99b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f99b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f99b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f99b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f99b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.f99b.s(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.f99b.n(i);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.f99b.q(i);
    }
}
