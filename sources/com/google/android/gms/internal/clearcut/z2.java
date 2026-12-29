package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5550b = 0;

    z2(String str) {
        this.f5549a = str;
    }

    final boolean a() {
        return this.f5550b < this.f5549a.length();
    }

    final int b() {
        String str = this.f5549a;
        int i = this.f5550b;
        this.f5550b = i + 1;
        char cCharAt = str.charAt(i);
        if (cCharAt < 55296) {
            return cCharAt;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            String str2 = this.f5549a;
            int i4 = this.f5550b;
            this.f5550b = i4 + 1;
            char cCharAt2 = str2.charAt(i4);
            if (cCharAt2 < 55296) {
                return i2 | (cCharAt2 << i3);
            }
            i2 |= (cCharAt2 & 8191) << i3;
            i3 += 13;
        }
    }
}
