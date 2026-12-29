package com.savvi.rangedatepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CalendarRowView extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11305f;
    private MonthView.a g;

    public CalendarRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.setOnClickListener(this);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MonthView.a aVar = this.g;
        if (aVar != null) {
            aVar.a((f) view.getTag());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i5 = i4 - i2;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            int i8 = ((i7 + 0) * i6) / 7;
            i7++;
            childAt.layout(i8, 0, (i7 * i6) / 7, i5);
        }
        e.b("Row.onLayout %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        int i3 = 0;
        int measuredHeight = 0;
        while (i3 < childCount) {
            View childAt = getChildAt(i3);
            int i4 = ((i3 + 0) * size) / 7;
            i3++;
            int i5 = ((i3 * size) / 7) - i4;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            childAt.measure(iMakeMeasureSpec, this.f11305f ? View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE) : iMakeMeasureSpec);
            if (childAt.getMeasuredHeight() > measuredHeight) {
                measuredHeight = childAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(size + getPaddingLeft() + getPaddingRight(), measuredHeight + getPaddingTop() + getPaddingBottom());
        e.b("Row.onMeasure %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void setCellBackground(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            getChildAt(i2).setBackgroundResource(i);
        }
    }

    public void setCellTextColor(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) instanceof CalendarCellView) {
                ((CalendarCellView) getChildAt(i2)).getDayOfMonthTextView().setTextColor(i);
            } else {
                ((TextView) getChildAt(i2)).setTextColor(i);
            }
        }
    }

    public void setDayViewAdapter(b bVar) {
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof CalendarCellView) {
                CalendarCellView calendarCellView = (CalendarCellView) getChildAt(i);
                calendarCellView.removeAllViews();
                bVar.a(calendarCellView);
            }
        }
    }

    public void setIsHeaderRow(boolean z) {
        this.f11305f = z;
    }

    public void setListener(MonthView.a aVar) {
        this.g = aVar;
    }

    public void setTypeface(Typeface typeface) {
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof CalendarCellView) {
                ((CalendarCellView) getChildAt(i)).getDayOfMonthTextView().setTypeface(typeface);
            } else {
                ((TextView) getChildAt(i)).setTypeface(typeface);
            }
        }
    }

    public void setCellTextColor(ColorStateList colorStateList) {
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof CalendarCellView) {
                ((CalendarCellView) getChildAt(i)).getDayOfMonthTextView().setTextColor(colorStateList);
            } else {
                ((TextView) getChildAt(i)).setTextColor(colorStateList);
            }
        }
    }
}
