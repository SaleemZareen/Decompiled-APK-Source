package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Path;

/* JADX INFO: compiled from: LineScatterCandleRadarRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Path f2238f;

    public h(b.c.a.a.a.a aVar, b.c.a.a.i.j jVar) {
        super(aVar, jVar);
        this.f2238f = new Path();
    }

    protected void k(Canvas canvas, float f2, float f3, b.c.a.a.f.b.f fVar) {
        this.f2227d.setColor(fVar.Y());
        this.f2227d.setStrokeWidth(fVar.Q());
        this.f2227d.setPathEffect(fVar.r());
        if (fVar.j0()) {
            this.f2238f.reset();
            this.f2238f.moveTo(f2, this.f2240a.j());
            this.f2238f.lineTo(f2, this.f2240a.f());
            canvas.drawPath(this.f2238f, this.f2227d);
        }
        if (fVar.n0()) {
            this.f2238f.reset();
            this.f2238f.moveTo(this.f2240a.h(), f3);
            this.f2238f.lineTo(this.f2240a.i(), f3);
            canvas.drawPath(this.f2238f, this.f2227d);
        }
    }
}
