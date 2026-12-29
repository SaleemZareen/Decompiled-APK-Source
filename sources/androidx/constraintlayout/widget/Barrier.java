package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {
    private int n;
    private int o;
    private a.f.b.k.a p;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void p(a.f.b.k.e eVar, int i, boolean z) {
        this.o = i;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = this.n;
            if (i2 == 5) {
                this.o = 0;
            } else if (i2 == 6) {
                this.o = 1;
            }
        } else if (z) {
            int i3 = this.n;
            if (i3 == 5) {
                this.o = 1;
            } else if (i3 == 6) {
                this.o = 0;
            }
        } else {
            int i4 = this.n;
            if (i4 == 5) {
                this.o = 0;
            } else if (i4 == 6) {
                this.o = 1;
            }
        }
        if (eVar instanceof a.f.b.k.a) {
            ((a.f.b.k.a) eVar).j1(this.o);
        }
    }

    public int getMargin() {
        return this.p.f1();
    }

    public int getType() {
        return this.n;
    }

    @Override // androidx.constraintlayout.widget.b
    protected void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.p = new a.f.b.k.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.J0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == i.S0) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == i.R0) {
                    this.p.i1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == i.T0) {
                    this.p.k1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.i = this.p;
        n();
    }

    @Override // androidx.constraintlayout.widget.b
    public void i(a.f.b.k.e eVar, boolean z) {
        p(eVar, this.n, z);
    }

    public boolean o() {
        return this.p.d1();
    }

    public void setAllowsGoneWidget(boolean z) {
        this.p.i1(z);
    }

    public void setDpMargin(int i) {
        this.p.k1((int) ((i * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i) {
        this.p.k1(i);
    }

    public void setType(int i) {
        this.n = i;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
