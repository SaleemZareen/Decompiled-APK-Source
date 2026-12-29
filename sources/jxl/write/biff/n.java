package jxl.write.biff;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: CompoundFile.java */
/* JADX INFO: loaded from: classes2.dex */
final class n extends jxl.biff.c {
    private static jxl.common.b z = jxl.common.b.a(n.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OutputStream f12098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z f12099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12101f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private ArrayList v;
    private HashMap w;
    private int x;
    private byte[] y;

    /* JADX INFO: compiled from: CompoundFile.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        jxl.biff.c.a f12102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        byte[] f12103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12104c;
    }

    public n(z zVar, int i, OutputStream outputStream, jxl.read.biff.b bVar) throws IOException, CopyAdditionalPropertySetsException {
        this.f12100e = i;
        this.f12099d = zVar;
        d(bVar);
        this.u = 1;
        ArrayList arrayList = this.v;
        this.t = (arrayList != null ? arrayList.size() : 0) + 4;
        if (this.v != null) {
            this.h = b(this.s * 4);
            this.i = b(this.s * 64);
            this.u += b(this.v.size() * 128);
        }
        int iB = b(i);
        if (i < 4096) {
            this.f12101f = RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT;
        } else {
            this.f12101f = iB * 512;
        }
        this.f12098c = outputStream;
        int i2 = this.f12101f / 512;
        this.l = i2;
        this.g = 1;
        int i3 = i2 + 8 + 8 + this.r + this.i + this.h + this.u;
        double d2 = i3 + 1;
        Double.isNaN(d2);
        int iCeil = (int) Math.ceil(d2 / 128.0d);
        this.g = iCeil;
        double d3 = iCeil + i3;
        Double.isNaN(d3);
        int iCeil2 = (int) Math.ceil(d3 / 128.0d);
        this.g = iCeil2;
        int i4 = i3 + iCeil2;
        if (iCeil2 > 108) {
            this.k = 0;
            double d4 = (iCeil2 - 109) + 1;
            Double.isNaN(d4);
            int iCeil3 = (int) Math.ceil(d4 / 127.0d);
            this.j = iCeil3;
            double d5 = iCeil3 + i3 + this.g;
            Double.isNaN(d5);
            int iCeil4 = (int) Math.ceil(d5 / 128.0d);
            this.g = iCeil4;
            i4 = i3 + this.j + iCeil4;
        } else {
            this.k = -2;
            this.j = 0;
        }
        int i5 = this.j;
        this.n = i5;
        this.q = -2;
        if (this.v != null && this.i != 0) {
            this.q = this.l + i5 + this.r + 16;
        }
        this.p = -2;
        int i6 = this.q;
        if (i6 != -2) {
            this.p = i6 + this.i;
        }
        int i7 = this.p;
        if (i7 != -2) {
            this.o = i7 + this.h;
        } else {
            this.o = i5 + this.l + this.r + 16;
        }
        int i8 = this.o + this.g;
        this.m = i8;
        if (i4 != i8 + this.u) {
            z.e("Root start block and total blocks are inconsistent  generated file may be corrupt");
            z.e("RootStartBlock " + this.m + " totalBlocks " + i4);
        }
    }

    private void a() throws IOException {
        if (this.x >= 512) {
            this.f12098c.write(this.y);
            this.y = new byte[512];
            this.x = 0;
        }
    }

    private int b(int i) {
        int i2 = i / 512;
        return i % 512 > 0 ? i2 + 1 : i2;
    }

    private int c(int i) {
        int i2 = i / 64;
        return i % 64 > 0 ? i2 + 1 : i2;
    }

    private void d(jxl.read.biff.b bVar) throws IOException, CopyAdditionalPropertySetsException {
        if (bVar == null) {
            return;
        }
        this.v = new ArrayList();
        this.w = new HashMap();
        bVar.a();
        throw null;
    }

    private void f() throws IOException {
        ArrayList arrayList = this.v;
        if (arrayList == null) {
            return;
        }
        int i = this.n + this.l + 16;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr = ((a) it.next()).f12103b;
            if (bArr.length > 4096) {
                int iB = b(bArr.length);
                i(i, iB);
                i += iB;
            }
        }
    }

    private void g() throws IOException {
        ArrayList arrayList = this.v;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr = ((a) it.next()).f12103b;
            if (bArr.length > 4096) {
                int iB = b(bArr.length) * 512;
                this.f12098c.write(bArr, 0, bArr.length);
                int length = iB - bArr.length;
                this.f12098c.write(new byte[length], 0, length);
            }
        }
    }

    private void h() throws IOException {
        this.y = new byte[512];
        this.x = 0;
        for (int i = 0; i < this.j; i++) {
            jxl.biff.d0.a(-3, this.y, this.x);
            this.x += 4;
            a();
        }
        i(this.n, this.l);
        int i2 = this.n + this.l + this.r;
        int i3 = i2;
        while (i3 < i2 + 7) {
            i3++;
            jxl.biff.d0.a(i3, this.y, this.x);
            this.x += 4;
            a();
        }
        jxl.biff.d0.a(-2, this.y, this.x);
        this.x += 4;
        a();
        int i4 = i2 + 8;
        while (i4 < i2 + 15) {
            i4++;
            jxl.biff.d0.a(i4, this.y, this.x);
            this.x += 4;
            a();
        }
        jxl.biff.d0.a(-2, this.y, this.x);
        this.x += 4;
        a();
        f();
        int i5 = this.q;
        if (i5 != -2) {
            i(i5, this.i);
            i(this.p, this.h);
        }
        for (int i6 = 0; i6 < this.g; i6++) {
            jxl.biff.d0.a(-3, this.y, this.x);
            this.x += 4;
            a();
        }
        i(this.m, this.u);
        int i7 = this.x;
        if (i7 != 0) {
            while (i7 < 512) {
                this.y[i7] = -1;
                i7++;
            }
            this.f12098c.write(this.y);
        }
    }

    private void i(int i, int i2) throws IOException {
        int i3 = i2 - 1;
        int i4 = i + 1;
        while (i3 > 0) {
            int iMin = Math.min(i3, (512 - this.x) / 4);
            for (int i5 = 0; i5 < iMin; i5++) {
                jxl.biff.d0.a(i4, this.y, this.x);
                this.x += 4;
                i4++;
            }
            i3 -= iMin;
            a();
        }
        jxl.biff.d0.a(-2, this.y, this.x);
        this.x += 4;
        a();
    }

    private void j() throws IOException {
        this.f12098c.write(new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT]);
    }

    private void k() throws IOException {
        this.f12099d.u(this.f12098c);
        this.f12098c.write(new byte[this.f12101f - this.f12100e]);
    }

    private void l() throws IOException {
        int i;
        byte[] bArr = new byte[512];
        int i2 = this.j * 512;
        byte[] bArr2 = new byte[i2];
        byte[] bArr3 = jxl.biff.c.f11638a;
        System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
        bArr[24] = 62;
        bArr[26] = 3;
        bArr[28] = -2;
        bArr[29] = -1;
        bArr[30] = 9;
        bArr[32] = 6;
        bArr[57] = 16;
        jxl.biff.d0.a(this.g, bArr, 44);
        jxl.biff.d0.a(this.p, bArr, 60);
        jxl.biff.d0.a(this.h, bArr, 64);
        jxl.biff.d0.a(this.k, bArr, 68);
        jxl.biff.d0.a(this.j, bArr, 72);
        jxl.biff.d0.a(this.m, bArr, 48);
        int iMin = Math.min(this.g, R.styleable.AppCompatTheme_textColorSearchUrl);
        int i3 = 76;
        int i4 = 0;
        for (int i5 = 0; i5 < iMin; i5++) {
            jxl.biff.d0.a(this.o + i5, bArr, i3);
            i3 += 4;
            i4++;
        }
        while (i3 < 512) {
            bArr[i3] = -1;
            i3++;
        }
        this.f12098c.write(bArr);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.j;
            if (i6 >= i) {
                break;
            }
            int iMin2 = Math.min(this.g - i4, 127);
            for (int i8 = 0; i8 < iMin2; i8++) {
                jxl.biff.d0.a(this.o + i4 + i8, bArr2, i7);
                i7 += 4;
            }
            i4 += iMin2;
            jxl.biff.d0.a(i4 == this.g ? -2 : i6 + 1, bArr2, i7);
            i7 += 4;
            i6++;
        }
        if (i > 0) {
            while (i7 < i2) {
                bArr2[i7] = -1;
                i7++;
            }
            this.f12098c.write(bArr2);
        }
    }

    private void m() throws IOException {
        int[] iArr;
        int iB;
        int i;
        int i2;
        a aVar;
        String[] strArr;
        int i3 = 512;
        byte[] bArr = new byte[this.u * 512];
        int i4 = 1;
        if (this.v != null) {
            iArr = new int[this.t];
            int i5 = 0;
            while (true) {
                strArr = jxl.biff.c.f11639b;
                if (i5 >= strArr.length) {
                    break;
                }
                a aVar2 = (a) this.w.get(strArr[i5]);
                if (aVar2 != null) {
                    iArr[aVar2.f12104c] = i5;
                } else {
                    z.e("Standard property set " + strArr[i5] + " not present in source file");
                }
                i5++;
            }
            int length = strArr.length;
            Iterator it = this.v.iterator();
            while (it.hasNext()) {
                iArr[((a) it.next()).f12104c] = length;
                length++;
            }
        } else {
            iArr = null;
        }
        if (this.v != null) {
            iB = (b(this.f12101f) * 512) + 0 + (b(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT) * 512) + (b(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT) * 512);
            Iterator it2 = this.v.iterator();
            while (it2.hasNext()) {
                jxl.biff.c.a aVar3 = ((a) it2.next()).f12102a;
                if (aVar3.f11641b != 1) {
                    int i6 = aVar3.f11643d;
                    iB += i6 >= 4096 ? b(i6) * 512 : c(i6) * 64;
                }
            }
        } else {
            iB = 0;
        }
        jxl.biff.c.a aVar4 = new jxl.biff.c.a(this, "Root Entry");
        aVar4.g(5);
        aVar4.f(this.q);
        aVar4.e(iB);
        aVar4.d(-1);
        aVar4.c(-1);
        aVar4.b(0);
        aVar4.a(this.v != null ? iArr[((a) this.w.get("Root Entry")).f12102a.g] : 1);
        System.arraycopy(aVar4.h, 0, bArr, 0, 128);
        jxl.biff.c.a aVar5 = new jxl.biff.c.a(this, "Workbook");
        aVar5.g(2);
        aVar5.f(this.n);
        aVar5.e(this.f12101f);
        int i7 = 3;
        if (this.v != null) {
            jxl.biff.c.a aVar6 = ((a) this.w.get("Workbook")).f12102a;
            int i8 = aVar6.f11644e;
            i2 = i8 != -1 ? iArr[i8] : -1;
            int i9 = aVar6.f11645f;
            i = i9 != -1 ? iArr[i9] : -1;
        } else {
            i = -1;
            i2 = 3;
        }
        aVar5.d(i2);
        aVar5.c(i);
        aVar5.a(-1);
        System.arraycopy(aVar5.h, 0, bArr, 128, 128);
        jxl.biff.c.a aVar7 = new jxl.biff.c.a(this, "\u0005SummaryInformation");
        aVar7.g(2);
        aVar7.f(this.n + this.l);
        aVar7.e(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT);
        if (this.v != null && (aVar = (a) this.w.get("\u0005SummaryInformation")) != null) {
            jxl.biff.c.a aVar8 = aVar.f12102a;
            int i10 = aVar8.f11644e;
            int i11 = i10 != -1 ? iArr[i10] : -1;
            int i12 = aVar8.f11645f;
            i7 = i12 != -1 ? iArr[i12] : -1;
            i4 = i11;
        }
        aVar7.d(i4);
        aVar7.c(i7);
        aVar7.a(-1);
        System.arraycopy(aVar7.h, 0, bArr, 256, 128);
        jxl.biff.c.a aVar9 = new jxl.biff.c.a(this, "\u0005DocumentSummaryInformation");
        aVar9.g(2);
        aVar9.f(this.n + this.l + 8);
        aVar9.e(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT);
        aVar9.d(-1);
        aVar9.c(-1);
        aVar9.a(-1);
        System.arraycopy(aVar9.h, 0, bArr, 384, 128);
        ArrayList<a> arrayList = this.v;
        if (arrayList == null) {
            this.f12098c.write(bArr);
            return;
        }
        int iB2 = this.n + this.l + 16;
        int iC = 0;
        for (a aVar10 : arrayList) {
            int i13 = aVar10.f12103b.length > 4096 ? iB2 : iC;
            jxl.biff.c.a aVar11 = new jxl.biff.c.a(this, aVar10.f12102a.f11640a);
            aVar11.g(aVar10.f12102a.f11641b);
            aVar11.f(i13);
            aVar11.e(aVar10.f12102a.f11643d);
            jxl.biff.c.a aVar12 = aVar10.f12102a;
            int i14 = aVar12.f11644e;
            int i15 = i14 != -1 ? iArr[i14] : -1;
            int i16 = aVar12.f11645f;
            int i17 = i16 != -1 ? iArr[i16] : -1;
            int i18 = aVar12.g;
            int i19 = i18 != -1 ? iArr[i18] : -1;
            aVar11.d(i15);
            aVar11.c(i17);
            aVar11.a(i19);
            System.arraycopy(aVar11.h, 0, bArr, i3, 128);
            i3 += 128;
            byte[] bArr2 = aVar10.f12103b;
            if (bArr2.length > 4096) {
                iB2 += b(bArr2.length);
            } else {
                iC += c(bArr2.length);
            }
        }
        this.f12098c.write(bArr);
    }

    private void n() throws IOException {
        ArrayList<a> arrayList = this.v;
        if (arrayList == null) {
            return;
        }
        byte[] bArr = new byte[this.i * 512];
        int i = 0;
        for (a aVar : arrayList) {
            byte[] bArr2 = aVar.f12103b;
            if (bArr2.length <= 4096) {
                int iC = c(bArr2.length) * 64;
                byte[] bArr3 = aVar.f12103b;
                System.arraycopy(bArr3, 0, bArr, i, bArr3.length);
                i += iC;
            }
        }
        this.f12098c.write(bArr);
    }

    private void o() throws IOException {
        if (this.p == -2) {
            return;
        }
        byte[] bArr = new byte[this.h * 512];
        Iterator it = this.v.iterator();
        int i = 0;
        int i2 = 1;
        while (it.hasNext()) {
            byte[] bArr2 = ((a) it.next()).f12103b;
            if (bArr2.length <= 4096 && bArr2.length != 0) {
                int iC = c(bArr2.length);
                for (int i3 = 0; i3 < iC - 1; i3++) {
                    jxl.biff.d0.a(i2, bArr, i);
                    i += 4;
                    i2++;
                }
                jxl.biff.d0.a(-2, bArr, i);
                i += 4;
                i2++;
            }
        }
        this.f12098c.write(bArr);
    }

    private void p() throws IOException {
        this.f12098c.write(new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT]);
    }

    public void e() throws IOException {
        l();
        k();
        j();
        p();
        g();
        n();
        o();
        h();
        m();
    }
}
