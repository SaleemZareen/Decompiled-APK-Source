package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class dm extends em {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f5814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5817f;
    private int g;
    private int h;

    /* synthetic */ dm(byte[] bArr, int i, int i2, boolean z, cm cmVar) {
        super(null);
        this.h = Integer.MAX_VALUE;
        this.f5814c = bArr;
        this.f5815d = i2;
        this.f5817f = 0;
    }

    private final void v() {
        int i = this.f5815d + this.f5816e;
        this.f5815d = i;
        int i2 = this.h;
        if (i <= i2) {
            this.f5816e = 0;
            return;
        }
        int i3 = i - i2;
        this.f5816e = i3;
        this.f5815d = i - i3;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final int a() throws IOException {
        if (j()) {
            this.g = 0;
            return 0;
        }
        int iO = o();
        this.g = iO;
        if ((iO >>> 3) != 0) {
            return iO;
        }
        throw zzzw.e();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final void b(int i) throws zzzw {
        if (this.g != i) {
            throw zzzw.f();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final boolean c(int i) throws IOException {
        int iA;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.f5815d - this.f5817f < 10) {
                while (i3 < 10) {
                    if (t() < 0) {
                        i3++;
                    }
                }
                throw zzzw.d();
            }
            while (i3 < 10) {
                byte[] bArr = this.f5814c;
                int i4 = this.f5817f;
                this.f5817f = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw zzzw.d();
            return true;
        }
        if (i2 == 1) {
            u(8);
            return true;
        }
        if (i2 == 2) {
            u(o());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzzw.g();
            }
            u(4);
            return true;
        }
        do {
            iA = a();
            if (iA == 0) {
                break;
            }
        } while (c(iA));
        b(((i >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final boolean d() throws IOException {
        return p() != 0;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final String e() throws IOException {
        int iO = o();
        if (iO > 0) {
            int i = this.f5815d;
            int i2 = this.f5817f;
            if (iO <= i - i2) {
                String str = new String(this.f5814c, i2, iO, hn.f5899a);
                this.f5817f += iO;
                return str;
            }
        }
        if (iO == 0) {
            return BuildConfig.FLAVOR;
        }
        if (iO < 0) {
            throw zzzw.c();
        }
        throw zzzw.b();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final String f() throws IOException {
        int iO = o();
        if (iO > 0) {
            int i = this.f5815d;
            int i2 = this.f5817f;
            if (iO <= i - i2) {
                String strE = l1.e(this.f5814c, i2, iO);
                this.f5817f += iO;
                return strE;
            }
        }
        if (iO == 0) {
            return BuildConfig.FLAVOR;
        }
        if (iO <= 0) {
            throw zzzw.c();
        }
        throw zzzw.b();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final bm g() throws IOException {
        int iO = o();
        if (iO > 0) {
            int i = this.f5815d;
            int i2 = this.f5817f;
            if (iO <= i - i2) {
                bm bmVarR = bm.r(this.f5814c, i2, iO);
                this.f5817f += iO;
                return bmVarR;
            }
        }
        if (iO == 0) {
            return bm.g;
        }
        if (iO > 0) {
            int i3 = this.f5815d;
            int i4 = this.f5817f;
            if (iO <= i3 - i4) {
                int i5 = iO + i4;
                this.f5817f = i5;
                return bm.w(Arrays.copyOfRange(this.f5814c, i4, i5));
            }
        }
        if (iO <= 0) {
            throw zzzw.c();
        }
        throw zzzw.b();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final int h(int i) throws zzzw {
        if (i < 0) {
            throw zzzw.c();
        }
        int i2 = i + this.f5817f;
        int i3 = this.h;
        if (i2 > i3) {
            throw zzzw.b();
        }
        this.h = i2;
        v();
        return i3;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final void i(int i) {
        this.h = i;
        v();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final boolean j() throws IOException {
        return this.f5817f == this.f5815d;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.em
    public final int k() {
        return this.f5817f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r2[r3] >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int o() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f5817f
            int r1 = r5.f5815d
            if (r1 != r0) goto L7
            goto L6c
        L7:
            byte[] r2 = r5.f5814c
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L12
            r5.f5817f = r3
            return r0
        L12:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L6c
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L23
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L69
        L23:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L30
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L2e:
            r1 = r3
            goto L69
        L30:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L3e
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L69
        L3e:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L2e
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L69
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2e
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L69
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2e
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L6c
        L69:
            r5.f5817f = r1
            return r0
        L6c:
            long r0 = r5.q()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p000firebaseauthapi.dm.o():int");
    }

    public final long p() throws IOException {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = this.f5817f;
        int i3 = this.f5815d;
        if (i3 != i2) {
            byte[] bArr = this.f5814c;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f5817f = i4;
                return b2;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b2 ^ (bArr[i4] << 7);
                if (i6 >= 0) {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 < 0) {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            long j5 = (((long) bArr[i5]) << 28) ^ ((long) i9);
                            if (j5 >= 0) {
                                j4 = 266354560;
                            } else {
                                int i10 = i7 + 1;
                                long j6 = j5 ^ (((long) bArr[i7]) << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i7 = i10 + 1;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i10 = i7 + 1;
                                        j6 = j5 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i7 = i10 + 1;
                                            j = (j6 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                i10 = i7 + 1;
                                                if (bArr[i7] >= 0) {
                                                    j2 = j;
                                                }
                                            }
                                        }
                                        i5 = i10;
                                    }
                                }
                                j2 = j3 ^ j6;
                                i5 = i10;
                            }
                            j = j5 ^ j4;
                        }
                        this.f5817f = i5;
                        return j2;
                    }
                    j = i8 ^ 16256;
                    i5 = i7;
                    j2 = j;
                    this.f5817f = i5;
                    return j2;
                }
                i = i6 ^ (-128);
                j2 = i;
                this.f5817f = i5;
                return j2;
            }
        }
        return q();
    }

    final long q() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bT = t();
            j |= ((long) (bT & 127)) << i;
            if ((bT & 128) == 0) {
                return j;
            }
        }
        throw zzzw.d();
    }

    public final int r() throws IOException {
        int i = this.f5817f;
        if (this.f5815d - i < 4) {
            throw zzzw.b();
        }
        byte[] bArr = this.f5814c;
        this.f5817f = i + 4;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long s() throws IOException {
        int i = this.f5817f;
        if (this.f5815d - i < 8) {
            throw zzzw.b();
        }
        byte[] bArr = this.f5814c;
        this.f5817f = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public final byte t() throws IOException {
        int i = this.f5817f;
        if (i == this.f5815d) {
            throw zzzw.b();
        }
        byte[] bArr = this.f5814c;
        this.f5817f = i + 1;
        return bArr[i];
    }

    public final void u(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.f5815d;
            int i3 = this.f5817f;
            if (i <= i2 - i3) {
                this.f5817f = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw zzzw.b();
        }
        throw zzzw.c();
    }
}
