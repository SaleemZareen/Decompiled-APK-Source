package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.query.Filter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzr extends zza {
    public static final Parcelable.Creator<zzr> CREATOR = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzx f5188f;
    private final List<FilterHolder> g;
    private List<Filter> h;

    zzr(zzx zzxVar, List<FilterHolder> list) {
        this.f5188f = zzxVar;
        this.g = list;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <T> T h1(g<T> gVar) {
        ArrayList arrayList = new ArrayList();
        Iterator<FilterHolder> it = this.g.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().W1().h1(gVar));
        }
        return gVar.v(this.f5188f, arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5188f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public zzr(zzx zzxVar, Iterable<Filter> iterable) {
        this.f5188f = zzxVar;
        this.h = new ArrayList();
        this.g = new ArrayList();
        for (Filter filter : iterable) {
            this.h.add(filter);
            this.g.add(new FilterHolder(filter));
        }
    }

    public zzr(zzx zzxVar, Filter filter, Filter... filterArr) {
        this.f5188f = zzxVar;
        ArrayList arrayList = new ArrayList(filterArr.length + 1);
        this.g = arrayList;
        arrayList.add(new FilterHolder(filter));
        ArrayList arrayList2 = new ArrayList(filterArr.length + 1);
        this.h = arrayList2;
        arrayList2.add(filter);
        for (Filter filter2 : filterArr) {
            this.g.add(new FilterHolder(filter2));
            this.h.add(filter2);
        }
    }
}
