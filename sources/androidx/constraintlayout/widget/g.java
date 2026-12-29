package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;

/* JADX INFO: compiled from: Placeholder.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1406f;
    private View g;
    private int h;

    public void a(ConstraintLayout constraintLayout) {
        if (this.g == null) {
            return;
        }
        ConstraintLayout.b bVar = (ConstraintLayout.b) getLayoutParams();
        ConstraintLayout.b bVar2 = (ConstraintLayout.b) this.g.getLayoutParams();
        bVar2.m0.T0(0);
        a.f.b.k.e.b bVarY = bVar.m0.y();
        a.f.b.k.e.b bVar3 = a.f.b.k.e.b.FIXED;
        if (bVarY != bVar3) {
            bVar.m0.U0(bVar2.m0.R());
        }
        if (bVar.m0.O() != bVar3) {
            bVar.m0.v0(bVar2.m0.v());
        }
        bVar2.m0.T0(8);
    }

    public void b(ConstraintLayout constraintLayout) {
        if (this.f1406f == -1 && !isInEditMode()) {
            setVisibility(this.h);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f1406f);
        this.g = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.b) viewFindViewById.getLayoutParams()).a0 = true;
            this.g.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.g;
    }

    public int getEmptyVisibility() {
        return this.h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.f1406f == i) {
            return;
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.g.getLayoutParams()).a0 = false;
            this.g = null;
        }
        this.f1406f = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.h = i;
    }
}
