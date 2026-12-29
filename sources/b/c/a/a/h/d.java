package b.c.a.a.h;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.github.mikephil.charting.data.Entry;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: DataRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b.c.a.a.a.a f2225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Paint f2226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Paint f2227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Paint f2228e;

    public d(b.c.a.a.a.a aVar, b.c.a.a.i.j jVar) {
        super(jVar);
        this.f2225b = aVar;
        Paint paint = new Paint(1);
        this.f2226c = paint;
        paint.setStyle(Paint.Style.FILL);
        new Paint(4);
        Paint paint2 = new Paint(1);
        this.f2228e = paint2;
        paint2.setColor(Color.rgb(63, 63, 63));
        this.f2228e.setTextAlign(Paint.Align.CENTER);
        this.f2228e.setTextSize(b.c.a.a.i.i.e(9.0f));
        Paint paint3 = new Paint(1);
        this.f2227d = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        this.f2227d.setStrokeWidth(2.0f);
        this.f2227d.setColor(Color.rgb(255, 187, R.styleable.AppCompatTheme_windowActionBar));
    }

    protected void a(b.c.a.a.f.b.d dVar) {
        this.f2228e.setTypeface(dVar.e());
        this.f2228e.setTextSize(dVar.b0());
    }

    public abstract void b(Canvas canvas);

    public abstract void c(Canvas canvas);

    public abstract void d(Canvas canvas, b.c.a.a.e.c[] cVarArr);

    public void e(Canvas canvas, b.c.a.a.d.d dVar, float f2, Entry entry, int i, float f3, float f4, int i2) {
        this.f2228e.setColor(i2);
        canvas.drawText(dVar.a(f2, entry, i, this.f2240a), f3, f4, this.f2228e);
    }

    public abstract void f(Canvas canvas);

    public abstract void g();

    protected boolean h(b.c.a.a.f.a.c cVar) {
        return ((float) cVar.getData().h()) < ((float) cVar.getMaxVisibleCount()) * this.f2240a.q();
    }
}
