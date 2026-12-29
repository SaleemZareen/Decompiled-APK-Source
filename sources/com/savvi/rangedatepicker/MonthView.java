package com.savvi.rangedatepicker;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class MonthView extends LinearLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TextView f11306f;
    CalendarGridView g;
    private a h;
    private List<com.savvi.rangedatepicker.a> i;
    private boolean j;
    private Locale k;

    public interface a {
        void a(f fVar);
    }

    public MonthView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static MonthView a(ViewGroup viewGroup, LayoutInflater layoutInflater, DateFormat dateFormat, a aVar, Calendar calendar, int i, int i2, int i3, int i4, boolean z, int i5, List<com.savvi.rangedatepicker.a> list, Locale locale, b bVar) {
        MonthView monthView = (MonthView) layoutInflater.inflate(l.f11332a, viewGroup, false);
        monthView.setDayViewAdapter(bVar);
        monthView.setDividerColor(i);
        monthView.setDayTextColor(i3);
        monthView.setTitleTextColor(i4);
        monthView.setDisplayHeader(z);
        monthView.setHeaderTextColor(i5);
        if (i2 != 0) {
            monthView.setDayBackground(i2);
        }
        int i6 = calendar.get(7);
        monthView.j = d(locale);
        monthView.k = locale;
        int firstDayOfWeek = calendar.getFirstDayOfWeek();
        CalendarRowView calendarRowView = (CalendarRowView) monthView.g.getChildAt(0);
        for (int i7 = 0; i7 < 7; i7++) {
            calendar.set(7, b(firstDayOfWeek, i7, monthView.j));
            ((TextView) calendarRowView.getChildAt(i7)).setText(dateFormat.format(calendar.getTime()));
        }
        calendar.set(7, i6);
        monthView.h = aVar;
        monthView.i = list;
        return monthView;
    }

    private static int b(int i, int i2, boolean z) {
        int i3 = i + i2;
        return z ? 8 - i3 : i3;
    }

    private static boolean d(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return directionality == 1 || directionality == 2;
    }

    public void c(g gVar, List<List<f>> list, boolean z, Typeface typeface, Typeface typeface2, ArrayList<Integer> arrayList) {
        int i;
        int i2 = 0;
        e.b("Initializing MonthView (%d) for %s", Integer.valueOf(System.identityHashCode(this)), gVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f11306f.setText(gVar.a());
        NumberFormat numberFormat = NumberFormat.getInstance(this.k);
        int size = list.size();
        this.g.setNumRows(size);
        int i3 = 0;
        while (i3 < 6) {
            int i4 = i3 + 1;
            CalendarRowView calendarRowView = (CalendarRowView) this.g.getChildAt(i4);
            calendarRowView.setListener(this.h);
            if (i3 < size) {
                calendarRowView.setVisibility(i2);
                List<f> list2 = list.get(i3);
                int i5 = 0;
                while (i5 < list2.size()) {
                    f fVar = list2.get(this.j ? 6 - i5 : i5);
                    CalendarCellView calendarCellView = (CalendarCellView) calendarRowView.getChildAt(i5);
                    int i6 = size;
                    List<f> list3 = list2;
                    String str = numberFormat.format(fVar.c());
                    if (!calendarCellView.getDayOfMonthTextView().getText().equals(str)) {
                        calendarCellView.getDayOfMonthTextView().setText(str);
                    }
                    calendarCellView.setEnabled(fVar.d());
                    i5++;
                    if (arrayList.contains(Integer.valueOf(i5))) {
                        calendarCellView.setClickable(false);
                    } else {
                        calendarCellView.setClickable(!z);
                    }
                    if (arrayList.contains(Integer.valueOf(i5))) {
                        calendarCellView.setSelectable(fVar.f());
                        calendarCellView.setSelected(false);
                        calendarCellView.setCurrentMonth(fVar.d());
                        calendarCellView.setToday(fVar.h());
                        calendarCellView.setRangeState(o.NONE);
                        calendarCellView.setHighlighted(fVar.e());
                        calendarCellView.setRangeUnavailable(fVar.i());
                        calendarCellView.setDeactivated(true);
                    } else {
                        calendarCellView.setSelectable(fVar.f());
                        calendarCellView.setSelected(fVar.g());
                        calendarCellView.setCurrentMonth(fVar.d());
                        calendarCellView.setToday(fVar.h());
                        calendarCellView.setRangeState(fVar.b());
                        calendarCellView.setHighlighted(fVar.e());
                        calendarCellView.setRangeUnavailable(fVar.i());
                        calendarCellView.setDeactivated(false);
                    }
                    calendarCellView.setTag(fVar);
                    List<com.savvi.rangedatepicker.a> list4 = this.i;
                    if (list4 != null) {
                        Iterator<com.savvi.rangedatepicker.a> it = list4.iterator();
                        while (it.hasNext()) {
                            it.next().a(calendarCellView, fVar.a());
                        }
                    }
                    size = i6;
                    list2 = list3;
                }
                i = size;
            } else {
                i = size;
                calendarRowView.setVisibility(8);
            }
            size = i;
            i3 = i4;
            i2 = 0;
        }
        if (typeface != null) {
            this.f11306f.setTypeface(typeface);
        }
        if (typeface2 != null) {
            this.g.setTypeface(typeface2);
        }
        e.b("MonthView.init took %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public List<com.savvi.rangedatepicker.a> getDecorators() {
        return this.i;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11306f = (TextView) findViewById(k.f11331c);
        this.g = (CalendarGridView) findViewById(k.f11329a);
    }

    public void setDayBackground(int i) {
        this.g.setDayBackground(i);
    }

    public void setDayTextColor(int i) {
        this.g.setDayTextColor(i);
    }

    public void setDayViewAdapter(b bVar) {
        this.g.setDayViewAdapter(bVar);
    }

    public void setDecorators(List<com.savvi.rangedatepicker.a> list) {
        this.i = list;
    }

    public void setDisplayHeader(boolean z) {
        this.g.setDisplayHeader(z);
    }

    public void setDividerColor(int i) {
        this.g.setDividerColor(i);
    }

    public void setHeaderTextColor(int i) {
        this.g.setHeaderTextColor(i);
    }

    public void setTitleTextColor(int i) {
        this.f11306f.setTextColor(i);
    }
}
