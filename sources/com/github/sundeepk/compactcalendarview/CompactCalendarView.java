package com.github.sundeepk.compactcalendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class CompactCalendarView extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.github.sundeepk.compactcalendarview.a f4418f;
    private com.github.sundeepk.compactcalendarview.b g;
    private a.h.l.d h;
    private boolean i;
    private final GestureDetector.SimpleOnGestureListener j;

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (!CompactCalendarView.this.i || Math.abs(f2) <= 0.0f) {
                return false;
            }
            CompactCalendarView.this.getParent().requestDisallowInterceptTouchEvent(true);
            CompactCalendarView.this.g.J(motionEvent, motionEvent2, f2, f3);
            CompactCalendarView.this.invalidate();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            CompactCalendarView.this.g.K(motionEvent);
            CompactCalendarView.this.invalidate();
            return super.onSingleTapUp(motionEvent);
        }
    }

    public interface b {
    }

    public interface c {
        void a(Date date);

        void b(Date date);
    }

    public CompactCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e() {
        if (this.g.z() <= 0) {
            throw new IllegalStateException("Target height must be set in xml properties in order to expand/collapse CompactCalendar.");
        }
    }

    public void c(com.github.sundeepk.compactcalendarview.g.a aVar) {
        d(aVar, true);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (getVisibility() == 8) {
            return false;
        }
        return this.i;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.g.c()) {
            invalidate();
        }
    }

    public void d(com.github.sundeepk.compactcalendarview.g.a aVar, boolean z) {
        this.g.a(aVar);
        if (z) {
            invalidate();
        }
    }

    public void f(boolean z) {
        this.g.b0(z);
        invalidate();
    }

    public void g() {
        this.g.k0();
        invalidate();
    }

    public Date getFirstDayOfCurrentMonth() {
        return this.g.w();
    }

    public int getHeightPerDay() {
        return this.g.x();
    }

    public int getWeekNumberForCurrentMonth() {
        return this.g.A();
    }

    public void h() {
        this.g.l0();
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.g.H(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size > 0 && size2 > 0) {
            this.g.I(size, size2, getPaddingRight(), getPaddingLeft());
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.i) {
            this.g.L(motionEvent);
            invalidate();
        }
        if ((motionEvent.getAction() == 3 || motionEvent.getAction() == 1) && this.i) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return this.h.a(motionEvent);
    }

    public void setAnimationListener(b bVar) {
        this.f4418f.a(bVar);
    }

    public void setCalendarBackgroundColor(int i) {
        this.g.R(i);
        invalidate();
    }

    public void setCurrentDate(Date date) {
        this.g.T(date);
        invalidate();
    }

    public void setCurrentDayBackgroundColor(int i) {
        this.g.U(i);
        invalidate();
    }

    public void setCurrentDayIndicatorStyle(int i) {
        this.g.V(i);
        invalidate();
    }

    public void setCurrentDayTextColor(int i) {
        this.g.W(i);
    }

    public void setCurrentSelectedDayBackgroundColor(int i) {
        this.g.X(i);
        invalidate();
    }

    public void setCurrentSelectedDayIndicatorStyle(int i) {
        this.g.Y(i);
        invalidate();
    }

    public void setCurrentSelectedDayTextColor(int i) {
        this.g.Z(i);
    }

    public void setDayColumnNames(String[] strArr) {
        this.g.a0(strArr);
    }

    public void setEventIndicatorStyle(int i) {
        this.g.c0(i);
        invalidate();
    }

    public void setFirstDayOfWeek(int i) {
        this.g.d0(i);
        invalidate();
    }

    public void setListener(c cVar) {
        this.g.e0(cVar);
    }

    public void setShouldDrawDaysHeader(boolean z) {
        this.g.g0(z);
    }

    public void setTargetHeight(int i) {
        this.g.h0(i);
        e();
    }

    public void setUseThreeLetterAbbreviation(boolean z) {
        this.g.j0(z);
        invalidate();
    }

    public CompactCalendarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = true;
        a aVar = new a();
        this.j = aVar;
        this.g = new com.github.sundeepk.compactcalendarview.b(new Paint(), new OverScroller(getContext()), new Rect(), attributeSet, getContext(), Color.argb(255, 233, 84, 81), Color.argb(255, 64, 64, 64), Color.argb(255, 219, 219, 219), VelocityTracker.obtain(), Color.argb(255, 100, 68, 65), new d(Calendar.getInstance()), Locale.getDefault(), TimeZone.getDefault());
        this.h = new a.h.l.d(getContext(), aVar);
        this.f4418f = new com.github.sundeepk.compactcalendarview.a(this.g, this);
    }
}
