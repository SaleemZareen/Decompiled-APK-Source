package com.bumptech.glide.l;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: StandardGifDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {
    private static final String u = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f3164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f3165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0114a f3166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f3167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f3168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private short[] f3169f;
    private byte[] g;
    private byte[] h;
    private byte[] i;
    private int[] j;
    private int k;
    private c l;
    private Bitmap m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;
    private Boolean s;
    private Bitmap.Config t;

    public e(a.InterfaceC0114a interfaceC0114a, c cVar, ByteBuffer byteBuffer, int i) {
        this(interfaceC0114a);
        q(cVar, byteBuffer, i);
    }

    private int i(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.p + i; i9++) {
            byte[] bArr = this.i;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f3164a[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.p + i11; i12++) {
            byte[] bArr2 = this.i;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f3164a[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    private void j(b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.j;
        int i6 = bVar.f3151d;
        int i7 = this.p;
        int i8 = i6 / i7;
        int i9 = bVar.f3149b / i7;
        int i10 = bVar.f3150c / i7;
        int i11 = bVar.f3148a / i7;
        boolean z = this.k == 0;
        int i12 = this.r;
        int i13 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.f3164a;
        Boolean bool = this.s;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i15 < i8) {
            Boolean bool2 = bool;
            if (bVar.f3152e) {
                if (i16 >= i8) {
                    i = i8;
                    int i18 = i17 + 1;
                    if (i18 == 2) {
                        i17 = i18;
                        i16 = 4;
                    } else if (i18 == 3) {
                        i17 = i18;
                        i16 = 2;
                        i14 = 4;
                    } else if (i18 != 4) {
                        i17 = i18;
                    } else {
                        i17 = i18;
                        i16 = 1;
                        i14 = 2;
                    }
                } else {
                    i = i8;
                }
                i2 = i16 + i14;
            } else {
                i = i8;
                i2 = i16;
                i16 = i15;
            }
            int i19 = i16 + i9;
            boolean z2 = i7 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i15 * i7 * bVar.f3150c;
                if (z2) {
                    int i25 = i21;
                    while (i25 < i22) {
                        int i26 = i9;
                        int i27 = iArr2[bArr[i24] & 255];
                        if (i27 != 0) {
                            iArr[i25] = i27;
                        } else if (z && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i24 += i7;
                        i25++;
                        i9 = i26;
                    }
                } else {
                    i5 = i9;
                    int i28 = ((i22 - i21) * i7) + i24;
                    int i29 = i21;
                    while (true) {
                        i4 = i10;
                        if (i29 < i22) {
                            int i30 = i(i24, i28, bVar.f3150c);
                            if (i30 != 0) {
                                iArr[i29] = i30;
                            } else if (z && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i24 += i7;
                            i29++;
                            i10 = i4;
                        }
                    }
                }
                bool = bool2;
                i15++;
                i9 = i5;
                i10 = i4;
                i8 = i;
                i16 = i3;
            } else {
                i3 = i2;
            }
            i5 = i9;
            i4 = i10;
            bool = bool2;
            i15++;
            i9 = i5;
            i10 = i4;
            i8 = i;
            i16 = i3;
        }
        Boolean bool3 = bool;
        if (this.s == null) {
            this.s = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.j;
        int i = bVar2.f3151d;
        int i2 = bVar2.f3149b;
        int i3 = bVar2.f3150c;
        int i4 = bVar2.f3148a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.f3164a;
        int i6 = 0;
        byte b2 = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = bVar2.f3150c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b3 = bArr[i11];
                int i13 = i;
                int i14 = b3 & 255;
                if (i14 != b2) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b2 = b3;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            bVar2 = bVar;
        }
        this.s = Boolean.valueOf(this.s == null && z && b2 != -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v16, types: [short] */
    /* JADX WARN: Type inference failed for: r7v18 */
    private void l(b bVar) {
        int i;
        int i2;
        short s;
        this = this;
        if (bVar != null) {
            this.f3167d.position(bVar.j);
        }
        if (bVar == null) {
            c cVar = this.l;
            i = cVar.f3159f;
            i2 = cVar.g;
        } else {
            i = bVar.f3150c;
            i2 = bVar.f3151d;
        }
        int i3 = i * i2;
        byte[] bArr = this.i;
        if (bArr == null || bArr.length < i3) {
            this.i = this.f3166c.c(i3);
        }
        byte[] bArr2 = this.i;
        if (this.f3169f == null) {
            this.f3169f = new short[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT];
        }
        short[] sArr = this.f3169f;
        if (this.g == null) {
            this.g = new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT];
        }
        byte[] bArr3 = this.g;
        if (this.h == null) {
            this.h = new byte[4097];
        }
        byte[] bArr4 = this.h;
        int iP = p();
        int i4 = 1 << iP;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iP + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = this.f3168e;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int iO = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = 0;
        int i20 = 0;
        while (i9 < i3) {
            if (iO == 0) {
                iO = o();
                if (iO <= 0) {
                    this.o = 3;
                    break;
                }
                i14 = 0;
            }
            i16 += (bArr5[i14] & 255) << i15;
            i14++;
            iO--;
            int i21 = i15 + 8;
            i12 = i12;
            i18 = i18;
            i11 = i11;
            i7 = i7;
            i20 = i20;
            while (true) {
                if (i21 < i11) {
                    i15 = i21;
                    break;
                }
                int i22 = i6;
                int i23 = i16 & i13;
                i16 >>= i11;
                i21 -= i11;
                if (i23 == i4) {
                    i13 = i8;
                    i11 = i7;
                    i12 = i22;
                    i6 = i12;
                    i18 = -1;
                } else {
                    if (i23 == i5) {
                        i15 = i21;
                        i6 = i22;
                        break;
                    }
                    if (i18 == -1) {
                        bArr2[i17] = bArr3[i23];
                        i17++;
                        i9++;
                        i20 = i23;
                        i18 = i20;
                        i6 = i22;
                        i21 = i21;
                    } else {
                        if (i23 >= i12) {
                            bArr4[i19] = (byte) i20;
                            i19++;
                            s = i18;
                        } else {
                            s = i23;
                        }
                        while (s >= i4) {
                            bArr4[i19] = bArr3[s];
                            i19++;
                            s = sArr[s];
                        }
                        i20 = bArr3[s] & 255;
                        byte b2 = (byte) i20;
                        bArr2[i17] = b2;
                        while (true) {
                            i17++;
                            i9++;
                            if (i19 <= 0) {
                                break;
                            }
                            i19--;
                            bArr2[i17] = bArr4[i19];
                        }
                        byte[] bArr6 = bArr4;
                        if (i12 < 4096) {
                            sArr[i12] = (short) i18;
                            bArr3[i12] = b2;
                            i12++;
                            if ((i12 & i13) == 0 && i12 < 4096) {
                                i11++;
                                i13 += i12;
                            }
                        }
                        i18 = i23;
                        i6 = i22;
                        i21 = i21;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i17, i3, (byte) 0);
    }

    private Bitmap n() {
        Boolean bool = this.s;
        Bitmap bitmapA = this.f3166c.a(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int o() {
        int iP = p();
        if (iP <= 0) {
            return iP;
        }
        ByteBuffer byteBuffer = this.f3167d;
        byteBuffer.get(this.f3168e, 0, Math.min(iP, byteBuffer.remaining()));
        return iP;
    }

    private int p() {
        return this.f3167d.get() & 255;
    }

    private Bitmap r(b bVar, b bVar2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.f3166c.f(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i2 = bVar2.g) > 0) {
            if (i2 == 2) {
                if (!bVar.f3153f) {
                    c cVar = this.l;
                    int i4 = cVar.l;
                    if (bVar.k == null || cVar.j != bVar.h) {
                        i3 = i4;
                    }
                } else if (this.k == 0) {
                    this.s = Boolean.TRUE;
                }
                int i5 = bVar2.f3151d;
                int i6 = this.p;
                int i7 = i5 / i6;
                int i8 = bVar2.f3149b / i6;
                int i9 = bVar2.f3150c / i6;
                int i10 = bVar2.f3148a / i6;
                int i11 = this.r;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i16 = this.r;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.q);
            }
        }
        l(bVar);
        if (bVar.f3152e || this.p != 1) {
            j(bVar);
        } else {
            k(bVar);
        }
        if (this.n && ((i = bVar.g) == 0 || i == 1)) {
            if (this.m == null) {
                this.m = n();
            }
            Bitmap bitmap3 = this.m;
            int i17 = this.r;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.q);
        }
        Bitmap bitmapN = n();
        int i18 = this.r;
        bitmapN.setPixels(iArr, 0, i18, 0, 0, i18, this.q);
        return bitmapN;
    }

    @Override // com.bumptech.glide.l.a
    public int a() {
        return this.k;
    }

    @Override // com.bumptech.glide.l.a
    public synchronized Bitmap b() {
        if (this.l.f3156c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.l.f3156c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (i != 1 && i != 2) {
            this.o = 0;
            if (this.f3168e == null) {
                this.f3168e = this.f3166c.c(255);
            }
            b bVar = this.l.f3158e.get(this.k);
            int i2 = this.k - 1;
            b bVar2 = i2 >= 0 ? this.l.f3158e.get(i2) : null;
            int[] iArr = bVar.k;
            if (iArr == null) {
                iArr = this.l.f3154a;
            }
            this.f3164a = iArr;
            if (iArr != null) {
                if (bVar.f3153f) {
                    System.arraycopy(iArr, 0, this.f3165b, 0, iArr.length);
                    int[] iArr2 = this.f3165b;
                    this.f3164a = iArr2;
                    iArr2[bVar.h] = 0;
                }
                return r(bVar, bVar2);
            }
            String str2 = u;
            if (Log.isLoggable(str2, 3)) {
                Log.d(str2, "No valid color table found for frame #" + this.k);
            }
            this.o = 1;
            return null;
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // com.bumptech.glide.l.a
    public void c() {
        this.k = (this.k + 1) % this.l.f3156c;
    }

    @Override // com.bumptech.glide.l.a
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.f3166c.b(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.f3166c.d(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.f3166c.f(bitmap);
        }
        this.m = null;
        this.f3167d = null;
        this.s = null;
        byte[] bArr2 = this.f3168e;
        if (bArr2 != null) {
            this.f3166c.b(bArr2);
        }
    }

    @Override // com.bumptech.glide.l.a
    public int d() {
        return this.l.f3156c;
    }

    @Override // com.bumptech.glide.l.a
    public int e() {
        int i;
        if (this.l.f3156c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return m(i);
    }

    @Override // com.bumptech.glide.l.a
    public int f() {
        return this.f3167d.limit() + this.i.length + (this.j.length * 4);
    }

    @Override // com.bumptech.glide.l.a
    public void g(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // com.bumptech.glide.l.a
    public ByteBuffer getData() {
        return this.f3167d;
    }

    @Override // com.bumptech.glide.l.a
    public void h() {
        this.k = -1;
    }

    public int m(int i) {
        if (i >= 0) {
            c cVar = this.l;
            if (i < cVar.f3156c) {
                return cVar.f3158e.get(i).i;
            }
        }
        return -1;
    }

    public synchronized void q(c cVar, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = cVar;
            this.k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f3167d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f3167d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator<b> it = cVar.f3158e.iterator();
            while (it.hasNext()) {
                if (it.next().g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = iHighestOneBit;
            int i2 = cVar.f3159f;
            this.r = i2 / iHighestOneBit;
            int i3 = cVar.g;
            this.q = i3 / iHighestOneBit;
            this.i = this.f3166c.c(i2 * i3);
            this.j = this.f3166c.e(this.r * this.q);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0114a interfaceC0114a) {
        this.f3165b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.f3166c = interfaceC0114a;
        this.l = new c();
    }
}
