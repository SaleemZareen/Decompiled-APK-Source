package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.io.k;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* JADX INFO: compiled from: ByteSourceJsonBootstrapper.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.fasterxml.jackson.core.io.c f4276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f4277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f4278c;
    private int h;
    private boolean g = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4279d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4280e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4281f = true;

    public a(com.fasterxml.jackson.core.io.c cVar, InputStream inputStream) {
        this.f4276a = cVar;
        this.f4277b = inputStream;
        this.f4278c = cVar.e();
    }

    private boolean a(int i) {
        if ((65280 & i) == 0) {
            this.g = true;
        } else {
            if ((i & 255) != 0) {
                return false;
            }
            this.g = false;
        }
        this.h = 2;
        return true;
    }

    private boolean b(int i) throws IOException {
        if ((i >> 8) == 0) {
            this.g = true;
        } else {
            if ((16777215 & i) != 0) {
                if (((-16711681) & i) == 0) {
                    h("3412");
                    throw null;
                }
                if ((i & (-65281)) != 0) {
                    return false;
                }
                h("2143");
                throw null;
            }
            this.g = false;
        }
        this.h = 4;
        return true;
    }

    private boolean g(int i) throws IOException {
        if (i == -16842752) {
            h("3412");
            throw null;
        }
        if (i == -131072) {
            this.f4279d += 4;
            this.h = 4;
            this.g = false;
            return true;
        }
        if (i == 65279) {
            this.g = true;
            this.f4279d += 4;
            this.h = 4;
            return true;
        }
        if (i == 65534) {
            h("2143");
            throw null;
        }
        int i2 = i >>> 16;
        if (i2 == 65279) {
            this.f4279d += 2;
            this.h = 2;
            this.g = true;
            return true;
        }
        if (i2 == 65534) {
            this.f4279d += 2;
            this.h = 2;
            this.g = false;
            return true;
        }
        if ((i >>> 8) != 15711167) {
            return false;
        }
        this.f4279d += 3;
        this.h = 1;
        this.g = true;
        return true;
    }

    private void h(String str) throws IOException {
        throw new CharConversionException("Unsupported UCS-4 endianness (" + str + ") detected");
    }

    public com.fasterxml.jackson.core.e c(int i, com.fasterxml.jackson.core.h hVar, com.fasterxml.jackson.core.n.a aVar, com.fasterxml.jackson.core.n.b bVar, int i2) throws IOException {
        if (e() != com.fasterxml.jackson.core.a.UTF8 || !com.fasterxml.jackson.core.b.a.CANONICALIZE_FIELD_NAMES.h(i2)) {
            return new f(this.f4276a, i, d(), hVar, bVar.q(i2));
        }
        return new h(this.f4276a, i, this.f4277b, hVar, aVar.G(i2), this.f4278c, this.f4279d, this.f4280e, this.f4281f);
    }

    public Reader d() throws IOException {
        com.fasterxml.jackson.core.a aVarJ = this.f4276a.j();
        int iA = aVarJ.a();
        if (iA != 8 && iA != 16) {
            if (iA != 32) {
                throw new RuntimeException("Internal error");
            }
            com.fasterxml.jackson.core.io.c cVar = this.f4276a;
            return new k(cVar, this.f4277b, this.f4278c, this.f4279d, this.f4280e, cVar.j().h());
        }
        InputStream fVar = this.f4277b;
        if (fVar == null) {
            fVar = new ByteArrayInputStream(this.f4278c, this.f4279d, this.f4280e);
        } else if (this.f4279d < this.f4280e) {
            fVar = new com.fasterxml.jackson.core.io.f(this.f4276a, fVar, this.f4278c, this.f4279d, this.f4280e);
        }
        return new InputStreamReader(fVar, aVarJ.g());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    public com.fasterxml.jackson.core.a e() throws IOException {
        int i;
        com.fasterxml.jackson.core.a aVar;
        boolean z = false;
        if (f(4)) {
            byte[] bArr = this.f4278c;
            int i2 = this.f4279d;
            int i3 = (bArr[i2 + 3] & 255) | (bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2 + 2] & 255) << 8);
            if (g(i3) || b(i3) || a(i3 >>> 16)) {
                z = true;
            }
        } else if (f(2)) {
            byte[] bArr2 = this.f4278c;
            int i4 = this.f4279d;
            if (a((bArr2[i4 + 1] & 255) | ((bArr2[i4] & 255) << 8))) {
                z = true;
            }
        }
        if (!z || (i = this.h) == 1) {
            aVar = com.fasterxml.jackson.core.a.UTF8;
        } else if (i == 2) {
            aVar = this.g ? com.fasterxml.jackson.core.a.UTF16_BE : com.fasterxml.jackson.core.a.UTF16_LE;
        } else {
            if (i != 4) {
                throw new RuntimeException("Internal error");
            }
            aVar = this.g ? com.fasterxml.jackson.core.a.UTF32_BE : com.fasterxml.jackson.core.a.UTF32_LE;
        }
        this.f4276a.r(aVar);
        return aVar;
    }

    protected boolean f(int i) throws IOException {
        int i2;
        int i3 = this.f4280e - this.f4279d;
        while (i3 < i) {
            InputStream inputStream = this.f4277b;
            if (inputStream == null) {
                i2 = -1;
            } else {
                byte[] bArr = this.f4278c;
                int i4 = this.f4280e;
                i2 = inputStream.read(bArr, i4, bArr.length - i4);
            }
            if (i2 < 1) {
                return false;
            }
            this.f4280e += i2;
            i3 += i2;
        }
        return true;
    }
}
