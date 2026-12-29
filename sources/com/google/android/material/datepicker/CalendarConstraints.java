package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Month f7364f;
    private final Month g;
    private final DateValidator h;
    private Month i;
    private final int j;
    private final int k;

    public interface DateValidator extends Parcelable {
        boolean b0(long j);
    }

    static class a implements Parcelable.Creator<CalendarConstraints> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i) {
            return new CalendarConstraints[i];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f7365e = o.a(Month.g(1900, 0).k);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f7366f = o.a(Month.g(2100, 11).k);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f7367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f7368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f7369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DateValidator f7370d;

        b(CalendarConstraints calendarConstraints) {
            this.f7367a = f7365e;
            this.f7368b = f7366f;
            this.f7370d = DateValidatorPointForward.a(Long.MIN_VALUE);
            this.f7367a = calendarConstraints.f7364f.k;
            this.f7368b = calendarConstraints.g.k;
            this.f7369c = Long.valueOf(calendarConstraints.i.k);
            this.f7370d = calendarConstraints.h;
        }

        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f7370d);
            Month monthH = Month.h(this.f7367a);
            Month monthH2 = Month.h(this.f7368b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l = this.f7369c;
            return new CalendarConstraints(monthH, monthH2, dateValidator, l == null ? null : Month.h(l.longValue()), null);
        }

        public b b(long j) {
            this.f7369c = Long.valueOf(j);
            return this;
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, a aVar) {
        this(month, month2, dateValidator, month3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    Month e(Month month) {
        if (month.compareTo(this.f7364f) < 0) {
            return this.f7364f;
        }
        return month.compareTo(this.g) > 0 ? this.g : month;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f7364f.equals(calendarConstraints.f7364f) && this.g.equals(calendarConstraints.g) && a.h.k.c.a(this.i, calendarConstraints.i) && this.h.equals(calendarConstraints.h);
    }

    public DateValidator f() {
        return this.h;
    }

    Month g() {
        return this.g;
    }

    int h() {
        return this.k;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7364f, this.g, this.i, this.h});
    }

    Month i() {
        return this.i;
    }

    Month j() {
        return this.f7364f;
    }

    int k() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f7364f, 0);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.i, 0);
        parcel.writeParcelable(this.h, 0);
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3) {
        this.f7364f = month;
        this.g = month2;
        this.i = month3;
        this.h = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.k = month.I(month2) + 1;
        this.j = (month2.h - month.h) + 1;
    }
}
