package com.google.android.material.transformation;

import a.h.l.u;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7693a;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f7694f;
        final /* synthetic */ int g;
        final /* synthetic */ b.d.a.d.v.a h;

        a(View view, int i, b.d.a.d.v.a aVar) {
            this.f7694f = view;
            this.g = i;
            this.h = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f7694f.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f7693a == this.g) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                b.d.a.d.v.a aVar = this.h;
                expandableBehavior.H((View) aVar, this.f7694f, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f7693a = 0;
    }

    private boolean F(boolean z) {
        if (!z) {
            return this.f7693a == 1;
        }
        int i = this.f7693a;
        return i == 0 || i == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected b.d.a.d.v.a G(CoordinatorLayout coordinatorLayout, View view) {
        List<View> listR = coordinatorLayout.r(view);
        int size = listR.size();
        for (int i = 0; i < size; i++) {
            View view2 = listR.get(i);
            if (e(coordinatorLayout, view, view2)) {
                return (b.d.a.d.v.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean H(View view, View view2, boolean z, boolean z2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        b.d.a.d.v.a aVar = (b.d.a.d.v.a) view2;
        if (!F(aVar.a())) {
            return false;
        }
        this.f7693a = aVar.a() ? 1 : 2;
        return H((View) aVar, view, aVar.a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i) {
        b.d.a.d.v.a aVarG;
        if (u.S(view) || (aVarG = G(coordinatorLayout, view)) == null || !F(aVarG.a())) {
            return false;
        }
        int i2 = aVarG.a() ? 1 : 2;
        this.f7693a = i2;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i2, aVarG));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7693a = 0;
    }
}
