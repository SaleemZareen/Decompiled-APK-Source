package okhttp3.internal.http2;

import java.util.Arrays;

/* JADX INFO: compiled from: Settings.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f12378b = new int[10];

    void a() {
        this.f12377a = 0;
        Arrays.fill(this.f12378b, 0);
    }

    int b(int i) {
        return this.f12378b[i];
    }

    int c() {
        if ((this.f12377a & 2) != 0) {
            return this.f12378b[1];
        }
        return -1;
    }

    int d() {
        if ((this.f12377a & 128) != 0) {
            return this.f12378b[7];
        }
        return 65535;
    }

    int e(int i) {
        return (this.f12377a & 16) != 0 ? this.f12378b[4] : i;
    }

    int f(int i) {
        return (this.f12377a & 32) != 0 ? this.f12378b[5] : i;
    }

    boolean g(int i) {
        return ((1 << i) & this.f12377a) != 0;
    }

    void h(l lVar) {
        for (int i = 0; i < 10; i++) {
            if (lVar.g(i)) {
                i(i, lVar.b(i));
            }
        }
    }

    l i(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f12378b;
            if (i < iArr.length) {
                this.f12377a = (1 << i) | this.f12377a;
                iArr[i] = i2;
            }
        }
        return this;
    }

    int j() {
        return Integer.bitCount(this.f12377a);
    }
}
