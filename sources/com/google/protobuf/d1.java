package com.google.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class d1 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f9754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f9756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9757d;

    d1(q0 q0Var, String str, Object[] objArr) {
        this.f9754a = q0Var;
        this.f9755b = str;
        this.f9756c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f9757d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f9757d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.protobuf.o0
    public boolean a() {
        return (this.f9757d & 2) == 2;
    }

    @Override // com.google.protobuf.o0
    public a1 b() {
        return (this.f9757d & 1) == 1 ? a1.PROTO2 : a1.PROTO3;
    }

    @Override // com.google.protobuf.o0
    public q0 c() {
        return this.f9754a;
    }

    Object[] d() {
        return this.f9756c;
    }

    String e() {
        return this.f9755b;
    }
}
