package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class Counter implements Parcelable {
    public static final Parcelable.Creator<Counter> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9467f;
    private AtomicLong g;

    class a implements Parcelable.Creator<Counter> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Counter createFromParcel(Parcel parcel) {
            return new Counter(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Counter[] newArray(int i) {
            return new Counter[i];
        }
    }

    /* synthetic */ Counter(Parcel parcel, a aVar) {
        this(parcel);
    }

    long a() {
        return this.g.get();
    }

    String b() {
        return this.f9467f;
    }

    public void c(long j) {
        this.g.addAndGet(j);
    }

    void d(long j) {
        this.g.set(j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9467f);
        parcel.writeLong(this.g.get());
    }

    public Counter(String str) {
        this.f9467f = str;
        this.g = new AtomicLong(0L);
    }

    private Counter(Parcel parcel) {
        this.f9467f = parcel.readString();
        this.g = new AtomicLong(parcel.readLong());
    }
}
