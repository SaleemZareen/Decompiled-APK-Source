package de.hdodenhof.circleimageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes2.dex */
public class CircleImageView extends ImageView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f11366f;
    private final RectF g;
    private final Matrix h;
    private final Paint i;
    private final Paint j;
    private final Paint k;
    private int l;
    private int m;
    private int n;
    private Bitmap o;
    private BitmapShader p;
    private int q;
    private int r;
    private float s;
    private float t;
    private ColorFilter u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private static final ImageView.ScaleType z = ImageView.ScaleType.CENTER_CROP;
    private static final Bitmap.Config A = Bitmap.Config.ARGB_8888;

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        Paint paint = this.i;
        if (paint != null) {
            paint.setColorFilter(this.u);
        }
    }

    private RectF b() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int iMin = Math.min(width, height);
        float paddingLeft = getPaddingLeft() + ((width - iMin) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - iMin) / 2.0f);
        float f2 = iMin;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f2, f2 + paddingTop);
    }

    private Bitmap c(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, A) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), A);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private void d() {
        super.setScaleType(z);
        this.v = true;
        if (this.w) {
            f();
            this.w = false;
        }
    }

    private void e() {
        if (this.y) {
            this.o = null;
        } else {
            this.o = c(getDrawable());
        }
        f();
    }

    private void f() {
        int i;
        if (!this.v) {
            this.w = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.o == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.o;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.p = new BitmapShader(bitmap, tileMode, tileMode);
        this.i.setAntiAlias(true);
        this.i.setShader(this.p);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setAntiAlias(true);
        this.j.setColor(this.l);
        this.j.setStrokeWidth(this.m);
        this.k.setStyle(Paint.Style.FILL);
        this.k.setAntiAlias(true);
        this.k.setColor(this.n);
        this.r = this.o.getHeight();
        this.q = this.o.getWidth();
        this.g.set(b());
        this.t = Math.min((this.g.height() - this.m) / 2.0f, (this.g.width() - this.m) / 2.0f);
        this.f11366f.set(this.g);
        if (!this.x && (i = this.m) > 0) {
            this.f11366f.inset(i - 1.0f, i - 1.0f);
        }
        this.s = Math.min(this.f11366f.height() / 2.0f, this.f11366f.width() / 2.0f);
        a();
        g();
        invalidate();
    }

    private void g() {
        float fWidth;
        float fHeight;
        this.h.set(null);
        float fWidth2 = 0.0f;
        if (this.q * this.f11366f.height() > this.f11366f.width() * this.r) {
            fWidth = this.f11366f.height() / this.r;
            fWidth2 = (this.f11366f.width() - (this.q * fWidth)) * 0.5f;
            fHeight = 0.0f;
        } else {
            fWidth = this.f11366f.width() / this.q;
            fHeight = (this.f11366f.height() - (this.r * fWidth)) * 0.5f;
        }
        this.h.setScale(fWidth, fWidth);
        Matrix matrix = this.h;
        RectF rectF = this.f11366f;
        matrix.postTranslate(((int) (fWidth2 + 0.5f)) + rectF.left, ((int) (fHeight + 0.5f)) + rectF.top);
        this.p.setLocalMatrix(this.h);
    }

    public int getBorderColor() {
        return this.l;
    }

    public int getBorderWidth() {
        return this.m;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.u;
    }

    @Deprecated
    public int getFillColor() {
        return this.n;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return z;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.y) {
            super.onDraw(canvas);
            return;
        }
        if (this.o == null) {
            return;
        }
        if (this.n != 0) {
            canvas.drawCircle(this.f11366f.centerX(), this.f11366f.centerY(), this.s, this.k);
        }
        canvas.drawCircle(this.f11366f.centerX(), this.f11366f.centerY(), this.s, this.i);
        if (this.m > 0) {
            canvas.drawCircle(this.g.centerX(), this.g.centerY(), this.t, this.j);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z2) {
        if (z2) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i) {
        if (i == this.l) {
            return;
        }
        this.l = i;
        this.j.setColor(i);
        invalidate();
    }

    @Deprecated
    public void setBorderColorResource(int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public void setBorderOverlay(boolean z2) {
        if (z2 == this.x) {
            return;
        }
        this.x = z2;
        f();
    }

    public void setBorderWidth(int i) {
        if (i == this.m) {
            return;
        }
        this.m = i;
        f();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.u) {
            return;
        }
        this.u = colorFilter;
        a();
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z2) {
        if (this.y == z2) {
            return;
        }
        this.y = z2;
        e();
    }

    @Deprecated
    public void setFillColor(int i) {
        if (i == this.n) {
            return;
        }
        this.n = i;
        this.k.setColor(i);
        invalidate();
    }

    @Deprecated
    public void setFillColorResource(int i) {
        setFillColor(getContext().getResources().getColor(i));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        e();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        e();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        f();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        f();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != z) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f11366f = new RectF();
        this.g = new RectF();
        this.h = new Matrix();
        this.i = new Paint();
        this.j = new Paint();
        this.k = new Paint();
        this.l = -16777216;
        this.m = 0;
        this.n = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f11367a, i, 0);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.f11370d, 0);
        this.l = typedArrayObtainStyledAttributes.getColor(a.f11368b, -16777216);
        this.x = typedArrayObtainStyledAttributes.getBoolean(a.f11369c, false);
        this.n = typedArrayObtainStyledAttributes.getColor(a.f11371e, 0);
        typedArrayObtainStyledAttributes.recycle();
        d();
    }
}
