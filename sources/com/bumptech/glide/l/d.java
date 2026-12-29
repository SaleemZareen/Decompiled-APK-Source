package com.bumptech.glide.l;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: GifHeaderParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f3161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f3162c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3160a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3163d = 0;

    private boolean b() {
        return this.f3162c.f3155b != 0;
    }

    private int d() {
        try {
            return this.f3161b.get() & 255;
        } catch (Exception unused) {
            this.f3162c.f3155b = 1;
            return 0;
        }
    }

    private void e() {
        this.f3162c.f3157d.f3148a = n();
        this.f3162c.f3157d.f3149b = n();
        this.f3162c.f3157d.f3150c = n();
        this.f3162c.f3157d.f3151d = n();
        int iD = d();
        boolean z = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f3162c.f3157d;
        bVar.f3152e = (iD & 64) != 0;
        if (z) {
            bVar.k = g(iPow);
        } else {
            bVar.k = null;
        }
        this.f3162c.f3157d.j = this.f3161b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f3162c;
        cVar.f3156c++;
        cVar.f3158e.add(cVar.f3157d);
    }

    private void f() {
        int iD = d();
        this.f3163d = iD;
        if (iD <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.f3163d;
                if (i >= i3) {
                    return;
                }
                i2 = i3 - i;
                this.f3161b.get(this.f3160a, i, i2);
                i += i2;
            } catch (Exception e2) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f3163d, e2);
                }
                this.f3162c.f3155b = 1;
                return;
            }
        }
    }

    private int[] g(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f3161b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e2);
            }
            this.f3162c.f3155b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i) {
        boolean z = false;
        while (!z && !b() && this.f3162c.f3156c <= i) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f3162c.f3157d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.f3160a[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f3162c;
                if (cVar.f3157d == null) {
                    cVar.f3157d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f3162c.f3155b = 1;
            } else {
                z = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f3162c.f3157d;
        int i = (iD & 28) >> 2;
        bVar.g = i;
        if (i == 0) {
            bVar.g = 1;
        }
        bVar.f3153f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f3162c.f3157d;
        bVar2.i = iN * 10;
        bVar2.h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f3162c.f3155b = 1;
            return;
        }
        l();
        if (!this.f3162c.h || b()) {
            return;
        }
        c cVar = this.f3162c;
        cVar.f3154a = g(cVar.i);
        c cVar2 = this.f3162c;
        cVar2.l = cVar2.f3154a[cVar2.j];
    }

    private void l() {
        this.f3162c.f3159f = n();
        this.f3162c.g = n();
        int iD = d();
        c cVar = this.f3162c;
        cVar.h = (iD & 128) != 0;
        cVar.i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f3162c.j = d();
        this.f3162c.k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f3160a;
            if (bArr[0] == 1) {
                this.f3162c.m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f3163d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f3161b.getShort();
    }

    private void o() {
        this.f3161b = null;
        Arrays.fill(this.f3160a, (byte) 0);
        this.f3162c = new c();
        this.f3163d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f3161b.position(Math.min(this.f3161b.position() + iD, this.f3161b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f3161b = null;
        this.f3162c = null;
    }

    public c c() {
        if (this.f3161b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f3162c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f3162c;
            if (cVar.f3156c < 0) {
                cVar.f3155b = 1;
            }
        }
        return this.f3162c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3161b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3161b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
