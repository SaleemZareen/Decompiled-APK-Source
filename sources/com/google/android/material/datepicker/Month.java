package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Calendar f7373f;
    final int g;
    final int h;
    final int i;
    final int j;
    final long k;
    private String l;

    static class a implements Parcelable.Creator<Month> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.g(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i) {
            return new Month[i];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = o.d(calendar);
        this.f7373f = calendarD;
        this.g = calendarD.get(2);
        this.h = calendarD.get(1);
        this.i = calendarD.getMaximum(7);
        this.j = calendarD.getActualMaximum(5);
        this.k = calendarD.getTimeInMillis();
    }

    static Month g(int i, int i2) {
        Calendar calendarK = o.k();
        calendarK.set(1, i);
        calendarK.set(2, i2);
        return new Month(calendarK);
    }

    static Month h(long j) {
        Calendar calendarK = o.k();
        calendarK.setTimeInMillis(j);
        return new Month(calendarK);
    }

    static Month i() {
        return new Month(o.i());
    }

    Month H(int i) {
        Calendar calendarD = o.d(this.f7373f);
        calendarD.add(2, i);
        return new Month(calendarD);
    }

    int I(Month month) {
        if (this.f7373f instanceof GregorianCalendar) {
            return ((month.h - this.h) * 12) + (month.g - this.g);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f7373f.compareTo(month.f7373f);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.g == month.g && this.h == month.h;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.g), Integer.valueOf(this.h)});
    }

    int k() {
        int firstDayOfWeek = this.f7373f.get(7) - this.f7373f.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.i : firstDayOfWeek;
    }

    long m(int i) {
        Calendar calendarD = o.d(this.f7373f);
        calendarD.set(5, i);
        return calendarD.getTimeInMillis();
    }

    int p(long j) {
        Calendar calendarD = o.d(this.f7373f);
        calendarD.setTimeInMillis(j);
        return calendarD.get(5);
    }

    String u(Context context) {
        if (this.l == null) {
            this.l = c.c(context, this.f7373f.getTimeInMillis());
        }
        return this.l;
    }

    long v() {
        return this.f7373f.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.h);
        parcel.writeInt(this.g);
    }
}
