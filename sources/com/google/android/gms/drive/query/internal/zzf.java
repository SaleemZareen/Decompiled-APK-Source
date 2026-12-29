package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class zzf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzf> CREATOR = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5184f;
    private final boolean g;

    public zzf(String str, boolean z) {
        this.f5184f = str;
        this.g = z;
    }

    public final String toString() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[2];
        objArr[0] = this.f5184f;
        objArr[1] = this.g ? "ASC" : "DESC";
        return String.format(locale, "FieldWithSortOrder[%s %s]", objArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 1, this.f5184f, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 2, this.g);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
