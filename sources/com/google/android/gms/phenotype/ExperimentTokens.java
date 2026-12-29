package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ExperimentTokens extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ExperimentTokens> CREATOR = new b();
    private static final byte[][] n = new byte[0][];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7192f;
    private final byte[] g;
    private final byte[][] h;
    private final byte[][] i;
    private final byte[][] j;
    private final byte[][] k;
    private final int[] l;
    private final byte[][] m;

    public ExperimentTokens(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6) {
        this.f7192f = str;
        this.g = bArr;
        this.h = bArr2;
        this.i = bArr3;
        this.j = bArr4;
        this.k = bArr5;
        this.l = iArr;
        this.m = bArr6;
    }

    private static List<Integer> W1(int[] iArr) {
        if (iArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static List<String> X1(byte[][] bArr) {
        if (bArr == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.encodeToString(bArr2, 3));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static void Y1(StringBuilder sb, String str, byte[][] bArr) {
        String str2;
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            str2 = "null";
        } else {
            sb.append("(");
            int length = bArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                byte[] bArr2 = bArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append("'");
                sb.append(Base64.encodeToString(bArr2, 3));
                sb.append("'");
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ExperimentTokens) {
            ExperimentTokens experimentTokens = (ExperimentTokens) obj;
            if (d.a(this.f7192f, experimentTokens.f7192f) && Arrays.equals(this.g, experimentTokens.g) && d.a(X1(this.h), X1(experimentTokens.h)) && d.a(X1(this.i), X1(experimentTokens.i)) && d.a(X1(this.j), X1(experimentTokens.j)) && d.a(X1(this.k), X1(experimentTokens.k)) && d.a(W1(this.l), W1(experimentTokens.l)) && d.a(X1(this.m), X1(experimentTokens.m))) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.f7192f;
        if (str == null) {
            string = "null";
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2);
            sb2.append("'");
            sb2.append(str);
            sb2.append("'");
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(", ");
        byte[] bArr = this.g;
        sb.append("direct");
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        Y1(sb, "GAIA", this.h);
        sb.append(", ");
        Y1(sb, "PSEUDO", this.i);
        sb.append(", ");
        Y1(sb, "ALWAYS", this.j);
        sb.append(", ");
        Y1(sb, "OTHER", this.k);
        sb.append(", ");
        int[] iArr = this.l;
        sb.append("weak");
        sb.append("=");
        if (iArr == null) {
            sb.append("null");
        } else {
            sb.append("(");
            int length = iArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append(i2);
                i++;
                z = false;
            }
            sb.append(")");
        }
        sb.append(", ");
        Y1(sb, "directs", this.m);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.t(parcel, 2, this.f7192f, false);
        com.google.android.gms.common.internal.safeparcel.a.g(parcel, 3, this.g, false);
        com.google.android.gms.common.internal.safeparcel.a.h(parcel, 4, this.h, false);
        com.google.android.gms.common.internal.safeparcel.a.h(parcel, 5, this.i, false);
        com.google.android.gms.common.internal.safeparcel.a.h(parcel, 6, this.j, false);
        com.google.android.gms.common.internal.safeparcel.a.h(parcel, 7, this.k, false);
        com.google.android.gms.common.internal.safeparcel.a.o(parcel, 8, this.l, false);
        com.google.android.gms.common.internal.safeparcel.a.h(parcel, 9, this.m, false);
        com.google.android.gms.common.internal.safeparcel.a.b(parcel, iA);
    }
}
