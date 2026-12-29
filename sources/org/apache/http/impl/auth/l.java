package org.apache.http.impl.auth;

import java.nio.charset.Charset;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: NTLMEngineImpl.java */
/* JADX INFO: loaded from: classes2.dex */
final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f12645a = Charset.forName("UnicodeLittleUnmarked");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f12646b = org.apache.http.b.f12437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SecureRandom f12647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f12648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f12649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12650f;

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final byte[] f12657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final byte[] f12658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final MessageDigest f12659c;

        b(byte[] bArr) {
            MessageDigest messageDigestE = l.E();
            this.f12659c = messageDigestE;
            this.f12657a = new byte[64];
            this.f12658b = new byte[64];
            int length = bArr.length;
            if (length > 64) {
                messageDigestE.update(bArr);
                bArr = messageDigestE.digest();
                length = bArr.length;
            }
            int i = 0;
            while (i < length) {
                this.f12657a[i] = (byte) (54 ^ bArr[i]);
                this.f12658b[i] = (byte) (92 ^ bArr[i]);
                i++;
            }
            while (i < 64) {
                this.f12657a[i] = 54;
                this.f12658b[i] = 92;
                i++;
            }
            this.f12659c.reset();
            this.f12659c.update(this.f12657a);
        }

        byte[] a() {
            byte[] bArrDigest = this.f12659c.digest();
            this.f12659c.update(this.f12658b);
            return this.f12659c.digest(bArrDigest);
        }

        void b(byte[] bArr) {
            this.f12659c.update(bArr);
        }
    }

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f12660a = 1732584193;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f12661b = -271733879;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f12662c = -1732584194;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f12663d = 271733878;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected long f12664e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final byte[] f12665f = new byte[64];

        c() {
        }

        byte[] a() {
            int i = (int) (this.f12664e & 63);
            int i2 = i < 56 ? 56 - i : 120 - i;
            byte[] bArr = new byte[i2 + 8];
            bArr[0] = -128;
            for (int i3 = 0; i3 < 8; i3++) {
                bArr[i2 + i3] = (byte) ((this.f12664e * 8) >>> (i3 * 8));
            }
            f(bArr);
            byte[] bArr2 = new byte[16];
            l.Y(bArr2, this.f12660a, 0);
            l.Y(bArr2, this.f12661b, 4);
            l.Y(bArr2, this.f12662c, 8);
            l.Y(bArr2, this.f12663d, 12);
            return bArr2;
        }

        protected void b() {
            int[] iArr = new int[16];
            for (int i = 0; i < 16; i++) {
                byte[] bArr = this.f12665f;
                int i2 = i * 4;
                iArr[i] = (bArr[i2] & 255) + ((bArr[i2 + 1] & 255) << 8) + ((bArr[i2 + 2] & 255) << 16) + ((bArr[i2 + 3] & 255) << 24);
            }
            int i3 = this.f12660a;
            int i4 = this.f12661b;
            int i5 = this.f12662c;
            int i6 = this.f12663d;
            c(iArr);
            d(iArr);
            e(iArr);
            this.f12660a += i3;
            this.f12661b += i4;
            this.f12662c += i5;
            this.f12663d += i6;
        }

        protected void c(int[] iArr) {
            int iW = l.W(this.f12660a + l.c(this.f12661b, this.f12662c, this.f12663d) + iArr[0], 3);
            this.f12660a = iW;
            int iW2 = l.W(this.f12663d + l.c(iW, this.f12661b, this.f12662c) + iArr[1], 7);
            this.f12663d = iW2;
            int iW3 = l.W(this.f12662c + l.c(iW2, this.f12660a, this.f12661b) + iArr[2], 11);
            this.f12662c = iW3;
            int iW4 = l.W(this.f12661b + l.c(iW3, this.f12663d, this.f12660a) + iArr[3], 19);
            this.f12661b = iW4;
            int iW5 = l.W(this.f12660a + l.c(iW4, this.f12662c, this.f12663d) + iArr[4], 3);
            this.f12660a = iW5;
            int iW6 = l.W(this.f12663d + l.c(iW5, this.f12661b, this.f12662c) + iArr[5], 7);
            this.f12663d = iW6;
            int iW7 = l.W(this.f12662c + l.c(iW6, this.f12660a, this.f12661b) + iArr[6], 11);
            this.f12662c = iW7;
            int iW8 = l.W(this.f12661b + l.c(iW7, this.f12663d, this.f12660a) + iArr[7], 19);
            this.f12661b = iW8;
            int iW9 = l.W(this.f12660a + l.c(iW8, this.f12662c, this.f12663d) + iArr[8], 3);
            this.f12660a = iW9;
            int iW10 = l.W(this.f12663d + l.c(iW9, this.f12661b, this.f12662c) + iArr[9], 7);
            this.f12663d = iW10;
            int iW11 = l.W(this.f12662c + l.c(iW10, this.f12660a, this.f12661b) + iArr[10], 11);
            this.f12662c = iW11;
            int iW12 = l.W(this.f12661b + l.c(iW11, this.f12663d, this.f12660a) + iArr[11], 19);
            this.f12661b = iW12;
            int iW13 = l.W(this.f12660a + l.c(iW12, this.f12662c, this.f12663d) + iArr[12], 3);
            this.f12660a = iW13;
            int iW14 = l.W(this.f12663d + l.c(iW13, this.f12661b, this.f12662c) + iArr[13], 7);
            this.f12663d = iW14;
            int iW15 = l.W(this.f12662c + l.c(iW14, this.f12660a, this.f12661b) + iArr[14], 11);
            this.f12662c = iW15;
            this.f12661b = l.W(this.f12661b + l.c(iW15, this.f12663d, this.f12660a) + iArr[15], 19);
        }

        protected void d(int[] iArr) {
            int iW = l.W(this.f12660a + l.d(this.f12661b, this.f12662c, this.f12663d) + iArr[0] + 1518500249, 3);
            this.f12660a = iW;
            int iW2 = l.W(this.f12663d + l.d(iW, this.f12661b, this.f12662c) + iArr[4] + 1518500249, 5);
            this.f12663d = iW2;
            int iW3 = l.W(this.f12662c + l.d(iW2, this.f12660a, this.f12661b) + iArr[8] + 1518500249, 9);
            this.f12662c = iW3;
            int iW4 = l.W(this.f12661b + l.d(iW3, this.f12663d, this.f12660a) + iArr[12] + 1518500249, 13);
            this.f12661b = iW4;
            int iW5 = l.W(this.f12660a + l.d(iW4, this.f12662c, this.f12663d) + iArr[1] + 1518500249, 3);
            this.f12660a = iW5;
            int iW6 = l.W(this.f12663d + l.d(iW5, this.f12661b, this.f12662c) + iArr[5] + 1518500249, 5);
            this.f12663d = iW6;
            int iW7 = l.W(this.f12662c + l.d(iW6, this.f12660a, this.f12661b) + iArr[9] + 1518500249, 9);
            this.f12662c = iW7;
            int iW8 = l.W(this.f12661b + l.d(iW7, this.f12663d, this.f12660a) + iArr[13] + 1518500249, 13);
            this.f12661b = iW8;
            int iW9 = l.W(this.f12660a + l.d(iW8, this.f12662c, this.f12663d) + iArr[2] + 1518500249, 3);
            this.f12660a = iW9;
            int iW10 = l.W(this.f12663d + l.d(iW9, this.f12661b, this.f12662c) + iArr[6] + 1518500249, 5);
            this.f12663d = iW10;
            int iW11 = l.W(this.f12662c + l.d(iW10, this.f12660a, this.f12661b) + iArr[10] + 1518500249, 9);
            this.f12662c = iW11;
            int iW12 = l.W(this.f12661b + l.d(iW11, this.f12663d, this.f12660a) + iArr[14] + 1518500249, 13);
            this.f12661b = iW12;
            int iW13 = l.W(this.f12660a + l.d(iW12, this.f12662c, this.f12663d) + iArr[3] + 1518500249, 3);
            this.f12660a = iW13;
            int iW14 = l.W(this.f12663d + l.d(iW13, this.f12661b, this.f12662c) + iArr[7] + 1518500249, 5);
            this.f12663d = iW14;
            int iW15 = l.W(this.f12662c + l.d(iW14, this.f12660a, this.f12661b) + iArr[11] + 1518500249, 9);
            this.f12662c = iW15;
            this.f12661b = l.W(this.f12661b + l.d(iW15, this.f12663d, this.f12660a) + iArr[15] + 1518500249, 13);
        }

        protected void e(int[] iArr) {
            int iW = l.W(this.f12660a + l.e(this.f12661b, this.f12662c, this.f12663d) + iArr[0] + 1859775393, 3);
            this.f12660a = iW;
            int iW2 = l.W(this.f12663d + l.e(iW, this.f12661b, this.f12662c) + iArr[8] + 1859775393, 9);
            this.f12663d = iW2;
            int iW3 = l.W(this.f12662c + l.e(iW2, this.f12660a, this.f12661b) + iArr[4] + 1859775393, 11);
            this.f12662c = iW3;
            int iW4 = l.W(this.f12661b + l.e(iW3, this.f12663d, this.f12660a) + iArr[12] + 1859775393, 15);
            this.f12661b = iW4;
            int iW5 = l.W(this.f12660a + l.e(iW4, this.f12662c, this.f12663d) + iArr[2] + 1859775393, 3);
            this.f12660a = iW5;
            int iW6 = l.W(this.f12663d + l.e(iW5, this.f12661b, this.f12662c) + iArr[10] + 1859775393, 9);
            this.f12663d = iW6;
            int iW7 = l.W(this.f12662c + l.e(iW6, this.f12660a, this.f12661b) + iArr[6] + 1859775393, 11);
            this.f12662c = iW7;
            int iW8 = l.W(this.f12661b + l.e(iW7, this.f12663d, this.f12660a) + iArr[14] + 1859775393, 15);
            this.f12661b = iW8;
            int iW9 = l.W(this.f12660a + l.e(iW8, this.f12662c, this.f12663d) + iArr[1] + 1859775393, 3);
            this.f12660a = iW9;
            int iW10 = l.W(this.f12663d + l.e(iW9, this.f12661b, this.f12662c) + iArr[9] + 1859775393, 9);
            this.f12663d = iW10;
            int iW11 = l.W(this.f12662c + l.e(iW10, this.f12660a, this.f12661b) + iArr[5] + 1859775393, 11);
            this.f12662c = iW11;
            int iW12 = l.W(this.f12661b + l.e(iW11, this.f12663d, this.f12660a) + iArr[13] + 1859775393, 15);
            this.f12661b = iW12;
            int iW13 = l.W(this.f12660a + l.e(iW12, this.f12662c, this.f12663d) + iArr[3] + 1859775393, 3);
            this.f12660a = iW13;
            int iW14 = l.W(this.f12663d + l.e(iW13, this.f12661b, this.f12662c) + iArr[11] + 1859775393, 9);
            this.f12663d = iW14;
            int iW15 = l.W(this.f12662c + l.e(iW14, this.f12660a, this.f12661b) + iArr[7] + 1859775393, 11);
            this.f12662c = iW15;
            this.f12661b = l.W(this.f12661b + l.e(iW15, this.f12663d, this.f12660a) + iArr[15] + 1859775393, 15);
        }

        void f(byte[] bArr) {
            byte[] bArr2;
            int i = (int) (this.f12664e & 63);
            int i2 = 0;
            while (true) {
                int length = (bArr.length - i2) + i;
                bArr2 = this.f12665f;
                if (length < bArr2.length) {
                    break;
                }
                int length2 = bArr2.length - i;
                System.arraycopy(bArr, i2, bArr2, i, length2);
                this.f12664e += (long) length2;
                i2 += length2;
                b();
                i = 0;
            }
            if (i2 < bArr.length) {
                int length3 = bArr.length - i2;
                System.arraycopy(bArr, i2, bArr2, i, length3);
                this.f12664e += (long) length3;
            }
        }
    }

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    static class e extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f12668c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final byte[] f12669d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12670e = m();

        e() {
        }

        private int m() {
            return -1576500735;
        }

        @Override // org.apache.http.impl.auth.l.d
        protected void e() {
            byte[] bArr = this.f12669d;
            int length = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.f12668c;
            int length2 = bArr2 != null ? bArr2.length : 0;
            i(length2 + 40 + length, 1);
            c(this.f12670e);
            d(length);
            d(length);
            c(length2 + 32 + 8);
            d(length2);
            d(length2);
            c(40);
            d(261);
            c(2600);
            d(3840);
            byte[] bArr3 = this.f12668c;
            if (bArr3 != null) {
                b(bArr3);
            }
            byte[] bArr4 = this.f12669d;
            if (bArr4 != null) {
                b(bArr4);
            }
        }
    }

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    static class f extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final byte[] f12671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected String f12672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected byte[] f12673e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final int f12674f;

        f(String str) throws NTLMEngineException {
            this(org.apache.commons.codec.b.a.m(str.getBytes(l.f12646b)));
        }

        byte[] m() {
            return this.f12671c;
        }

        int n() {
            return this.f12674f;
        }

        String o() {
            return this.f12672d;
        }

        byte[] p() {
            return this.f12673e;
        }

        f(byte[] bArr) throws NTLMEngineException {
            super(bArr, 2);
            byte[] bArr2 = new byte[8];
            this.f12671c = bArr2;
            j(bArr2, 24);
            int iL = l(20);
            this.f12674f = iL;
            this.f12672d = null;
            if (g() >= 20) {
                byte[] bArrK = k(12);
                if (bArrK.length != 0) {
                    this.f12672d = new String(bArrK, l.D(iL));
                }
            }
            this.f12673e = null;
            if (g() >= 48) {
                byte[] bArrK2 = k(40);
                if (bArrK2.length != 0) {
                    this.f12673e = bArrK2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    static class g extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final byte[] f12675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final byte[] f12676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final int f12677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final byte[] f12678f;
        protected final byte[] g;
        protected final byte[] h;
        protected byte[] i;
        protected byte[] j;
        protected final byte[] k;
        protected final byte[] l;
        protected final boolean m;

        g(String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2) throws NTLMEngineException {
            this(str, str2, str3, str4, bArr, i, str5, bArr2, null, null, null);
        }

        private byte[] m(byte[] bArr, Certificate certificate) throws NTLMEngineException {
            byte[] bArr2 = new byte[bArr.length + 8 + 20];
            int length = bArr.length - 4;
            System.arraycopy(bArr, 0, bArr2, 0, length);
            l.Z(bArr2, 6, length);
            l.Z(bArr2, 4, length + 2);
            l.Y(bArr2, 2, length + 4);
            l.Z(bArr2, 10, length + 8);
            l.Z(bArr2, 16, length + 10);
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(certificate.getEncoded());
                byte[] bArr3 = new byte[l.f12649e.length + 20 + bArrDigest.length];
                l.Y(bArr3, 53, 16);
                System.arraycopy(l.f12649e, 0, bArr3, 20, l.f12649e.length);
                System.arraycopy(bArrDigest, 0, bArr3, l.f12649e.length + 20, bArrDigest.length);
                System.arraycopy(l.E().digest(bArr3), 0, bArr2, length + 12, 16);
                return bArr2;
            } catch (NoSuchAlgorithmException e2) {
                throw new NTLMEngineException(e2.getMessage(), e2);
            } catch (CertificateEncodingException e3) {
                throw new NTLMEngineException(e3.getMessage(), e3);
            }
        }

        @Override // org.apache.http.impl.auth.l.d
        protected void e() {
            int length = this.j.length;
            int length2 = this.i.length;
            byte[] bArr = this.f12678f;
            int length3 = bArr != null ? bArr.length : 0;
            byte[] bArr2 = this.g;
            int length4 = bArr2 != null ? bArr2.length : 0;
            int length5 = this.h.length;
            byte[] bArr3 = this.k;
            int length6 = bArr3 != null ? bArr3.length : 0;
            int i = (this.m ? 16 : 0) + 72;
            int i2 = i + length2;
            int i3 = i2 + length;
            int i4 = i3 + length3;
            int i5 = i4 + length5;
            int i6 = i5 + length4;
            i(i6 + length6, 3);
            d(length2);
            d(length2);
            c(i);
            d(length);
            d(length);
            c(i2);
            d(length3);
            d(length3);
            c(i3);
            d(length5);
            d(length5);
            c(i4);
            d(length4);
            d(length4);
            c(i5);
            d(length6);
            d(length6);
            c(i6);
            c(this.f12677e);
            d(261);
            c(2600);
            d(3840);
            int i7 = -1;
            if (this.m) {
                i7 = this.f12667b;
                this.f12667b = i7 + 16;
            }
            b(this.i);
            b(this.j);
            b(this.f12678f);
            b(this.h);
            b(this.g);
            byte[] bArr4 = this.k;
            if (bArr4 != null) {
                b(bArr4);
            }
            if (this.m) {
                b bVar = new b(this.l);
                bVar.b(this.f12675c);
                bVar.b(this.f12676d);
                bVar.b(this.f12666a);
                byte[] bArrA = bVar.a();
                System.arraycopy(bArrA, 0, this.f12666a, i7, bArrA.length);
            }
        }

        g(String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2, Certificate certificate, byte[] bArr3, byte[] bArr4) throws NTLMEngineException {
            this(l.f12647c, System.currentTimeMillis(), str, str2, str3, str4, bArr, i, str5, bArr2, certificate, bArr3, bArr4);
        }

        g(Random random, long j, String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2, Certificate certificate, byte[] bArr3, byte[] bArr4) throws NTLMEngineException {
            byte[] bArr5;
            byte[] bArrF;
            if (random != null) {
                this.f12677e = i;
                this.f12675c = bArr3;
                this.f12676d = bArr4;
                String strA = l.A(str2);
                String strZ = l.z(str);
                if (certificate != null) {
                    byte[] bArrM = m(bArr2, certificate);
                    this.m = true;
                    bArr5 = bArrM;
                } else {
                    this.m = false;
                    bArr5 = bArr2;
                }
                a aVar = new a(random, j, strZ, str3, str4, bArr, str5, bArr5);
                try {
                    if ((8388608 & i) != 0 && bArr2 != null && str5 != null) {
                        this.j = aVar.q();
                        this.i = aVar.h();
                        if ((i & 128) != 0) {
                            bArrF = aVar.i();
                        } else {
                            bArrF = aVar.r();
                        }
                    } else if ((524288 & i) != 0) {
                        this.j = aVar.j();
                        this.i = aVar.c();
                        if ((i & 128) != 0) {
                            bArrF = aVar.i();
                        } else {
                            bArrF = aVar.k();
                        }
                    } else {
                        this.j = aVar.m();
                        this.i = aVar.e();
                        if ((i & 128) != 0) {
                            bArrF = aVar.i();
                        } else {
                            bArrF = aVar.n();
                        }
                    }
                } catch (NTLMEngineException unused) {
                    this.j = new byte[0];
                    this.i = aVar.e();
                    if ((i & 128) != 0) {
                        bArrF = aVar.i();
                    } else {
                        bArrF = aVar.f();
                    }
                }
                if ((i & 16) != 0) {
                    if ((1073741824 & i) != 0) {
                        byte[] bArrS = aVar.s();
                        this.l = bArrS;
                        this.k = l.f(bArrS, bArrF);
                    } else {
                        this.k = bArrF;
                        this.l = bArrF;
                    }
                } else if (!this.m) {
                    this.k = null;
                    this.l = null;
                } else {
                    throw new NTLMEngineException("Cannot sign/seal: no exported session key");
                }
                Charset charsetD = l.D(i);
                this.g = strA != null ? strA.getBytes(charsetD) : null;
                this.f12678f = strZ != null ? strZ.toUpperCase(Locale.ROOT).getBytes(charsetD) : null;
                this.h = str3.getBytes(charsetD);
                return;
            }
            throw new NTLMEngineException("Random generator not available");
        }
    }

    static {
        SecureRandom secureRandom;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (Exception unused) {
            secureRandom = null;
        }
        f12647c = secureRandom;
        f12648d = F("NTLMSSP");
        F("session key to server-to-client signing key magic constant");
        F("session key to client-to-server signing key magic constant");
        F("session key to server-to-client sealing key magic constant");
        F("session key to client-to-server sealing key magic constant");
        f12649e = "tls-server-end-point:".getBytes(org.apache.http.b.f12437b);
        f12650f = new e().h();
    }

    l() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String A(String str) {
        return X(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] B(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[bArr3.length + 8 + 8 + 4 + bArr2.length + 4];
        System.arraycopy(new byte[]{1, 1, 0, 0}, 0, bArr4, 0, 4);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, 4, 4);
        System.arraycopy(bArr3, 0, bArr4, 8, bArr3.length);
        int length = bArr3.length + 8;
        System.arraycopy(bArr, 0, bArr4, length, 8);
        int i = length + 8;
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, i, 4);
        int i2 = i + 4;
        System.arraycopy(bArr2, 0, bArr4, i2, bArr2.length);
        System.arraycopy(new byte[]{0, 0, 0, 0}, 0, bArr4, i2 + bArr2.length, 4);
        return bArr4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Key C(byte[] bArr, int i) {
        byte[] bArr2 = new byte[7];
        System.arraycopy(bArr, i, bArr2, 0, 7);
        byte[] bArr3 = {bArr2[0], (byte) ((bArr2[0] << 7) | ((bArr2[1] & 255) >>> 1)), (byte) ((bArr2[1] << 6) | ((bArr2[2] & 255) >>> 2)), (byte) ((bArr2[2] << 5) | ((bArr2[3] & 255) >>> 3)), (byte) ((bArr2[3] << 4) | ((bArr2[4] & 255) >>> 4)), (byte) ((bArr2[4] << 3) | ((bArr2[5] & 255) >>> 5)), (byte) ((bArr2[5] << 2) | ((bArr2[6] & 255) >>> 6)), (byte) (bArr2[6] << 1)};
        S(bArr3);
        return new SecretKeySpec(bArr3, "DES");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Charset D(int i) throws NTLMEngineException {
        if ((i & 1) == 0) {
            return f12646b;
        }
        Charset charset = f12645a;
        if (charset != null) {
            return charset;
        }
        throw new NTLMEngineException("Unicode not supported");
    }

    static MessageDigest E() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("MD5 message digest doesn't seem to exist - fatal error: " + e2.getMessage(), e2);
        }
    }

    private static byte[] F(String str) {
        byte[] bytes = str.getBytes(org.apache.http.b.f12437b);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        return bArr;
    }

    static String G(String str, String str2) {
        return f12650f;
    }

    static String H(String str, String str2, String str3, String str4, byte[] bArr, int i, String str5, byte[] bArr2) throws NTLMEngineException {
        return new g(str4, str3, str, str2, bArr, i, str5, bArr2).h();
    }

    static byte[] I(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        b bVar = new b(bArr2);
        bVar.b(bArr);
        return bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] J(String str) throws NTLMEngineException {
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            Charset charset = org.apache.http.b.f12437b;
            byte[] bytes = upperCase.getBytes(charset);
            byte[] bArr = new byte[14];
            System.arraycopy(bytes, 0, bArr, 0, Math.min(bytes.length, 14));
            Key keyC = C(bArr, 0);
            Key keyC2 = C(bArr, 7);
            byte[] bytes2 = "KGS!@#$%".getBytes(charset);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, keyC);
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            cipher.init(1, keyC2);
            byte[] bArrDoFinal2 = cipher.doFinal(bytes2);
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArrDoFinal, 0, bArr2, 0, 8);
            System.arraycopy(bArrDoFinal2, 0, bArr2, 8, 8);
            return bArr2;
        } catch (Exception e2) {
            throw new NTLMEngineException(e2.getMessage(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] K(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        try {
            byte[] bArr3 = new byte[21];
            System.arraycopy(bArr, 0, bArr3, 0, 16);
            Key keyC = C(bArr3, 0);
            Key keyC2 = C(bArr3, 7);
            Key keyC3 = C(bArr3, 14);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, keyC);
            byte[] bArrDoFinal = cipher.doFinal(bArr2);
            cipher.init(1, keyC2);
            byte[] bArrDoFinal2 = cipher.doFinal(bArr2);
            cipher.init(1, keyC3);
            byte[] bArrDoFinal3 = cipher.doFinal(bArr2);
            byte[] bArr4 = new byte[24];
            System.arraycopy(bArrDoFinal, 0, bArr4, 0, 8);
            System.arraycopy(bArrDoFinal2, 0, bArr4, 8, 8);
            System.arraycopy(bArrDoFinal3, 0, bArr4, 16, 8);
            return bArr4;
        } catch (Exception e2) {
            throw new NTLMEngineException(e2.getMessage(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] L(String str, String str2, byte[] bArr) throws NTLMEngineException {
        Charset charset = f12645a;
        if (charset == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        b bVar = new b(bArr);
        Locale locale = Locale.ROOT;
        bVar.b(str2.toUpperCase(locale).getBytes(charset));
        if (str != null) {
            bVar.b(str.toUpperCase(locale).getBytes(charset));
        }
        return bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] M(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NTLMEngineException {
        b bVar = new b(bArr);
        bVar.b(bArr2);
        bVar.b(bArr3);
        byte[] bArrA = bVar.a();
        byte[] bArr4 = new byte[bArrA.length + bArr3.length];
        System.arraycopy(bArrA, 0, bArr4, 0, bArrA.length);
        System.arraycopy(bArr3, 0, bArr4, bArrA.length, bArr3.length);
        return bArr4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] N(Random random) throws NTLMEngineException {
        byte[] bArr = new byte[8];
        synchronized (random) {
            random.nextBytes(bArr);
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] O(Random random) throws NTLMEngineException {
        byte[] bArr = new byte[16];
        synchronized (random) {
            random.nextBytes(bArr);
        }
        return bArr;
    }

    static byte[] P(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NTLMEngineException {
        try {
            MessageDigest messageDigestE = E();
            messageDigestE.update(bArr2);
            messageDigestE.update(bArr3);
            byte[] bArrDigest = messageDigestE.digest();
            byte[] bArr4 = new byte[8];
            System.arraycopy(bArrDigest, 0, bArr4, 0, 8);
            return K(bArr, bArr4);
        } catch (Exception e2) {
            if (e2 instanceof NTLMEngineException) {
                throw ((NTLMEngineException) e2);
            }
            throw new NTLMEngineException(e2.getMessage(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] Q(String str) throws NTLMEngineException {
        Charset charset = f12645a;
        if (charset == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        byte[] bytes = str.getBytes(charset);
        c cVar = new c();
        cVar.f(bytes);
        return cVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] R(String str, String str2, byte[] bArr) throws NTLMEngineException {
        Charset charset = f12645a;
        if (charset == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        b bVar = new b(bArr);
        bVar.b(str2.toUpperCase(Locale.ROOT).getBytes(charset));
        if (str != null) {
            bVar.b(str.getBytes(charset));
        }
        return bVar.a();
    }

    private static void S(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            if ((((b2 >>> 1) ^ ((((((b2 >>> 7) ^ (b2 >>> 6)) ^ (b2 >>> 5)) ^ (b2 >>> 4)) ^ (b2 >>> 3)) ^ (b2 >>> 2))) & 1) == 0) {
                bArr[i] = (byte) (bArr[i] | 1);
            } else {
                bArr[i] = (byte) (bArr[i] & (-2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] T(byte[] bArr, int i) throws NTLMEngineException {
        int iV = V(bArr, i);
        int iU = U(bArr, i + 4);
        if (bArr.length < iU + iV) {
            return new byte[iV];
        }
        byte[] bArr2 = new byte[iV];
        System.arraycopy(bArr, iU, bArr2, 0, iV);
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int U(byte[] bArr, int i) throws NTLMEngineException {
        if (bArr.length < i + 4) {
            return 0;
        }
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static int V(byte[] bArr, int i) throws NTLMEngineException {
        if (bArr.length < i + 2) {
            return 0;
        }
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    static int W(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    private static String X(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(46);
        return iIndexOf != -1 ? str.substring(0, iIndexOf) : str;
    }

    static void Y(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >> 8) & 255);
        bArr[i2 + 2] = (byte) ((i >> 16) & 255);
        bArr[i2 + 3] = (byte) ((i >> 24) & 255);
    }

    static void Z(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i >> 8) & 255);
    }

    static int c(int i, int i2, int i3) {
        return ((i ^ (-1)) & i3) | (i2 & i);
    }

    static int d(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    static int e(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    static byte[] f(byte[] bArr, byte[] bArr2) throws NTLMEngineException {
        try {
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, new SecretKeySpec(bArr2, "RC4"));
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            throw new NTLMEngineException(e2.getMessage(), e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String z(String str) {
        return X(str);
    }

    @Override // org.apache.http.impl.auth.k
    public String a(String str, String str2, String str3, String str4, String str5) throws NTLMEngineException {
        f fVar = new f(str5);
        return H(str, str2, str4, str3, fVar.m(), fVar.n(), fVar.o(), fVar.p());
    }

    @Override // org.apache.http.impl.auth.k
    public String b(String str, String str2) throws NTLMEngineException {
        return G(str2, str);
    }

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected byte[] f12666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f12667b;

        d() {
            this.f12666a = null;
            this.f12667b = 0;
        }

        protected void a(byte b2) {
            byte[] bArr = this.f12666a;
            int i = this.f12667b;
            bArr[i] = b2;
            this.f12667b = i + 1;
        }

        protected void b(byte[] bArr) {
            if (bArr == null) {
                return;
            }
            for (byte b2 : bArr) {
                byte[] bArr2 = this.f12666a;
                int i = this.f12667b;
                bArr2[i] = b2;
                this.f12667b = i + 1;
            }
        }

        protected void c(int i) {
            a((byte) (i & 255));
            a((byte) ((i >> 8) & 255));
            a((byte) ((i >> 16) & 255));
            a((byte) ((i >> 24) & 255));
        }

        protected void d(int i) {
            a((byte) (i & 255));
            a((byte) ((i >> 8) & 255));
        }

        protected void e() {
            throw new RuntimeException("Message builder not implemented for " + getClass().getName());
        }

        public byte[] f() {
            if (this.f12666a == null) {
                e();
            }
            byte[] bArr = this.f12666a;
            int length = bArr.length;
            int i = this.f12667b;
            if (length > i) {
                byte[] bArr2 = new byte[i];
                System.arraycopy(bArr, 0, bArr2, 0, i);
                this.f12666a = bArr2;
            }
            return this.f12666a;
        }

        protected int g() {
            return this.f12667b;
        }

        public String h() {
            return new String(org.apache.commons.codec.b.a.n(f()), org.apache.http.b.f12437b);
        }

        protected void i(int i, int i2) {
            this.f12666a = new byte[i];
            this.f12667b = 0;
            b(l.f12648d);
            c(i2);
        }

        protected void j(byte[] bArr, int i) throws NTLMEngineException {
            byte[] bArr2 = this.f12666a;
            if (bArr2.length < bArr.length + i) {
                throw new NTLMEngineException("NTLM: Message too short");
            }
            System.arraycopy(bArr2, i, bArr, 0, bArr.length);
        }

        protected byte[] k(int i) throws NTLMEngineException {
            return l.T(this.f12666a, i);
        }

        protected int l(int i) throws NTLMEngineException {
            return l.U(this.f12666a, i);
        }

        d(byte[] bArr, int i) throws NTLMEngineException {
            this.f12666a = null;
            this.f12667b = 0;
            this.f12666a = bArr;
            if (bArr.length >= l.f12648d.length) {
                for (int i2 = 0; i2 < l.f12648d.length; i2++) {
                    if (this.f12666a[i2] != l.f12648d[i2]) {
                        throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
                    }
                }
                int iL = l(l.f12648d.length);
                if (iL == i) {
                    this.f12667b = this.f12666a.length;
                    return;
                }
                throw new NTLMEngineException("NTLM type " + Integer.toString(i) + " message expected - instead got type " + Integer.toString(iL));
            }
            throw new NTLMEngineException("NTLM message decoding error - packet too short");
        }
    }

    /* JADX INFO: compiled from: NTLMEngineImpl.java */
    protected static class a {
        protected byte[] A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Random f12651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final long f12652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final String f12653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final String f12654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final String f12655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final byte[] f12656f;
        protected final byte[] g;
        protected byte[] h;
        protected byte[] i;
        protected byte[] j;
        protected byte[] k;
        protected byte[] l;
        protected byte[] m;
        protected byte[] n;
        protected byte[] o;
        protected byte[] p;
        protected byte[] q;
        protected byte[] r;
        protected byte[] s;
        protected byte[] t;
        protected byte[] u;
        protected byte[] v;
        protected byte[] w;
        protected byte[] x;
        protected byte[] y;
        protected byte[] z;

        public a(Random random, long j, String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6) {
            this.l = null;
            this.m = null;
            this.n = null;
            this.o = null;
            this.p = null;
            this.q = null;
            this.r = null;
            this.s = null;
            this.t = null;
            this.u = null;
            this.v = null;
            this.w = null;
            this.x = null;
            this.y = null;
            this.z = null;
            this.A = null;
            this.f12651a = random;
            this.f12652b = j;
            this.f12653c = str;
            this.f12654d = str2;
            this.f12655e = str3;
            this.f12656f = bArr;
            this.g = bArr2;
            this.h = bArr3;
            this.i = bArr4;
            this.j = bArr5;
            this.k = bArr6;
        }

        public byte[] a() throws NTLMEngineException {
            if (this.h == null) {
                this.h = l.N(this.f12651a);
            }
            return this.h;
        }

        public byte[] b() throws NTLMEngineException {
            if (this.i == null) {
                this.i = l.N(this.f12651a);
            }
            return this.i;
        }

        public byte[] c() throws NTLMEngineException {
            if (this.v == null) {
                byte[] bArrA = a();
                byte[] bArr = new byte[24];
                this.v = bArr;
                System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
                byte[] bArr2 = this.v;
                Arrays.fill(bArr2, bArrA.length, bArr2.length, (byte) 0);
            }
            return this.v;
        }

        public byte[] d() throws NTLMEngineException {
            if (this.l == null) {
                this.l = l.J(this.f12655e);
            }
            return this.l;
        }

        public byte[] e() throws NTLMEngineException {
            if (this.m == null) {
                this.m = l.K(d(), this.f12656f);
            }
            return this.m;
        }

        public byte[] f() throws NTLMEngineException {
            if (this.w == null) {
                this.w = new byte[16];
                System.arraycopy(d(), 0, this.w, 0, 8);
                Arrays.fill(this.w, 8, 16, (byte) 0);
            }
            return this.w;
        }

        public byte[] g() throws NTLMEngineException {
            if (this.q == null) {
                this.q = l.L(this.f12653c, this.f12654d, l());
            }
            return this.q;
        }

        public byte[] h() throws NTLMEngineException {
            if (this.r == null) {
                this.r = l.M(g(), this.f12656f, a());
            }
            return this.r;
        }

        public byte[] i() throws NTLMEngineException {
            if (this.A == null) {
                try {
                    byte[] bArr = new byte[14];
                    System.arraycopy(d(), 0, bArr, 0, 8);
                    Arrays.fill(bArr, 8, 14, (byte) -67);
                    Key keyC = l.C(bArr, 0);
                    Key keyC2 = l.C(bArr, 7);
                    byte[] bArr2 = new byte[8];
                    System.arraycopy(e(), 0, bArr2, 0, 8);
                    Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, keyC);
                    byte[] bArrDoFinal = cipher.doFinal(bArr2);
                    Cipher cipher2 = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher2.init(1, keyC2);
                    byte[] bArrDoFinal2 = cipher2.doFinal(bArr2);
                    byte[] bArr3 = new byte[16];
                    this.A = bArr3;
                    System.arraycopy(bArrDoFinal, 0, bArr3, 0, bArrDoFinal.length);
                    System.arraycopy(bArrDoFinal2, 0, this.A, bArrDoFinal.length, bArrDoFinal2.length);
                } catch (Exception e2) {
                    throw new NTLMEngineException(e2.getMessage(), e2);
                }
            }
            return this.A;
        }

        public byte[] j() throws NTLMEngineException {
            if (this.u == null) {
                this.u = l.P(l(), this.f12656f, a());
            }
            return this.u;
        }

        public byte[] k() throws NTLMEngineException {
            if (this.z == null) {
                byte[] bArrC = c();
                byte[] bArr = this.f12656f;
                byte[] bArr2 = new byte[bArr.length + bArrC.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(bArrC, 0, bArr2, this.f12656f.length, bArrC.length);
                this.z = l.I(bArr2, n());
            }
            return this.z;
        }

        public byte[] l() throws NTLMEngineException {
            if (this.n == null) {
                this.n = l.Q(this.f12655e);
            }
            return this.n;
        }

        public byte[] m() throws NTLMEngineException {
            if (this.o == null) {
                this.o = l.K(l(), this.f12656f);
            }
            return this.o;
        }

        public byte[] n() throws NTLMEngineException {
            if (this.x == null) {
                c cVar = new c();
                cVar.f(l());
                this.x = cVar.a();
            }
            return this.x;
        }

        public byte[] o() throws NTLMEngineException {
            if (this.s == null) {
                this.s = l.B(b(), this.g, t());
            }
            return this.s;
        }

        public byte[] p() throws NTLMEngineException {
            if (this.p == null) {
                this.p = l.R(this.f12653c, this.f12654d, l());
            }
            return this.p;
        }

        public byte[] q() throws NTLMEngineException {
            if (this.t == null) {
                this.t = l.M(p(), this.f12656f, o());
            }
            return this.t;
        }

        public byte[] r() throws NTLMEngineException {
            if (this.y == null) {
                byte[] bArrP = p();
                byte[] bArr = new byte[16];
                System.arraycopy(q(), 0, bArr, 0, 16);
                this.y = l.I(bArr, bArrP);
            }
            return this.y;
        }

        public byte[] s() throws NTLMEngineException {
            if (this.j == null) {
                this.j = l.O(this.f12651a);
            }
            return this.j;
        }

        public byte[] t() {
            if (this.k == null) {
                long j = (this.f12652b + 11644473600000L) * 10000;
                this.k = new byte[8];
                for (int i = 0; i < 8; i++) {
                    this.k[i] = (byte) j;
                    j >>>= 8;
                }
            }
            return this.k;
        }

        public a(Random random, long j, String str, String str2, String str3, byte[] bArr, String str4, byte[] bArr2) {
            this(random, j, str, str2, str3, bArr, str4, bArr2, null, null, null, null);
        }
    }
}
