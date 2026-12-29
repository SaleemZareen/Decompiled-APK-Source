package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class n2 implements Comparable<n2> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f5993f;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(n2 n2Var) {
        n2 n2Var2 = n2Var;
        int length = this.f5993f.length;
        int length2 = n2Var2.f5993f.length;
        if (length != length2) {
            return length - length2;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.f5993f;
            if (i >= bArr.length) {
                return 0;
            }
            byte b2 = bArr[i];
            byte b3 = n2Var2.f5993f[i];
            if (b2 != b3) {
                return b2 - b3;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n2) {
            return Arrays.equals(this.f5993f, ((n2) obj).f5993f);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5993f);
    }

    public final String toString() {
        return tb.a(this.f5993f);
    }
}
