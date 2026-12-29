package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: compiled from: BiometricErrorData.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f1259b;

    c(int i, CharSequence charSequence) {
        this.f1258a = i;
        this.f1259b = charSequence;
    }

    private static String a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(CharSequence charSequence) {
        String strA = a(this.f1259b);
        String strA2 = a(charSequence);
        return (strA == null && strA2 == null) || (strA != null && strA.equals(strA2));
    }

    int b() {
        return this.f1258a;
    }

    CharSequence c() {
        return this.f1259b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1258a == cVar.f1258a && d(cVar.f1259b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1258a), a(this.f1259b)});
    }
}
