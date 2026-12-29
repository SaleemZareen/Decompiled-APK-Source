package okhttp3.internal.http2;

import androidx.recyclerview.widget.RecyclerView;
import f.t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Hpack.java */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final okhttp3.internal.http2.b[] f12326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Map<f.f, Integer> f12327b;

    /* JADX INFO: compiled from: Hpack.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<okhttp3.internal.http2.b> f12328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f.e f12329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        okhttp3.internal.http2.b[] f12332e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12333f;
        int g;
        int h;

        a(int i, t tVar) {
            this(i, i, tVar);
        }

        private void a() {
            int i = this.f12331d;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    d(i2 - i);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f12332e, (Object) null);
            this.f12333f = this.f12332e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private int c(int i) {
            return this.f12333f + 1 + i;
        }

        private int d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f12332e.length;
                while (true) {
                    length--;
                    i2 = this.f12333f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.b[] bVarArr = this.f12332e;
                    i -= bVarArr[length].f12325c;
                    this.h -= bVarArr[length].f12325c;
                    this.g--;
                    i3++;
                }
                okhttp3.internal.http2.b[] bVarArr2 = this.f12332e;
                System.arraycopy(bVarArr2, i2 + 1, bVarArr2, i2 + 1 + i3, this.g);
                this.f12333f += i3;
            }
            return i3;
        }

        private f.f f(int i) throws IOException {
            if (h(i)) {
                return c.f12326a[i].f12323a;
            }
            int iC = c(i - c.f12326a.length);
            if (iC >= 0) {
                okhttp3.internal.http2.b[] bVarArr = this.f12332e;
                if (iC < bVarArr.length) {
                    return bVarArr[iC].f12323a;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void g(int i, okhttp3.internal.http2.b bVar) {
            this.f12328a.add(bVar);
            int i2 = bVar.f12325c;
            if (i != -1) {
                i2 -= this.f12332e[c(i)].f12325c;
            }
            int i3 = this.f12331d;
            if (i2 > i3) {
                b();
                return;
            }
            int iD = d((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                okhttp3.internal.http2.b[] bVarArr = this.f12332e;
                if (i4 > bVarArr.length) {
                    okhttp3.internal.http2.b[] bVarArr2 = new okhttp3.internal.http2.b[bVarArr.length * 2];
                    System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                    this.f12333f = this.f12332e.length - 1;
                    this.f12332e = bVarArr2;
                }
                int i5 = this.f12333f;
                this.f12333f = i5 - 1;
                this.f12332e[i5] = bVar;
                this.g++;
            } else {
                this.f12332e[i + c(i) + iD] = bVar;
            }
            this.h += i2;
        }

        private boolean h(int i) {
            return i >= 0 && i <= c.f12326a.length - 1;
        }

        private int i() throws IOException {
            return this.f12329b.readByte() & 255;
        }

        private void l(int i) throws IOException {
            if (h(i)) {
                this.f12328a.add(c.f12326a[i]);
                return;
            }
            int iC = c(i - c.f12326a.length);
            if (iC >= 0) {
                okhttp3.internal.http2.b[] bVarArr = this.f12332e;
                if (iC < bVarArr.length) {
                    this.f12328a.add(bVarArr[iC]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void n(int i) throws IOException {
            g(-1, new okhttp3.internal.http2.b(f(i), j()));
        }

        private void o() throws IOException {
            f.f fVarJ = j();
            c.a(fVarJ);
            g(-1, new okhttp3.internal.http2.b(fVarJ, j()));
        }

        private void p(int i) throws IOException {
            this.f12328a.add(new okhttp3.internal.http2.b(f(i), j()));
        }

        private void q() throws IOException {
            f.f fVarJ = j();
            c.a(fVarJ);
            this.f12328a.add(new okhttp3.internal.http2.b(fVarJ, j()));
        }

        public List<okhttp3.internal.http2.b> e() {
            ArrayList arrayList = new ArrayList(this.f12328a);
            this.f12328a.clear();
            return arrayList;
        }

        f.f j() throws IOException {
            int i = i();
            boolean z = (i & 128) == 128;
            int iM = m(i, 127);
            return z ? f.f.H(j.f().c(this.f12329b.B0(iM))) : this.f12329b.L(iM);
        }

        void k() throws IOException {
            while (!this.f12329b.x0()) {
                int i = this.f12329b.readByte() & 255;
                if (i == 128) {
                    throw new IOException("index == 0");
                }
                if ((i & 128) == 128) {
                    l(m(i, 127) - 1);
                } else if (i == 64) {
                    o();
                } else if ((i & 64) == 64) {
                    n(m(i, 63) - 1);
                } else if ((i & 32) == 32) {
                    int iM = m(i, 31);
                    this.f12331d = iM;
                    if (iM < 0 || iM > this.f12330c) {
                        throw new IOException("Invalid dynamic table size update " + this.f12331d);
                    }
                    a();
                } else if (i == 16 || i == 0) {
                    q();
                } else {
                    p(m(i, 15) - 1);
                }
            }
        }

        int m(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = i();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        a(int i, int i2, t tVar) {
            this.f12328a = new ArrayList();
            okhttp3.internal.http2.b[] bVarArr = new okhttp3.internal.http2.b[8];
            this.f12332e = bVarArr;
            this.f12333f = bVarArr.length - 1;
            this.g = 0;
            this.h = 0;
            this.f12330c = i;
            this.f12331d = i2;
            this.f12329b = f.l.b(tVar);
        }
    }

    /* JADX INFO: compiled from: Hpack.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f.c f12334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        okhttp3.internal.http2.b[] f12339f;
        int g;
        int h;
        int i;

        b(f.c cVar) {
            this(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT, true, cVar);
        }

        private void a() {
            int i = this.f12338e;
            int i2 = this.i;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    c(i2 - i);
                }
            }
        }

        private void b() {
            Arrays.fill(this.f12339f, (Object) null);
            this.g = this.f12339f.length - 1;
            this.h = 0;
            this.i = 0;
        }

        private int c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.f12339f.length;
                while (true) {
                    length--;
                    i2 = this.g;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.b[] bVarArr = this.f12339f;
                    i -= bVarArr[length].f12325c;
                    this.i -= bVarArr[length].f12325c;
                    this.h--;
                    i3++;
                }
                okhttp3.internal.http2.b[] bVarArr2 = this.f12339f;
                System.arraycopy(bVarArr2, i2 + 1, bVarArr2, i2 + 1 + i3, this.h);
                okhttp3.internal.http2.b[] bVarArr3 = this.f12339f;
                int i4 = this.g;
                Arrays.fill(bVarArr3, i4 + 1, i4 + 1 + i3, (Object) null);
                this.g += i3;
            }
            return i3;
        }

        private void d(okhttp3.internal.http2.b bVar) {
            int i = bVar.f12325c;
            int i2 = this.f12338e;
            if (i > i2) {
                b();
                return;
            }
            c((this.i + i) - i2);
            int i3 = this.h + 1;
            okhttp3.internal.http2.b[] bVarArr = this.f12339f;
            if (i3 > bVarArr.length) {
                okhttp3.internal.http2.b[] bVarArr2 = new okhttp3.internal.http2.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.g = this.f12339f.length - 1;
                this.f12339f = bVarArr2;
            }
            int i4 = this.g;
            this.g = i4 - 1;
            this.f12339f[i4] = bVar;
            this.h++;
            this.i += i;
        }

        void e(int i) {
            int iMin = Math.min(i, 16384);
            int i2 = this.f12338e;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.f12336c = Math.min(this.f12336c, iMin);
            }
            this.f12337d = true;
            this.f12338e = iMin;
            a();
        }

        void f(f.f fVar) throws IOException {
            if (!this.f12335b || j.f().e(fVar) >= fVar.O()) {
                h(fVar.O(), 127, 0);
                this.f12334a.V(fVar);
                return;
            }
            f.c cVar = new f.c();
            j.f().d(fVar, cVar);
            f.f fVarU = cVar.u();
            h(fVarU.O(), 127, 128);
            this.f12334a.V(fVarU);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        void g(List<okhttp3.internal.http2.b> list) throws IOException {
            int length;
            int length2;
            if (this.f12337d) {
                int i = this.f12336c;
                if (i < this.f12338e) {
                    h(i, 31, 32);
                }
                this.f12337d = false;
                this.f12336c = Integer.MAX_VALUE;
                h(this.f12338e, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                okhttp3.internal.http2.b bVar = list.get(i2);
                f.f fVarR = bVar.f12323a.R();
                f.f fVar = bVar.f12324b;
                Integer num = c.f12327b.get(fVarR);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (length <= 1 || length >= 8) {
                        length2 = length;
                        length = -1;
                    } else {
                        okhttp3.internal.http2.b[] bVarArr = c.f12326a;
                        if (Objects.equals(bVarArr[length - 1].f12324b, fVar)) {
                            length2 = length;
                        } else if (Objects.equals(bVarArr[length].f12324b, fVar)) {
                            length2 = length;
                            length++;
                        } else {
                            length2 = length;
                            length = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int length3 = this.f12339f.length;
                    for (int i3 = this.g + 1; i3 < length3; i3++) {
                        if (Objects.equals(this.f12339f[i3].f12323a, fVarR)) {
                            if (Objects.equals(this.f12339f[i3].f12324b, fVar)) {
                                length = c.f12326a.length + (i3 - this.g);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i3 - this.g) + c.f12326a.length;
                            }
                        }
                    }
                }
                if (length != -1) {
                    h(length, 127, 128);
                } else if (length2 == -1) {
                    this.f12334a.g0(64);
                    f(fVarR);
                    f(fVar);
                    d(bVar);
                } else if (!fVarR.P(okhttp3.internal.http2.b.f12320d) || okhttp3.internal.http2.b.i.equals(fVarR)) {
                    h(length2, 63, 64);
                    f(fVar);
                    d(bVar);
                } else {
                    h(length2, 15, 0);
                    f(fVar);
                }
            }
        }

        void h(int i, int i2, int i3) {
            if (i < i2) {
                this.f12334a.g0(i | i3);
                return;
            }
            this.f12334a.g0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.f12334a.g0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.f12334a.g0(i4);
        }

        b(int i, boolean z, f.c cVar) {
            this.f12336c = Integer.MAX_VALUE;
            okhttp3.internal.http2.b[] bVarArr = new okhttp3.internal.http2.b[8];
            this.f12339f = bVarArr;
            this.g = bVarArr.length - 1;
            this.h = 0;
            this.i = 0;
            this.f12338e = i;
            this.f12335b = z;
            this.f12334a = cVar;
        }
    }

    static {
        f.f fVar = okhttp3.internal.http2.b.f12322f;
        f.f fVar2 = okhttp3.internal.http2.b.g;
        f.f fVar3 = okhttp3.internal.http2.b.h;
        f.f fVar4 = okhttp3.internal.http2.b.f12321e;
        f12326a = new okhttp3.internal.http2.b[]{new okhttp3.internal.http2.b(okhttp3.internal.http2.b.i, BuildConfig.FLAVOR), new okhttp3.internal.http2.b(fVar, "GET"), new okhttp3.internal.http2.b(fVar, "POST"), new okhttp3.internal.http2.b(fVar2, "/"), new okhttp3.internal.http2.b(fVar2, "/index.html"), new okhttp3.internal.http2.b(fVar3, "http"), new okhttp3.internal.http2.b(fVar3, "https"), new okhttp3.internal.http2.b(fVar4, "200"), new okhttp3.internal.http2.b(fVar4, "204"), new okhttp3.internal.http2.b(fVar4, "206"), new okhttp3.internal.http2.b(fVar4, "304"), new okhttp3.internal.http2.b(fVar4, "400"), new okhttp3.internal.http2.b(fVar4, "404"), new okhttp3.internal.http2.b(fVar4, "500"), new okhttp3.internal.http2.b("accept-charset", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("accept-encoding", "gzip, deflate"), new okhttp3.internal.http2.b("accept-language", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("accept-ranges", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("accept", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("access-control-allow-origin", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("age", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("allow", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("authorization", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("cache-control", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-disposition", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-encoding", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-language", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-length", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-location", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-range", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("content-type", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("cookie", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("date", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("etag", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("expect", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("expires", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("from", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("host", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("if-match", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("if-modified-since", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("if-none-match", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("if-range", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("if-unmodified-since", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("last-modified", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("link", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("location", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("max-forwards", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("proxy-authenticate", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("proxy-authorization", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("range", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("referer", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("refresh", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("retry-after", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("server", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("set-cookie", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("strict-transport-security", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("transfer-encoding", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("user-agent", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("vary", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("via", BuildConfig.FLAVOR), new okhttp3.internal.http2.b("www-authenticate", BuildConfig.FLAVOR)};
        f12327b = b();
    }

    static f.f a(f.f fVar) throws IOException {
        int iO = fVar.O();
        for (int i = 0; i < iO; i++) {
            byte bU = fVar.u(i);
            if (bU >= 65 && bU <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.T());
            }
        }
        return fVar;
    }

    private static Map<f.f, Integer> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f12326a.length);
        int i = 0;
        while (true) {
            okhttp3.internal.http2.b[] bVarArr = f12326a;
            if (i >= bVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(bVarArr[i].f12323a)) {
                linkedHashMap.put(bVarArr[i].f12323a, Integer.valueOf(i));
            }
            i++;
        }
    }
}
