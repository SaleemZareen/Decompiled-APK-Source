package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.google.android.material.progressindicator.c;

/* JADX INFO: compiled from: DeterminateDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public final class d<S extends c> extends e {
    private static final a.k.a.c<d> z = new a("indicatorLevel");
    private f<S> u;
    private final a.k.a.e v;
    private final a.k.a.d w;
    private float x;
    private boolean y;

    /* JADX INFO: compiled from: DeterminateDrawable.java */
    static class a extends a.k.a.c<d> {
        a(String str) {
            super(str);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(d dVar) {
            return dVar.w() * 10000.0f;
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(d dVar, float f2) {
            dVar.y(f2 / 10000.0f);
        }
    }

    d(Context context, c cVar, f<S> fVar) {
        super(context, cVar);
        this.y = false;
        x(fVar);
        a.k.a.e eVar = new a.k.a.e();
        this.v = eVar;
        eVar.d(1.0f);
        eVar.f(50.0f);
        a.k.a.d dVar = new a.k.a.d(this, z);
        this.w = dVar;
        dVar.p(eVar);
        m(1.0f);
    }

    public static d<l> u(Context context, l lVar) {
        return new d<>(context, lVar, new i(lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float w() {
        return this.x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(float f2) {
        this.x = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.u.g(canvas, g());
            this.u.c(canvas, this.r);
            this.u.b(canvas, this.r, 0.0f, w(), b.d.a.d.r.a.a(this.g.f7535c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.u.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.u.e();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.w.b();
        y(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.y) {
            this.w.b();
            y(i / 10000.0f);
            return true;
        }
        this.w.i(w() * 10000.0f);
        this.w.m(i);
        return true;
    }

    @Override // com.google.android.material.progressindicator.e
    boolean q(boolean z2, boolean z3, boolean z4) {
        boolean zQ = super.q(z2, z3, z4);
        float fA = this.h.a(this.f7539f.getContentResolver());
        if (fA == 0.0f) {
            this.y = true;
        } else {
            this.y = false;
            this.v.f(50.0f / fA);
        }
        return zQ;
    }

    f<S> v() {
        return this.u;
    }

    void x(f<S> fVar) {
        this.u = fVar;
        fVar.f(this);
    }

    void z(float f2) {
        setLevel((int) (f2 * 10000.0f));
    }
}
