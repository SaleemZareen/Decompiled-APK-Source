package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: MonthAdapter.java */
/* JADX INFO: loaded from: classes.dex */
class i extends BaseAdapter {
    static final int k = o.k().getMaximum(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Month f7406f;
    final DateSelector<?> g;
    private Collection<Long> h;
    b i;
    final CalendarConstraints j;

    i(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints) {
        this.f7406f = month;
        this.g = dateSelector;
        this.j = calendarConstraints;
        this.h = dateSelector.G0();
    }

    private void e(Context context) {
        if (this.i == null) {
            this.i = new b(context);
        }
    }

    private boolean h(long j) {
        Iterator<Long> it = this.g.G0().iterator();
        while (it.hasNext()) {
            if (o.a(j) == o.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private void k(TextView textView, long j) {
        a aVar;
        if (textView == null) {
            return;
        }
        if (this.j.f().b0(j)) {
            textView.setEnabled(true);
            if (h(j)) {
                aVar = this.i.f7381b;
            } else {
                aVar = o.i().getTimeInMillis() == j ? this.i.f7382c : this.i.f7380a;
            }
        } else {
            textView.setEnabled(false);
            aVar = this.i.g;
        }
        aVar.d(textView);
    }

    private void l(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.h(j).equals(this.f7406f)) {
            k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(this.f7406f.p(j)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    int a(int i) {
        return b() + (i - 1);
    }

    int b() {
        return this.f7406f.k();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < this.f7406f.k() || i > i()) {
            return null;
        }
        return Long.valueOf(this.f7406f.m(j(i)));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i, View view, ViewGroup viewGroup) {
        e(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(b.d.a.d.h.s, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            Month month = this.f7406f;
            if (iB >= month.j) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                int i2 = iB + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                long jM = this.f7406f.m(i2);
                if (this.f7406f.h == Month.i().h) {
                    textView.setContentDescription(c.a(jM));
                } else {
                    textView.setContentDescription(c.d(jM));
                }
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        k(textView, item.longValue());
        return textView;
    }

    boolean f(int i) {
        return i % this.f7406f.i == 0;
    }

    boolean g(int i) {
        return (i + 1) % this.f7406f.i == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f7406f.j + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.f7406f.i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    int i() {
        return (this.f7406f.k() + this.f7406f.j) - 1;
    }

    int j(int i) {
        return (i - this.f7406f.k()) + 1;
    }

    public void m(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.h.iterator();
        while (it.hasNext()) {
            l(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.g;
        if (dateSelector != null) {
            Iterator<Long> it2 = dateSelector.G0().iterator();
            while (it2.hasNext()) {
                l(materialCalendarGridView, it2.next().longValue());
            }
            this.h = this.g.G0();
        }
    }

    boolean n(int i) {
        return i >= b() && i <= i();
    }
}
