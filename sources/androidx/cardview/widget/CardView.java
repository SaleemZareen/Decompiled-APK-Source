package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    private static final int[] m = {R.attr.colorBackground};
    private static final e n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1318f;
    private boolean g;
    int h;
    int i;
    final Rect j;
    final Rect k;
    private final d l;

    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Drawable f1319a;

        a() {
        }

        @Override // androidx.cardview.widget.d
        public void a(int i, int i2, int i3, int i4) {
            CardView.this.k.set(i, i2, i3, i4);
            CardView cardView = CardView.this;
            Rect rect = cardView.j;
            CardView.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
        }

        @Override // androidx.cardview.widget.d
        public View b() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.d
        public void c(int i, int i2) {
            CardView cardView = CardView.this;
            if (i > cardView.h) {
                CardView.super.setMinimumWidth(i);
            }
            CardView cardView2 = CardView.this;
            if (i2 > cardView2.i) {
                CardView.super.setMinimumHeight(i2);
            }
        }

        @Override // androidx.cardview.widget.d
        public void d(Drawable drawable) {
            this.f1319a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.d
        public boolean e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // androidx.cardview.widget.d
        public boolean f() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.d
        public Drawable g() {
            return this.f1319a;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            n = new b();
        } else if (i >= 17) {
            n = new androidx.cardview.widget.a();
        } else {
            n = new c();
        }
        n.f();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.d.a.f149a);
    }

    public ColorStateList getCardBackgroundColor() {
        return n.b(this.l);
    }

    public float getCardElevation() {
        return n.e(this.l);
    }

    public int getContentPaddingBottom() {
        return this.j.bottom;
    }

    public int getContentPaddingLeft() {
        return this.j.left;
    }

    public int getContentPaddingRight() {
        return this.j.right;
    }

    public int getContentPaddingTop() {
        return this.j.top;
    }

    public float getMaxCardElevation() {
        return n.a(this.l);
    }

    public boolean getPreventCornerOverlap() {
        return this.g;
    }

    public float getRadius() {
        return n.g(this.l);
    }

    public boolean getUseCompatPadding() {
        return this.f1318f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        e eVar = n;
        if (eVar instanceof b) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(eVar.i(this.l)), View.MeasureSpec.getSize(i)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(eVar.h(this.l)), View.MeasureSpec.getSize(i2)), mode2);
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        n.m(this.l, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f2) {
        n.k(this.l, f2);
    }

    public void setMaxCardElevation(float f2) {
        n.n(this.l, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        this.i = i;
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        this.h = i;
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.g) {
            this.g = z;
            n.l(this.l);
        }
    }

    public void setRadius(float f2) {
        n.d(this.l, f2);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f1318f != z) {
            this.f1318f = z;
            n.j(this.l);
        }
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.j = rect;
        this.k = new Rect();
        a aVar = new a();
        this.l = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.d.e.f156a, i, a.d.d.f155a);
        int i2 = a.d.e.f159d;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(i2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(m);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(a.d.b.f151b) : getResources().getColor(a.d.b.f150a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(a.d.e.f160e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(a.d.e.f161f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(a.d.e.g, 0.0f);
        this.f1318f = typedArrayObtainStyledAttributes.getBoolean(a.d.e.i, false);
        this.g = typedArrayObtainStyledAttributes.getBoolean(a.d.e.h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.k, dimensionPixelSize);
        float f2 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.f157b, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.d.e.f158c, 0);
        typedArrayObtainStyledAttributes.recycle();
        n.c(aVar, context, colorStateList, dimension, dimension2, f2);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        n.m(this.l, colorStateList);
    }
}
