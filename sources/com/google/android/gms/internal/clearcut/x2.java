package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class x2 implements g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i2 f5529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2 f5530b;

    x2(i2 i2Var, String str, Object[] objArr) {
        this.f5529a = i2Var;
        this.f5530b = new y2(i2Var.getClass(), str, objArr);
    }

    @Override // com.google.android.gms.internal.clearcut.g2
    public final int a() {
        return (this.f5530b.f5535d & 1) == 1 ? e1.e.i : e1.e.j;
    }

    @Override // com.google.android.gms.internal.clearcut.g2
    public final boolean b() {
        return (this.f5530b.f5535d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.clearcut.g2
    public final i2 c() {
        return this.f5529a;
    }

    public final int d() {
        return this.f5530b.f5536e;
    }

    final y2 e() {
        return this.f5530b;
    }

    public final int f() {
        return this.f5530b.h;
    }

    public final int g() {
        return this.f5530b.i;
    }

    public final int h() {
        return this.f5530b.j;
    }

    public final int i() {
        return this.f5530b.m;
    }

    final int[] j() {
        return this.f5530b.n;
    }

    public final int k() {
        return this.f5530b.l;
    }

    public final int l() {
        return this.f5530b.k;
    }
}
