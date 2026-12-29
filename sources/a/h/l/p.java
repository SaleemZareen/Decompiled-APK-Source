package a.h.l;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: NestedScrollingParentHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f487b;

    public p(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f486a | this.f487b;
    }

    public void b(View view, View view2, int i) {
        c(view, view2, i, 0);
    }

    public void c(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f487b = i;
        } else {
            this.f486a = i;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i) {
        if (i == 1) {
            this.f487b = 0;
        } else {
            this.f486a = 0;
        }
    }
}
