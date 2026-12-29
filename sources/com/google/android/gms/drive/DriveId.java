package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.drive.b0;
import com.google.android.gms.internal.drive.x;
import com.google.android.gms.internal.drive.x0;
import com.google.android.gms.internal.drive.z3;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class DriveId extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<DriveId> CREATOR = new zzk();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5137f;
    private final long g;
    private final long h;
    private final int i;
    private volatile String j = null;

    public DriveId(String str, long j, long j2, int i) {
        this.f5137f = str;
        boolean z = true;
        p.a(!BuildConfig.FLAVOR.equals(str));
        if (str == null && j == -1) {
            z = false;
        }
        p.a(z);
        this.g = j;
        this.h = j2;
        this.i = i;
    }

    public static DriveId a2(String str) {
        p.k(str);
        return new DriveId(str, -1L, -1L, -1);
    }

    public DriveFile W1() {
        if (this.i != 1) {
            return new x(this);
        }
        throw new IllegalStateException("This DriveId corresponds to a folder. Call asDriveFolder instead.");
    }

    public DriveFolder X1() {
        if (this.i != 0) {
            return new b0(this);
        }
        throw new IllegalStateException("This DriveId corresponds to a file. Call asDriveFile instead.");
    }

    public final String Y1() {
        if (this.j == null) {
            x0.a aVarV = x0.v();
            aVarV.u(1);
            String str = this.f5137f;
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            aVarV.r(str);
            aVarV.s(this.g);
            aVarV.t(this.h);
            aVarV.v(this.i);
            String strValueOf = String.valueOf(Base64.encodeToString(((x0) ((z3) aVarV.c1())).b(), 10));
            this.j = strValueOf.length() != 0 ? "DriveId:".concat(strValueOf) : new String("DriveId:");
        }
        return this.j;
    }

    public String Z1() {
        return this.f5137f;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj != null && obj.getClass() == DriveId.class) {
            DriveId driveId = (DriveId) obj;
            if (driveId.h != this.h) {
                return false;
            }
            long j = driveId.g;
            if (j == -1 && this.g == -1) {
                return driveId.f5137f.equals(this.f5137f);
            }
            String str2 = this.f5137f;
            if (str2 != null && (str = driveId.f5137f) != null) {
                return j == this.g && str.equals(str2);
            }
            if (j == this.g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.g == -1) {
            return this.f5137f.hashCode();
        }
        String strValueOf = String.valueOf(String.valueOf(this.h));
        String strValueOf2 = String.valueOf(String.valueOf(this.g));
        return (strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)).hashCode();
    }

    public String toString() {
        return Y1();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5137f, false);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.q(parcel, 4, this.h);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 5, this.i);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
