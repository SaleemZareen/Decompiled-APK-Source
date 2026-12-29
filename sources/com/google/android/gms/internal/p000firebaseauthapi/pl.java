package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class pl extends c1 {
    pl(om omVar, p1 p1Var, CharSequence charSequence) {
        super(p1Var, charSequence);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c1
    final int g(int i) {
        String strC;
        CharSequence charSequence = this.h;
        int length = charSequence.length();
        if (i >= 0 && i <= length) {
            while (i < length) {
                if (charSequence.charAt(i) == '.') {
                    return i;
                }
                i++;
            }
            return -1;
        }
        if (i < 0) {
            strC = q1.c("%s (%s) must not be negative", "index", Integer.valueOf(i));
        } else {
            if (length < 0) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("negative size: ");
                sb.append(length);
                throw new IllegalArgumentException(sb.toString());
            }
            strC = q1.c("%s (%s) must not be greater than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(length));
        }
        throw new IndexOutOfBoundsException(strC);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c1
    final int h(int i) {
        return i + 1;
    }
}
