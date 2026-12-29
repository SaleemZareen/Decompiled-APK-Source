package com.savvi.rangedatepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CalendarCellView extends FrameLayout {
    private static final int[] n = {h.g};
    private static final int[] o = {h.f11317a};
    private static final int[] p = {h.h};
    private static final int[] q = {h.f11319c};
    private static final int[] r = {h.f11320d};
    private static final int[] s = {h.f11322f};
    private static final int[] t = {h.f11321e};
    private static final int[] u = {h.i};
    private static final int[] v = {h.f11318b};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11294f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private o l;
    private TextView m;

    public CalendarCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11294f = false;
        this.g = false;
        this.h = false;
        this.i = false;
        this.j = false;
        this.k = false;
        this.l = o.NONE;
    }

    public TextView getDayOfMonthTextView() {
        TextView textView = this.m;
        if (textView != null) {
            return textView;
        }
        throw new IllegalStateException("You have to setDayOfMonthTextView in your custom DayViewAdapter.");
    }

    public o getRangeState() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 5);
        if (this.f11294f) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, n);
        }
        if (this.g) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, o);
        }
        if (this.h) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, p);
        }
        if (this.i) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, q);
        }
        if (this.j) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, u);
        }
        if (this.k) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        o oVar = this.l;
        if (oVar == o.FIRST) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, r);
        } else if (oVar == o.MIDDLE) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, s);
        } else if (oVar == o.LAST) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, t);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCurrentMonth(boolean z) {
        if (this.g != z) {
            this.g = z;
            refreshDrawableState();
        }
    }

    public void setDayOfMonthTextView(TextView textView) {
        this.m = textView;
    }

    public void setDeactivated(boolean z) {
        if (this.k != z) {
            this.k = z;
            refreshDrawableState();
        }
    }

    public void setHighlighted(boolean z) {
        if (this.i != z) {
            this.i = z;
            refreshDrawableState();
        }
    }

    public void setRangeState(o oVar) {
        if (this.l != oVar) {
            this.l = oVar;
            refreshDrawableState();
        }
    }

    public void setRangeUnavailable(boolean z) {
        if (this.j != z) {
            this.j = z;
            refreshDrawableState();
        }
    }

    public void setSelectable(boolean z) {
        if (this.f11294f != z) {
            this.f11294f = z;
            refreshDrawableState();
        }
    }

    public void setToday(boolean z) {
        if (this.h != z) {
            this.h = z;
            refreshDrawableState();
        }
    }
}
