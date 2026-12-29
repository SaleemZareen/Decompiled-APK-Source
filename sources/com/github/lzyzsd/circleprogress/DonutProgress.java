package com.github.lzyzsd.circleprogress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class DonutProgress extends View {
    private String A;
    private String B;
    private float C;
    private String D;
    private float E;
    private final float F;
    private final int G;
    private final int H;
    private final int I;
    private final int J;
    private final float K;
    private final float L;
    private final int M;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f4388f;
    private Paint g;
    private Paint h;
    protected Paint i;
    protected Paint j;
    private RectF k;
    private RectF l;
    private int m;
    private boolean n;
    private float o;
    private int p;
    private int q;
    private float r;
    private int s;
    private int t;
    private int u;
    private int v;
    private float w;
    private float x;
    private int y;
    private String z;

    public DonutProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int c(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        int i2 = this.M;
        return mode == Integer.MIN_VALUE ? Math.min(i2, size) : i2;
    }

    private float getProgressAngle() {
        return (getProgress() / this.s) * 360.0f;
    }

    protected void a(TypedArray typedArray) {
        this.t = typedArray.getColor(a.f4392d, this.G);
        this.u = typedArray.getColor(a.r, this.H);
        this.n = typedArray.getBoolean(a.m, true);
        this.m = typedArray.getResourceId(a.i, 0);
        setMax(typedArray.getInt(a.j, 100));
        setProgress(typedArray.getFloat(a.l, 0.0f));
        this.w = typedArray.getDimension(a.f4393e, this.F);
        this.x = typedArray.getDimension(a.s, this.F);
        if (this.n) {
            int i = a.k;
            if (typedArray.getString(i) != null) {
                this.z = typedArray.getString(i);
            }
            int i2 = a.n;
            if (typedArray.getString(i2) != null) {
                this.A = typedArray.getString(i2);
            }
            int i3 = a.o;
            if (typedArray.getString(i3) != null) {
                this.B = typedArray.getString(i3);
            }
            this.p = typedArray.getColor(a.p, this.I);
            this.o = typedArray.getDimension(a.q, this.K);
            this.C = typedArray.getDimension(a.h, this.L);
            this.q = typedArray.getColor(a.g, this.J);
            this.D = typedArray.getString(a.f4394f);
        }
        this.C = typedArray.getDimension(a.h, this.L);
        this.q = typedArray.getColor(a.g, this.J);
        this.D = typedArray.getString(a.f4394f);
        this.v = typedArray.getInt(a.f4391c, 0);
        this.y = typedArray.getColor(a.f4390b, 0);
    }

    protected void b() {
        if (this.n) {
            TextPaint textPaint = new TextPaint();
            this.i = textPaint;
            textPaint.setColor(this.p);
            this.i.setTextSize(this.o);
            this.i.setAntiAlias(true);
            TextPaint textPaint2 = new TextPaint();
            this.j = textPaint2;
            textPaint2.setColor(this.q);
            this.j.setTextSize(this.C);
            this.j.setAntiAlias(true);
        }
        Paint paint = new Paint();
        this.f4388f = paint;
        paint.setColor(this.t);
        this.f4388f.setStyle(Paint.Style.STROKE);
        this.f4388f.setAntiAlias(true);
        this.f4388f.setStrokeWidth(this.w);
        Paint paint2 = new Paint();
        this.g = paint2;
        paint2.setColor(this.u);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setAntiAlias(true);
        this.g.setStrokeWidth(this.x);
        Paint paint3 = new Paint();
        this.h = paint3;
        paint3.setColor(this.y);
        this.h.setAntiAlias(true);
    }

    public int getAttributeResourceId() {
        return this.m;
    }

    public int getFinishedStrokeColor() {
        return this.t;
    }

    public float getFinishedStrokeWidth() {
        return this.w;
    }

    public int getInnerBackgroundColor() {
        return this.y;
    }

    public String getInnerBottomText() {
        return this.D;
    }

    public int getInnerBottomTextColor() {
        return this.q;
    }

    public float getInnerBottomTextSize() {
        return this.C;
    }

    public int getMax() {
        return this.s;
    }

    public String getPrefixText() {
        return this.z;
    }

    public float getProgress() {
        return this.r;
    }

    public int getStartingDegree() {
        return this.v;
    }

    public String getSuffixText() {
        return this.A;
    }

    public String getText() {
        return this.B;
    }

    public int getTextColor() {
        return this.p;
    }

    public float getTextSize() {
        return this.o;
    }

    public int getUnfinishedStrokeColor() {
        return this.u;
    }

    public float getUnfinishedStrokeWidth() {
        return this.x;
    }

    @Override // android.view.View
    public void invalidate() {
        b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fMax = Math.max(this.w, this.x);
        this.k.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        this.l.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.w, this.x)) + Math.abs(this.w - this.x)) / 2.0f, this.h);
        canvas.drawArc(this.k, getStartingDegree(), getProgressAngle(), false, this.f4388f);
        canvas.drawArc(this.l, getProgressAngle() + getStartingDegree(), 360.0f - getProgressAngle(), false, this.g);
        if (this.n) {
            String str = this.B;
            if (str == null) {
                str = this.z + this.r + this.A;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (getWidth() - this.i.measureText(str)) / 2.0f, (getWidth() - (this.i.descent() + this.i.ascent())) / 2.0f, this.i);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.j.setTextSize(this.C);
                canvas.drawText(getInnerBottomText(), (getWidth() - this.j.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.E) - ((this.i.descent() + this.i.ascent()) / 2.0f), this.j);
            }
        }
        if (this.m != 0) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), this.m);
            canvas.drawBitmap(bitmapDecodeResource, (getWidth() - bitmapDecodeResource.getWidth()) / 2.0f, (getHeight() - bitmapDecodeResource.getHeight()) / 2.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(c(i), c(i2));
        this.E = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.p = bundle.getInt("text_color");
        this.o = bundle.getFloat("text_size");
        this.C = bundle.getFloat("inner_bottom_text_size");
        this.D = bundle.getString("inner_bottom_text");
        this.q = bundle.getInt("inner_bottom_text_color");
        this.t = bundle.getInt("finished_stroke_color");
        this.u = bundle.getInt("unfinished_stroke_color");
        this.w = bundle.getFloat("finished_stroke_width");
        this.x = bundle.getFloat("unfinished_stroke_width");
        this.y = bundle.getInt("inner_background_color");
        this.m = bundle.getInt("inner_drawable");
        b();
        setMax(bundle.getInt("max"));
        setStartingDegree(bundle.getInt("starting_degree"));
        setProgress(bundle.getFloat("progress"));
        this.z = bundle.getString("prefix");
        this.A = bundle.getString("suffix");
        this.B = bundle.getString("text");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putInt("max", getMax());
        bundle.putInt("starting_degree", getStartingDegree());
        bundle.putFloat("progress", getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putString("text", getText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putFloat("unfinished_stroke_width", getUnfinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        bundle.putInt("inner_drawable", getAttributeResourceId());
        return bundle;
    }

    public void setAttributeResourceId(int i) {
        this.m = i;
    }

    public void setDonut_progress(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setProgress(Integer.parseInt(str));
    }

    public void setFinishedStrokeColor(int i) {
        this.t = i;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f2) {
        this.w = f2;
        invalidate();
    }

    public void setInnerBackgroundColor(int i) {
        this.y = i;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.D = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setInnerBottomTextSize(float f2) {
        this.C = f2;
        invalidate();
    }

    public void setMax(int i) {
        if (i > 0) {
            this.s = i;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.z = str;
        invalidate();
    }

    public void setProgress(float f2) {
        this.r = f2;
        if (f2 > getMax()) {
            this.r %= getMax();
        }
        invalidate();
    }

    public void setShowText(boolean z) {
        this.n = z;
    }

    public void setStartingDegree(int i) {
        this.v = i;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.A = str;
        invalidate();
    }

    public void setText(String str) {
        this.B = str;
        invalidate();
    }

    public void setTextColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setTextSize(float f2) {
        this.o = f2;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i) {
        this.u = i;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f2) {
        this.x = f2;
        invalidate();
    }

    public DonutProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new RectF();
        this.l = new RectF();
        this.m = 0;
        this.r = 0.0f;
        this.z = BuildConfig.FLAVOR;
        this.A = "%";
        this.B = null;
        this.G = Color.rgb(66, 145, 241);
        this.H = Color.rgb(204, 204, 204);
        this.I = Color.rgb(66, 145, 241);
        this.J = Color.rgb(66, 145, 241);
        this.K = b.b(getResources(), 18.0f);
        this.M = (int) b.a(getResources(), 100.0f);
        this.F = b.a(getResources(), 10.0f);
        this.L = b.b(getResources(), 18.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, a.f4389a, i, 0);
        a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        b();
    }
}
