package b.d.a.d.q;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: CircularRevealFrameLayout.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends FrameLayout implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f2647f;

    @Override // b.d.a.d.q.d
    public void a() {
        this.f2647f.b();
    }

    @Override // b.d.a.d.q.d
    public void b() {
        this.f2647f.a();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        c cVar = this.f2647f;
        if (cVar != null) {
            cVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f2647f.d();
    }

    @Override // b.d.a.d.q.d
    public int getCircularRevealScrimColor() {
        return this.f2647f.e();
    }

    @Override // b.d.a.d.q.d
    public d.e getRevealInfo() {
        return this.f2647f.f();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.f2647f;
        return cVar != null ? cVar.g() : super.isOpaque();
    }

    @Override // b.d.a.d.q.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f2647f.h(drawable);
    }

    @Override // b.d.a.d.q.d
    public void setCircularRevealScrimColor(int i) {
        this.f2647f.i(i);
    }

    @Override // b.d.a.d.q.d
    public void setRevealInfo(d.e eVar) {
        this.f2647f.j(eVar);
    }
}
