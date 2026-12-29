package com.chaos.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.i;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class PinView extends i {
    private static final InputFilter[] y = new InputFilter[0];
    private int i;
    private float j;
    private int k;
    private int l;
    private final Paint m;
    private final TextPaint n;
    private final Paint o;
    private ColorStateList p;
    private int q;
    private int r;
    private final Rect s;
    private final RectF t;
    private final Path u;
    private final PointF v;
    private ValueAnimator w;
    private boolean x;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            PinView.this.o.setTextSize(PinView.this.getTextSize() * fFloatValue);
            PinView.this.o.setAlpha((int) (255.0f * fFloatValue));
            PinView.this.postInvalidate();
        }
    }

    public PinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.chaos.view.a.f3654a);
    }

    private void b(Canvas canvas, int i) {
        Paint paintF = f(i);
        PointF pointF = this.v;
        canvas.drawCircle(pointF.x, pointF.y, paintF.getTextSize() / 2.0f, paintF);
    }

    private void c(Canvas canvas, int i) {
        boolean z;
        boolean z2;
        int i2;
        if (this.l == 0 && (i2 = this.i) > 1) {
            if (i == 0) {
                z = true;
            } else if (i == i2 - 1) {
                z = false;
            } else {
                z = false;
            }
            z2 = false;
            RectF rectF = this.t;
            int i3 = this.k;
            n(rectF, i3, i3, z, z2);
            canvas.drawPath(this.u, this.m);
        }
        z = true;
        z2 = true;
        RectF rectF2 = this.t;
        int i4 = this.k;
        n(rectF2, i4, i4, z, z2);
        canvas.drawPath(this.u, this.m);
    }

    private void d(Canvas canvas) {
        for (int i = 0; i < this.i; i++) {
            j(i);
            k();
            c(canvas, i);
            if (getText().length() > i) {
                if (g(getInputType())) {
                    b(canvas, i);
                } else {
                    e(canvas, i);
                }
            }
        }
    }

    private void e(Canvas canvas, int i) {
        Paint paintF = f(i);
        int i2 = i + 1;
        paintF.getTextBounds(getText().toString(), i, i2, this.s);
        PointF pointF = this.v;
        float f2 = pointF.x;
        float f3 = pointF.y;
        float fAbs = f2 - (Math.abs(this.s.width()) / 2);
        Rect rect = this.s;
        canvas.drawText(getText(), i, i2, fAbs - rect.left, (f3 + (Math.abs(rect.height()) / 2)) - this.s.bottom, paintF);
    }

    private Paint f(int i) {
        if (!this.x || i != getText().length() - 1) {
            return this.n;
        }
        this.o.setColor(this.n.getColor());
        return this.o;
    }

    private static boolean g(int i) {
        int i2 = i & 4095;
        return i2 == 129 || i2 == 225 || i2 == 18;
    }

    private void h() {
        setSelection(getText().length());
    }

    private void i() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 1.0f);
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(150L);
        this.w.setInterpolator(new DecelerateInterpolator());
        this.w.addUpdateListener(new a());
    }

    private void j(int i) {
        int width = getWidth();
        int i2 = this.i;
        int i3 = this.l;
        float f2 = this.j;
        float f3 = (((width - ((i2 - 1) * i3)) - (i2 * f2)) / 2.0f) + (i * f2) + (i3 * i);
        int i4 = this.r;
        float f4 = f3 + i4;
        float f5 = (f2 + f4) - (i4 * 2);
        float paddingTop = i4 + getPaddingTop();
        this.t.set(f4, paddingTop, f5, (this.j + paddingTop) - (this.r * 2));
    }

    private void k() {
        RectF rectF = this.t;
        float fAbs = rectF.left + (Math.abs(rectF.width()) / 2.0f);
        RectF rectF2 = this.t;
        this.v.set(fAbs, rectF2.top + (Math.abs(rectF2.height()) / 2.0f));
    }

    private void l() {
        ColorStateList colorStateList = this.p;
        boolean z = false;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(getDrawableState(), 0) : getCurrentTextColor();
        if (colorForState != this.q) {
            this.q = colorForState;
            z = true;
        }
        if (z) {
            invalidate();
        }
    }

    private void m() {
        this.m.setColor(this.q);
        this.m.setStrokeWidth(this.r);
        this.n.setColor(getCurrentTextColor());
    }

    private void n(RectF rectF, float f2, float f3, boolean z, boolean z2) {
        o(rectF, f2, f3, z, z2, z2, z);
    }

    private void o(RectF rectF, float f2, float f3, boolean z, boolean z2, boolean z3, boolean z4) {
        this.u.reset();
        float f4 = rectF.left;
        float f5 = rectF.top;
        float f6 = (rectF.right - f4) - (f2 * 2.0f);
        float f7 = (rectF.bottom - f5) - (2.0f * f3);
        this.u.moveTo(f4, f5 + f3);
        if (z) {
            float f8 = -f3;
            this.u.rQuadTo(0.0f, f8, f2, f8);
        } else {
            this.u.rLineTo(0.0f, -f3);
            this.u.rLineTo(f2, 0.0f);
        }
        this.u.rLineTo(f6, 0.0f);
        if (z2) {
            this.u.rQuadTo(f2, 0.0f, f2, f3);
        } else {
            this.u.rLineTo(f2, 0.0f);
            this.u.rLineTo(0.0f, f3);
        }
        this.u.rLineTo(0.0f, f7);
        if (z3) {
            this.u.rQuadTo(0.0f, f3, -f2, f3);
        } else {
            this.u.rLineTo(0.0f, f3);
            this.u.rLineTo(-f2, 0.0f);
        }
        this.u.rLineTo(-f6, 0.0f);
        if (z4) {
            float f9 = -f2;
            this.u.rQuadTo(f9, 0.0f, f9, -f3);
        } else {
            this.u.rLineTo(-f2, 0.0f);
            this.u.rLineTo(0.0f, -f3);
        }
        this.u.rLineTo(0.0f, -f7);
        this.u.close();
    }

    private void setMaxLength(int i) {
        if (i >= 0) {
            setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        } else {
            setFilters(y);
        }
    }

    @Override // androidx.appcompat.widget.i, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.p;
        if (colorStateList == null || colorStateList.isStateful()) {
            l();
        }
    }

    public ColorStateList getBorderColors() {
        return this.p;
    }

    public int getBorderWidth() {
        return this.r;
    }

    public int getBoxCount() {
        return this.i;
    }

    public float getBoxHeight() {
        return this.j;
    }

    public int getBoxMargin() {
        return this.l;
    }

    public int getBoxRadius() {
        return this.k;
    }

    public int getCurrentBorderColor() {
        return this.q;
    }

    @Override // android.widget.EditText, android.widget.TextView
    protected MovementMethod getDefaultMovementMethod() {
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        m();
        d(canvas);
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            h();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f2 = this.j;
        if (mode != 1073741824) {
            int i3 = this.i;
            size = Math.round(((i3 - 1) * this.l) + (i3 * f2) + getPaddingRight() + getPaddingLeft());
        }
        if (mode2 != 1073741824) {
            size2 = Math.round(f2 + getPaddingTop() + getPaddingBottom());
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (i2 != getText().length()) {
            h();
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ValueAnimator valueAnimator;
        super.onTextChanged(charSequence, i, i2, i3);
        if (i != charSequence.length()) {
            h();
        }
        if (this.x) {
            if (!(i3 - i2 > 0) || (valueAnimator = this.w) == null) {
                return;
            }
            valueAnimator.end();
            this.w.start();
        }
    }

    public void setAnimationEnable(boolean z) {
        this.x = z;
    }

    public void setBorderColor(int i) {
        this.p = ColorStateList.valueOf(i);
        l();
    }

    public void setBorderWidth(int i) {
        this.r = i;
    }

    public void setBoxCount(int i) {
        this.i = i;
        setMaxLength(i);
        requestLayout();
    }

    public void setBoxHeight(float f2) {
        this.j = f2;
    }

    public void setBoxMargin(int i) {
        this.l = i;
        requestLayout();
    }

    public void setBoxRadius(int i) {
        this.k = i;
    }

    public PinView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = -16777216;
        this.s = new Rect();
        this.t = new RectF();
        this.u = new Path();
        this.v = new PointF();
        this.x = false;
        Resources resources = getResources();
        Paint paint = new Paint(1);
        this.m = paint;
        paint.setStyle(Paint.Style.STROKE);
        TextPaint textPaint = new TextPaint(1);
        this.n = textPaint;
        textPaint.density = resources.getDisplayMetrics().density;
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(getTextSize());
        this.o = new TextPaint(textPaint);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.f3659a, i, 0);
        this.i = typedArrayObtainStyledAttributes.getInt(c.f3662d, 4);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(c.f3663e, resources.getDimensionPixelOffset(b.f3656b));
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(c.f3664f, resources.getDimensionPixelOffset(b.f3657c));
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(c.f3661c, resources.getDimensionPixelOffset(b.f3655a));
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(c.g, resources.getDimensionPixelOffset(b.f3658d));
        this.p = typedArrayObtainStyledAttributes.getColorStateList(c.f3660b);
        typedArrayObtainStyledAttributes.recycle();
        setMaxLength(this.i);
        paint.setStrokeWidth(this.r);
        i();
        setCursorVisible(false);
        setTextIsSelectable(false);
    }

    public void setBorderColor(ColorStateList colorStateList) {
        Objects.requireNonNull(colorStateList);
        this.p = colorStateList;
        l();
    }
}
