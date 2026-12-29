package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes.dex */
final class q5 implements b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d5 f5650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f5652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5653d;

    q5(d5 d5Var, String str, Object[] objArr) {
        this.f5650a = d5Var;
        this.f5651b = str;
        this.f5652c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f5653d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f5653d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.android.gms.internal.drive.b5
    public final int a() {
        return (this.f5653d & 1) == 1 ? z3.d.i : z3.d.j;
    }

    @Override // com.google.android.gms.internal.drive.b5
    public final boolean b() {
        return (this.f5653d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.drive.b5
    public final d5 c() {
        return this.f5650a;
    }

    final String d() {
        return this.f5651b;
    }

    final Object[] e() {
        return this.f5652c;
    }
}
