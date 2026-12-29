package com.jbs.hk.c.chart;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.RelativeLayout;
import com.jbs.hk.c.R;
import com.jbs.hk.c.app.MyApplication;
import com.jbs.hk.c.chart.util.GenColorException;
import com.jbs.hk.c.database.Hkb_category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CircleChartView extends RelativeLayout implements com.jbs.hk.c.chart.m.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    h f10120f;
    private com.jbs.hk.c.chart.m.b g;
    private long h;
    private e i;
    private int j;
    private boolean k;
    private boolean l;
    private List<Hkb_category> m;

    class a implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f f10121a;

        a(CircleChartView circleChartView, CircleChartView circleChartView2, f fVar) {
            this.f10121a = fVar;
        }

        @Override // com.jbs.hk.c.chart.j.b
        public void a(float f2, float f3, float f4) {
            this.f10121a.i(f2, f3, f4);
        }
    }

    public CircleChartView(Context context, AttributeSet attributeSet) {
        float f2;
        float f3;
        boolean z;
        super(context, attributeSet);
        this.f10120f = null;
        this.j = -65536;
        this.k = true;
        this.l = false;
        Resources resources = getResources();
        float dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.marginTen);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.marginTen);
        resources.getDimensionPixelSize(R.dimen.marginTen);
        Paint paint = new Paint();
        paint.setTextSize(dimensionPixelSize);
        paint.setTypeface(MyApplication.j().n(1));
        Rect rect = new Rect();
        paint.getTextBounds("100%", 0, 4, rect);
        float fWidth = rect.width() > rect.height() ? rect.width() : rect.height();
        float dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.marginTen);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f10147a);
        if (typedArrayObtainStyledAttributes != null) {
            this.h = typedArrayObtainStyledAttributes.getInt(0, 200);
            float dimension = typedArrayObtainStyledAttributes.getDimension(1, dimensionPixelSize);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(2, resources.getDimensionPixelOffset(R.dimen.marginEighteen));
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, true);
            typedArrayObtainStyledAttributes.recycle();
            f2 = dimension2;
            z = z2;
            f3 = dimension;
        } else {
            f2 = dimensionPixelOffset;
            f3 = dimensionPixelSize;
            z = true;
        }
        this.i = new e(f2, f3, dimensionPixelSize2, fWidth, f2, z);
    }

    private void c(ArrayList<b> arrayList) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        j jVar = null;
        this.f10120f = null;
        int size = arrayList.size();
        float f2 = -90.0f;
        int i = 0;
        while (i < size) {
            Log.d("arrayvalue", String.valueOf((float) arrayList.get(i).g()));
            float fG = (float) ((arrayList.get(i).g() * 360.0d) / 100.0d);
            Log.d("dvalue", String.valueOf(fG));
            if (i == size - 1 && (f2 + fG) / 360.0f != 0.0f) {
                f2 = 270.0f - fG;
                Log.d("fvalue", String.valueOf(f2));
            }
            arrayList.get(i).c(f2, fG);
            j jVar2 = new j(getContext(), this.h);
            jVar2.c(i, arrayList, this.i, this.m);
            jVar2.setLayoutParams(layoutParams);
            jVar2.setVisibility(4);
            addView(jVar2);
            if (jVar != null) {
                jVar.setObserverAnimation(jVar2);
            } else {
                this.f10120f = jVar2;
            }
            f2 += fG;
            i++;
            jVar = jVar2;
        }
        f fVar = new f(getContext(), this);
        fVar.setData(arrayList);
        if (jVar != null) {
            jVar.setOnSizeChangedListener(new a(this, this, fVar));
        }
        addView(fVar);
        h hVar = this.f10120f;
        if (hVar != null) {
            this.l = false;
            if (this.k) {
                hVar.a();
            }
        }
    }

    @Override // com.jbs.hk.c.chart.m.a
    public void a(int i) {
        j jVar = (j) getChildAt(i);
        if (jVar != null) {
            jVar.d();
        }
    }

    @Override // com.jbs.hk.c.chart.m.a
    public void b(int i) {
        j jVar = (j) getChildAt(i);
        if (jVar != null) {
            jVar.b();
        }
        com.jbs.hk.c.chart.m.b bVar = this.g;
        if (bVar != null) {
            bVar.a(i);
        }
    }

    public void d() {
        h hVar = this.f10120f;
        if (hVar == null || this.l) {
            return;
        }
        hVar.a();
        this.l = true;
    }

    public void e(ArrayList<l> arrayList, List<Hkb_category> list) {
        if (isInEditMode()) {
            return;
        }
        removeAllViews();
        try {
            this.m = list;
            c(com.jbs.hk.c.chart.util.c.a(arrayList, this.j));
        } catch (GenColorException e2) {
            e2.printStackTrace();
        }
    }

    public void setMainColor(int i) {
        this.j = i;
    }

    public void setOnItemChartSelectListener(com.jbs.hk.c.chart.m.b bVar) {
        this.g = bVar;
    }

    public void setStartAnimationOnLoad(boolean z) {
        this.k = z;
    }
}
