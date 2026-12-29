package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: DaysOfWeekAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class d extends BaseAdapter {
    private static final int i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Calendar f7386f;
    private final int g;
    private final int h;

    static {
        i = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public d() {
        Calendar calendarK = o.k();
        this.f7386f = calendarK;
        this.g = calendarK.getMaximum(7);
        this.h = calendarK.getFirstDayOfWeek();
    }

    private int b(int i2) {
        int i3 = i2 + this.h;
        int i4 = this.g;
        return i3 > i4 ? i3 - i4 : i3;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i2) {
        if (i2 >= this.g) {
            return null;
        }
        return Integer.valueOf(b(i2));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i2, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(b.d.a.d.h.t, viewGroup, false);
        }
        this.f7386f.set(7, b(i2));
        textView.setText(this.f7386f.getDisplayName(7, i, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(b.d.a.d.j.n), this.f7386f.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
