package com.thebluealliance.spectrum;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* JADX INFO: loaded from: classes.dex */
public class SpectrumPalette extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11349f;
    private int g;
    private int[] h;
    private int i;
    private a j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private int s;
    private int t;
    private boolean u;
    private EventBus v;
    private List<com.thebluealliance.spectrum.e.a> w;

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    public SpectrumPalette(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = false;
        this.l = false;
        this.m = -1;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.r = false;
        this.s = 2;
        this.t = -1;
        this.u = false;
        this.w = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, d.f11356a, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(d.f11358c, 0);
        if (resourceId != 0) {
            this.h = getContext().getResources().getIntArray(resourceId);
        }
        this.k = typedArrayObtainStyledAttributes.getBoolean(d.f11357b, false);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.f11360e, 0);
        int i = typedArrayObtainStyledAttributes.getInt(d.f11359d, -1);
        this.m = i;
        if (i != -1) {
            this.l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.p = getPaddingTop();
        this.q = getPaddingBottom();
        h();
    }

    private int a(int i) {
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if ((this.f11349f * i3) + (i3 * 2 * this.g) > i) {
                return i2;
            }
            i2 = i3;
        }
    }

    private int b(int i) {
        int[] iArr = this.h;
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length / i;
        if (iArr.length % i != 0) {
            length++;
        }
        return length * (this.f11349f + (this.g * 2));
    }

    private int c(int i) {
        return i * (this.f11349f + (this.g * 2));
    }

    private com.thebluealliance.spectrum.e.a d(int i, int i2) {
        com.thebluealliance.spectrum.e.a aVar = new com.thebluealliance.spectrum.e.a(getContext(), i, i == i2, this.v);
        int i3 = this.f11349f;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i3, i3);
        int i4 = this.g;
        layoutParams.setMargins(i4, i4, i4, i4);
        aVar.setLayoutParams(layoutParams);
        int i5 = this.n;
        if (i5 != 0) {
            aVar.setOutlineWidth(i5);
        }
        this.w.add(aVar);
        return aVar;
    }

    private LinearLayout f() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        linearLayout.setGravity(1);
        return linearLayout;
    }

    private ImageView g() {
        ImageView imageView = new ImageView(getContext());
        int i = this.f11349f;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        int i2 = this.g;
        layoutParams.setMargins(i2, i2, i2, i2);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private int getOriginalPaddingBottom() {
        return this.q;
    }

    private int getOriginalPaddingTop() {
        return this.p;
    }

    private void h() {
        EventBus eventBus = new EventBus();
        this.v = eventBus;
        eventBus.register(this);
        this.f11349f = getResources().getDimensionPixelSize(com.thebluealliance.spectrum.a.f11351b);
        this.g = getResources().getDimensionPixelSize(com.thebluealliance.spectrum.a.f11350a);
        setOrientation(1);
    }

    private void i(int i, int i2, int i3, int i4) {
        this.r = true;
        setPadding(i, i2, i3, i4);
    }

    protected void e() {
        if (this.u && this.s == this.t) {
            return;
        }
        this.u = true;
        this.t = this.s;
        removeAllViews();
        if (this.h == null) {
            return;
        }
        LinearLayout linearLayoutF = f();
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.h;
            if (i >= iArr.length) {
                break;
            }
            linearLayoutF.addView(d(iArr[i], this.i));
            i2++;
            if (i2 == this.s) {
                addView(linearLayoutF);
                linearLayoutF = f();
                i2 = 0;
            }
            i++;
        }
        if (i2 > 0) {
            while (i2 < this.s) {
                linearLayoutF.addView(g());
                i2++;
            }
            addView(linearLayoutF);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.l) {
            size = c(this.m) + getPaddingLeft() + getPaddingRight();
            this.s = this.m;
        } else if (mode == 1073741824 || mode == Integer.MIN_VALUE) {
            this.s = a(size - (getPaddingLeft() + getPaddingRight()));
        } else {
            int iC = c(4) + getPaddingLeft() + getPaddingRight();
            this.s = 4;
            size = iC;
        }
        this.o = (size - ((c(this.s) + getPaddingLeft()) + getPaddingRight())) / 2;
        if (mode2 != 1073741824) {
            if (mode2 == Integer.MIN_VALUE) {
                int iB = b(this.s) + this.p + this.q;
                if (this.k) {
                    iB += this.o * 2;
                }
                size2 = Math.min(iB, size2);
            } else {
                size2 = b(this.s) + this.p + this.q;
                if (this.k) {
                    size2 += this.o * 2;
                }
            }
        }
        if (this.k) {
            i(getPaddingLeft(), this.p + this.o, getPaddingRight(), this.q + this.o);
        }
        e();
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Subscribe
    public void onSelectedColorChanged(com.thebluealliance.spectrum.e.c cVar) {
        int iA = cVar.a();
        this.i = iA;
        a aVar = this.j;
        if (aVar != null) {
            aVar.a(iA);
        }
    }

    public void setColors(int[] iArr) {
        this.h = iArr;
        this.u = false;
        e();
    }

    public void setFixedColumnCount(int i) {
        if (i <= 0) {
            this.l = false;
            this.m = -1;
            requestLayout();
            invalidate();
            return;
        }
        Log.d("spectrum", "set column count to " + i);
        this.l = true;
        this.m = i;
        requestLayout();
        invalidate();
    }

    public void setOnColorSelectedListener(a aVar) {
        this.j = aVar;
    }

    public void setOutlineWidth(int i) {
        this.n = i;
        Iterator<com.thebluealliance.spectrum.e.a> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().setOutlineWidth(i);
        }
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        if (this.r) {
            return;
        }
        this.p = i2;
        this.q = i4;
    }

    public void setSelectedColor(int i) {
        this.i = i;
        this.v.post(new com.thebluealliance.spectrum.e.c(i));
    }
}
