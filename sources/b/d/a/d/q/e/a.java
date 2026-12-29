package b.d.a.d.q.e;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import b.d.a.d.q.c;
import b.d.a.d.q.d;

/* JADX INFO: compiled from: CircularRevealCardView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b.d.a.d.o.a implements d {
    private final c w;

    @Override // b.d.a.d.q.d
    public void a() {
        this.w.b();
    }

    @Override // b.d.a.d.q.d
    public void b() {
        this.w.a();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        c cVar = this.w;
        if (cVar != null) {
            cVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.w.d();
    }

    @Override // b.d.a.d.q.d
    public int getCircularRevealScrimColor() {
        return this.w.e();
    }

    @Override // b.d.a.d.q.d
    public d.e getRevealInfo() {
        return this.w.f();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.w;
        return cVar != null ? cVar.g() : super.isOpaque();
    }

    @Override // b.d.a.d.q.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.w.h(drawable);
    }

    @Override // b.d.a.d.q.d
    public void setCircularRevealScrimColor(int i) {
        this.w.i(i);
    }

    @Override // b.d.a.d.q.d
    public void setRevealInfo(d.e eVar) {
        this.w.j(eVar);
    }
}
