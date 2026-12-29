package com.savvi.rangedatepicker;

import android.view.ContextThemeWrapper;
import android.widget.TextView;

/* JADX INFO: compiled from: DefaultDayViewAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements b {
    @Override // com.savvi.rangedatepicker.b
    public void a(CalendarCellView calendarCellView) {
        TextView textView = new TextView(new ContextThemeWrapper(calendarCellView.getContext(), m.f11333a));
        textView.setDuplicateParentStateEnabled(true);
        calendarCellView.addView(textView);
        calendarCellView.setDayOfMonthTextView(textView);
    }
}
