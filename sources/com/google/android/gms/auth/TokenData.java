package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.n;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f4633f;
    private final String g;
    private final Long h;
    private final boolean i;
    private final boolean j;
    private final List k;
    private final String l;

    TokenData(int i, String str, Long l, boolean z, boolean z2, List list, String str2) {
        this.f4633f = i;
        p.g(str);
        this.g = str;
        this.h = l;
        this.i = z;
        this.j = z2;
        this.k = list;
        this.l = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.g, tokenData.g) && n.b(this.h, tokenData.h) && this.i == tokenData.i && this.j == tokenData.j && n.b(this.k, tokenData.k) && n.b(this.l, tokenData.l);
    }

    public final int hashCode() {
        return n.c(this.g, this.h, Boolean.valueOf(this.i), Boolean.valueOf(this.j), this.k, this.l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.n(parcel, 1, this.f4633f);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.r(parcel, 3, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 4, this.i);
        com.google.android.gms.common.internal.safeparcel.a.c(parcel, 5, this.j);
        com.google.android.gms.common.internal.safeparcel.a.v(parcel, 6, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 7, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }

    public final String zza() {
        return this.g;
    }
}
