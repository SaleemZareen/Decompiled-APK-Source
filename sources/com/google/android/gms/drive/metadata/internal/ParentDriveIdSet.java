package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParentDriveIdSet extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ParentDriveIdSet> CREATOR = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<zzq> f5164f;

    ParentDriveIdSet(List<zzq> list) {
        this.f5164f = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.x(parcel, 2, this.f5164f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public ParentDriveIdSet() {
        this(new ArrayList());
    }
}
