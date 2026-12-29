package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveSpace;
import com.google.android.gms.drive.query.internal.zzr;
import com.google.android.gms.drive.query.internal.zzt;
import com.google.android.gms.drive.query.internal.zzx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Query extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Query> CREATOR = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzr f5171f;
    private final String g;
    private final SortOrder h;
    final List<String> i;
    final boolean j;
    private final List<DriveSpace> k;
    final boolean l;

    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SortOrder f5174c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5176e;
        private boolean g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<Filter> f5172a = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<String> f5175d = Collections.emptyList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Set<DriveSpace> f5177f = Collections.emptySet();

        public a a(Filter filter) {
            p.l(filter, "Filter may not be null.");
            if (!(filter instanceof zzt)) {
                this.f5172a.add(filter);
            }
            return this;
        }

        public Query b() {
            return new Query(new zzr(zzx.h, this.f5172a), this.f5173b, this.f5174c, this.f5175d, this.f5176e, this.f5177f, this.g);
        }
    }

    private Query(zzr zzrVar, String str, SortOrder sortOrder, List<String> list, boolean z, Set<DriveSpace> set, boolean z2) {
        this(zzrVar, str, sortOrder, list, z, new ArrayList(set), z2);
    }

    public String toString() {
        return String.format(Locale.US, "Query[%s,%s,PageToken=%s,Spaces=%s]", this.f5171f, this.h, this.g, this.k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 1, this.f5171f, i, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.s(parcel, 4, this.h, i, false);
        com.google.android.gms.common.internal.safeparcel.a.v(parcel, 5, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 6, this.j);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 7, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 8, this.l);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    Query(zzr zzrVar, String str, SortOrder sortOrder, List<String> list, boolean z, List<DriveSpace> list2, boolean z2) {
        this.f5171f = zzrVar;
        this.g = str;
        this.h = sortOrder;
        this.i = list;
        this.j = z;
        this.k = list2;
        this.l = z2;
    }
}
