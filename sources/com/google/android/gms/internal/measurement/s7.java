package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class s7 implements e7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h7 f6448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f6450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6451d;

    s7(h7 h7Var, String str, Object[] objArr) {
        char cCharAt;
        this.f6448a = h7Var;
        this.f6449b = str;
        this.f6450c = objArr;
        int i = 1;
        try {
            cCharAt = str.charAt(0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            char[] charArray = str.toCharArray();
            String str2 = new String(charArray);
            try {
                try {
                    cCharAt = str2.charAt(0);
                    str = str2;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    e = e2;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                }
            } catch (ArrayIndexOutOfBoundsException unused2) {
                char[] cArr = new char[str2.length()];
                str2.getChars(0, str2.length(), cArr, 0);
                String str3 = new String(cArr);
                try {
                    cCharAt = str3.charAt(0);
                    str = str3;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                    str2 = str3;
                    throw new IllegalStateException(String.format("Failed parsing '%s' with charArray.length of %d", str2, Integer.valueOf(charArray.length)), e);
                }
            }
        }
        if (cCharAt < 55296) {
            this.f6451d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            int i4 = i + 1;
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 55296) {
                this.f6451d = (cCharAt2 << i3) | i2;
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i = i4;
            }
        }
    }

    final String a() {
        return this.f6449b;
    }

    final Object[] b() {
        return this.f6450c;
    }

    @Override // com.google.android.gms.internal.measurement.e7
    public final boolean zza() {
        return (this.f6451d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.e7
    public final h7 zzb() {
        return this.f6448a;
    }

    @Override // com.google.android.gms.internal.measurement.e7
    public final int zzc() {
        return (this.f6451d & 1) == 1 ? 1 : 2;
    }
}
