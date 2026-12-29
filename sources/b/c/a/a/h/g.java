package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: LineRadarRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends h {
    public g(b.c.a.a.a.a aVar, b.c.a.a.i.j jVar) {
        super(aVar, jVar);
    }

    private boolean l() {
        return b.c.a.a.i.i.s() >= 18;
    }

    protected void m(Canvas canvas, Path path, int i, int i2) {
        int i3 = (i & 16777215) | (i2 << 24);
        if (l()) {
            int iSave = canvas.save();
            canvas.clipPath(path);
            canvas.drawColor(i3);
            canvas.restoreToCount(iSave);
            return;
        }
        Paint.Style style = this.f2226c.getStyle();
        int color = this.f2226c.getColor();
        this.f2226c.setStyle(Paint.Style.FILL);
        this.f2226c.setColor(i3);
        canvas.drawPath(path, this.f2226c);
        this.f2226c.setColor(color);
        this.f2226c.setStyle(style);
    }

    protected void n(Canvas canvas, Path path, Drawable drawable) {
        if (!l()) {
            throw new RuntimeException("Fill-drawables not (yet) supported below API level 18, this code was run on API level " + b.c.a.a.i.i.s() + ".");
        }
        int iSave = canvas.save();
        canvas.clipPath(path);
        drawable.setBounds((int) this.f2240a.h(), (int) this.f2240a.j(), (int) this.f2240a.i(), (int) this.f2240a.f());
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }
}
