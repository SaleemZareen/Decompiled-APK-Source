package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.g;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class DriveSpace extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<DriveSpace> CREATOR = new zzm();
    public static final DriveSpace g;
    public static final DriveSpace h;
    public static final DriveSpace i;
    private static final Set<DriveSpace> j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5138f;

    static {
        DriveSpace driveSpace = new DriveSpace("DRIVE");
        g = driveSpace;
        DriveSpace driveSpace2 = new DriveSpace("APP_DATA_FOLDER");
        h = driveSpace2;
        DriveSpace driveSpace3 = new DriveSpace("PHOTOS");
        i = driveSpace3;
        Set<DriveSpace> setC = g.c(driveSpace, driveSpace2, driveSpace3);
        j = setC;
        TextUtils.join(",", setC.toArray());
        Pattern.compile("[A-Z0-9_]*");
    }

    DriveSpace(String str) {
        p.k(str);
        this.f5138f = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != DriveSpace.class) {
            return false;
        }
        return this.f5138f.equals(((DriveSpace) obj).f5138f);
    }

    public int hashCode() {
        return this.f5138f.hashCode() ^ 1247068382;
    }

    public String toString() {
        return this.f5138f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5138f, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
