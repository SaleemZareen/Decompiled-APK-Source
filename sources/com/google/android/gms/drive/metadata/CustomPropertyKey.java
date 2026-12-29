package com.google.android.gms.drive.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class CustomPropertyKey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CustomPropertyKey> CREATOR = new e();
    private static final Pattern h = Pattern.compile("[\\w.!@$%^&*()/-]+");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5158f;
    private final int g;

    public CustomPropertyKey(String str, int i) {
        p.l(str, "key");
        p.b(h.matcher(str).matches(), "key name characters must be alphanumeric or one of .!@$%^&*()-_/");
        boolean z = true;
        if (i != 0 && i != 1) {
            z = false;
        }
        p.b(z, "visibility must be either PUBLIC or PRIVATE");
        this.f5158f = str;
        this.g = i;
    }

    public String W1() {
        return this.f5158f;
    }

    public int X1() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == CustomPropertyKey.class) {
            CustomPropertyKey customPropertyKey = (CustomPropertyKey) obj;
            if (customPropertyKey.W1().equals(this.f5158f) && customPropertyKey.X1() == this.g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f5158f;
        int i = this.g;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
        sb.append(str);
        sb.append(i);
        return sb.toString().hashCode();
    }

    public String toString() {
        String str = this.f5158f;
        int i = this.g;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31);
        sb.append("CustomPropertyKey(");
        sb.append(str);
        sb.append(",");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f5158f, false);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 3, this.g);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
