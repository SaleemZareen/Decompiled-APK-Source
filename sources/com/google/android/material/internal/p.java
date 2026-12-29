package com.google.android.material.internal;

import a.h.l.c0;
import a.h.l.u;
import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: compiled from: ViewUtils.java */
    static class a implements a.h.l.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f7518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f7519b;

        a(c cVar, d dVar) {
            this.f7518a = cVar;
            this.f7519b = dVar;
        }

        @Override // a.h.l.q
        public c0 a(View view, c0 c0Var) {
            this.f7518a.a(view, c0Var, new d(this.f7519b));
            return c0Var;
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    static class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            u.j0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public interface c {
        c0 a(View view, c0 c0Var, d dVar);
    }

    public static void a(View view, c cVar) {
        u.y0(view, new a(cVar, new d(u.H(view), view.getPaddingTop(), u.G(view), view.getPaddingBottom())));
        f(view);
    }

    public static float b(Context context, int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static float c(View view) {
        float fW = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fW += u.w((View) parent);
        }
        return fW;
    }

    public static boolean d(View view) {
        return u.B(view) == 1;
    }

    public static PorterDuff.Mode e(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void f(View view) {
        if (u.R(view)) {
            u.j0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f7523d;

        public d(int i, int i2, int i3, int i4) {
            this.f7520a = i;
            this.f7521b = i2;
            this.f7522c = i3;
            this.f7523d = i4;
        }

        public d(d dVar) {
            this.f7520a = dVar.f7520a;
            this.f7521b = dVar.f7521b;
            this.f7522c = dVar.f7522c;
            this.f7523d = dVar.f7523d;
        }
    }
}
