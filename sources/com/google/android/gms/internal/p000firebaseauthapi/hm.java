package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class hm extends km {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final byte[] f5896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f5897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f5898f;
    int g;

    hm(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.f5896d = bArr;
        this.f5897e = bArr.length;
    }

    final void K(byte b2) {
        byte[] bArr = this.f5896d;
        int i = this.f5898f;
        this.f5898f = i + 1;
        bArr[i] = b2;
        this.g++;
    }

    final void L(int i) {
        if (!km.f5950c) {
            while ((i & (-128)) != 0) {
                byte[] bArr = this.f5896d;
                int i2 = this.f5898f;
                this.f5898f = i2 + 1;
                bArr[i2] = (byte) ((i & 127) | 128);
                this.g++;
                i >>>= 7;
            }
            byte[] bArr2 = this.f5896d;
            int i3 = this.f5898f;
            this.f5898f = i3 + 1;
            bArr2[i3] = (byte) i;
            this.g++;
            return;
        }
        long j = this.f5898f;
        while ((i & (-128)) != 0) {
            byte[] bArr3 = this.f5896d;
            int i4 = this.f5898f;
            this.f5898f = i4 + 1;
            f1.z(bArr3, i4, (byte) ((i & 127) | 128));
            i >>>= 7;
        }
        byte[] bArr4 = this.f5896d;
        int i5 = this.f5898f;
        this.f5898f = i5 + 1;
        f1.z(bArr4, i5, (byte) i);
        this.g += (int) (((long) this.f5898f) - j);
    }

    final void M(long j) {
        if (!km.f5950c) {
            while ((j & (-128)) != 0) {
                byte[] bArr = this.f5896d;
                int i = this.f5898f;
                this.f5898f = i + 1;
                bArr[i] = (byte) ((((int) j) & 127) | 128);
                this.g++;
                j >>>= 7;
            }
            byte[] bArr2 = this.f5896d;
            int i2 = this.f5898f;
            this.f5898f = i2 + 1;
            bArr2[i2] = (byte) j;
            this.g++;
            return;
        }
        long j2 = this.f5898f;
        while ((j & (-128)) != 0) {
            byte[] bArr3 = this.f5896d;
            int i3 = this.f5898f;
            this.f5898f = i3 + 1;
            f1.z(bArr3, i3, (byte) ((((int) j) & 127) | 128));
            j >>>= 7;
        }
        byte[] bArr4 = this.f5896d;
        int i4 = this.f5898f;
        this.f5898f = i4 + 1;
        f1.z(bArr4, i4, (byte) j);
        this.g += (int) (((long) this.f5898f) - j2);
    }

    final void N(int i) {
        byte[] bArr = this.f5896d;
        int i2 = this.f5898f;
        int i3 = i2 + 1;
        this.f5898f = i3;
        bArr[i2] = (byte) (i & 255);
        int i4 = i3 + 1;
        this.f5898f = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i4 + 1;
        this.f5898f = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f5898f = i5 + 1;
        bArr[i5] = (byte) ((i >> 24) & 255);
        this.g += 4;
    }

    final void O(long j) {
        byte[] bArr = this.f5896d;
        int i = this.f5898f;
        int i2 = i + 1;
        this.f5898f = i2;
        bArr[i] = (byte) (j & 255);
        int i3 = i2 + 1;
        this.f5898f = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i3 + 1;
        this.f5898f = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i4 + 1;
        this.f5898f = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i5 + 1;
        this.f5898f = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i6 + 1;
        this.f5898f = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i7 + 1;
        this.f5898f = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f5898f = i8 + 1;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        this.g += 8;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.km
    public final int s() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }
}
