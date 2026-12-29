package com.savvi.rangedatepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class CalendarGridView extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Paint f11295f;
    private int g;
    private int h;

    public CalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f11295f = paint;
        paint.setColor(getResources().getColor(i.f11324b));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 0) {
            ((CalendarRowView) view).setIsHeaderRow(true);
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ViewGroup viewGroup = (ViewGroup) getChildAt(1);
        int top = viewGroup.getTop();
        int bottom = getBottom();
        int left = viewGroup.getChildAt(0).getLeft() + getLeft();
        float f2 = left + 0.5f;
        float f3 = top;
        float f4 = bottom;
        canvas.drawLine(f2, f3, f2, f4, this.f11295f);
        for (int i = 0; i < 7; i++) {
            float right = (viewGroup.getChildAt(i).getRight() + left) - 0.5f;
            canvas.drawLine(right, f3, right, f4, this.f11295f);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild = super.drawChild(canvas, view, j);
        float bottom = view.getBottom() - 1;
        canvas.drawLine(view.getLeft(), bottom, view.getRight() - 2, bottom, this.f11295f);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int childCount = getChildCount();
        int i5 = 0;
        int i6 = 0;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            int measuredHeight = childAt.getMeasuredHeight() + i6;
            childAt.layout(i, i6, i3, measuredHeight);
            i5++;
            i6 = measuredHeight;
        }
        e.b("Grid.onLayout %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        e.b("Grid.onMeasure w=%s h=%s", View.MeasureSpec.toString(i), View.MeasureSpec.toString(i2));
        int size = View.MeasureSpec.getSize(i);
        if (this.g == size) {
            e.a("SKIP Grid.onMeasure");
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g = size;
        int i3 = size / 7;
        int i4 = i3 * 7;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        int childCount = getChildCount();
        int measuredHeight = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0) {
                if (i5 == 0) {
                    measureChild(childAt, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
                } else {
                    measureChild(childAt, iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredHeight += childAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(i4 + 2, measuredHeight);
        e.b("Grid.onMeasure %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void setDayBackground(int i) {
        for (int i2 = 1; i2 < getChildCount(); i2++) {
            ((CalendarRowView) getChildAt(i2)).setCellBackground(i);
        }
    }

    public void setDayTextColor(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((CalendarRowView) getChildAt(i2)).setCellTextColor(getResources().getColorStateList(i));
        }
    }

    public void setDayViewAdapter(b bVar) {
        for (int i = 0; i < getChildCount(); i++) {
            ((CalendarRowView) getChildAt(i)).setDayViewAdapter(bVar);
        }
    }

    public void setDisplayHeader(boolean z) {
        getChildAt(0).setVisibility(z ? 0 : 8);
    }

    public void setDividerColor(int i) {
        this.f11295f.setColor(i);
    }

    public void setHeaderTextColor(int i) {
        ((CalendarRowView) getChildAt(0)).setCellTextColor(i);
    }

    public void setNumRows(int i) {
        if (this.h != i) {
            this.g = 0;
        }
        this.h = i;
    }

    public void setTypeface(Typeface typeface) {
        for (int i = 0; i < getChildCount(); i++) {
            ((CalendarRowView) getChildAt(i)).setTypeface(typeface);
        }
    }
}
