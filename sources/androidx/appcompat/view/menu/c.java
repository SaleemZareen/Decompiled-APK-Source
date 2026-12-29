package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.e.g<a.h.g.a.b, MenuItem> f971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a.e.g<a.h.g.a.c, SubMenu> f972c;

    c(Context context) {
        this.f970a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof a.h.g.a.b)) {
            return menuItem;
        }
        a.h.g.a.b bVar = (a.h.g.a.b) menuItem;
        if (this.f971b == null) {
            this.f971b = new a.e.g<>();
        }
        MenuItem menuItem2 = this.f971b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f970a, bVar);
        this.f971b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof a.h.g.a.c)) {
            return subMenu;
        }
        a.h.g.a.c cVar = (a.h.g.a.c) subMenu;
        if (this.f972c == null) {
            this.f972c = new a.e.g<>();
        }
        SubMenu subMenu2 = this.f972c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        s sVar = new s(this.f970a, cVar);
        this.f972c.put(cVar, sVar);
        return sVar;
    }

    final void e() {
        a.e.g<a.h.g.a.b, MenuItem> gVar = this.f971b;
        if (gVar != null) {
            gVar.clear();
        }
        a.e.g<a.h.g.a.c, SubMenu> gVar2 = this.f972c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void f(int i) {
        if (this.f971b == null) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f971b.size()) {
            if (this.f971b.i(i2).getGroupId() == i) {
                this.f971b.k(i2);
                i2--;
            }
            i2++;
        }
    }

    final void g(int i) {
        if (this.f971b == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f971b.size(); i2++) {
            if (this.f971b.i(i2).getItemId() == i) {
                this.f971b.k(i2);
                return;
            }
        }
    }
}
