package com.google.zxing.f.b;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: State.java */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final f f9907e = new f(g.f9912b, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f9909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9911d;

    private f(g gVar, int i, int i2, int i3) {
        this.f9909b = gVar;
        this.f9908a = i;
        this.f9910c = i2;
        this.f9911d = i3;
    }

    f a(int i) {
        int i2;
        g gVarA = this.f9909b;
        int i3 = this.f9908a;
        int i4 = this.f9911d;
        if (i3 == 4 || i3 == 2) {
            int i5 = d.f9901c[i3][0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVarA = gVarA.a(i6, i7);
            i4 += i7;
            i3 = 0;
        }
        int i8 = this.f9910c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        f fVar = new f(gVarA, i3, i8 + 1, i4 + i2);
        return fVar.f9910c == 2078 ? fVar.b(i + 1) : fVar;
    }

    f b(int i) {
        int i2 = this.f9910c;
        return i2 == 0 ? this : new f(this.f9909b.b(i - i2, i2), this.f9908a, 0, this.f9911d);
    }

    int c() {
        return this.f9910c;
    }

    int d() {
        return this.f9911d;
    }

    int e() {
        return this.f9908a;
    }

    boolean f(f fVar) {
        int i;
        int i2 = this.f9911d + (d.f9901c[this.f9908a][fVar.f9908a] >> 16);
        int i3 = fVar.f9910c;
        if (i3 > 0 && ((i = this.f9910c) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= fVar.f9911d;
    }

    f g(int i, int i2) {
        int i3 = this.f9911d;
        g gVarA = this.f9909b;
        int i4 = this.f9908a;
        if (i != i4) {
            int i5 = d.f9901c[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            gVarA = gVarA.a(i6, i7);
            i3 += i7;
        }
        int i8 = i == 2 ? 4 : 5;
        return new f(gVarA.a(i2, i8), i, 0, i3 + i8);
    }

    f h(int i, int i2) {
        g gVar = this.f9909b;
        int i3 = this.f9908a;
        int i4 = i3 == 2 ? 4 : 5;
        return new f(gVar.a(d.f9903e[i3][i], i4).a(i2, 5), this.f9908a, 0, this.f9911d + i4 + 5);
    }

    com.google.zxing.g.a i(byte[] bArr) {
        LinkedList linkedList = new LinkedList();
        for (g gVarD = b(bArr.length).f9909b; gVarD != null; gVarD = gVarD.d()) {
            linkedList.addFirst(gVarD);
        }
        com.google.zxing.g.a aVar = new com.google.zxing.g.a();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).c(aVar, bArr);
        }
        return aVar;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", d.f9900b[this.f9908a], Integer.valueOf(this.f9911d), Integer.valueOf(this.f9910c));
    }
}
