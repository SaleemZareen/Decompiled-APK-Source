package com.android.volley.o;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: DiskBasedCache.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements com.android.volley.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f3080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3081d;

    public e(File file, int i) {
        this.f3078a = new LinkedHashMap(16, 0.75f, true);
        this.f3079b = 0L;
        this.f3080c = file;
        this.f3081d = i;
    }

    private String g(String str) {
        int length = str.length() / 2;
        return String.valueOf(str.substring(0, length).hashCode()) + String.valueOf(str.substring(length).hashCode());
    }

    private void h(int i) {
        long j = i;
        if (this.f3079b + j < this.f3081d) {
            return;
        }
        if (com.android.volley.n.f3061b) {
            com.android.volley.n.e("Pruning old cache entries.", new Object[0]);
        }
        long j2 = this.f3079b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, a>> it = this.f3078a.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (f(value.f3083b).delete()) {
                this.f3079b -= value.f3082a;
            } else {
                String str = value.f3083b;
                com.android.volley.n.b("Could not delete cache entry for key=%s, filename=%s", str, g(str));
            }
            it.remove();
            i2++;
            if (this.f3079b + j < this.f3081d * 0.9f) {
                break;
            } else {
                j = j;
            }
        }
        if (com.android.volley.n.f3061b) {
            com.android.volley.n.e("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.f3079b - j2), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    private void i(String str, a aVar) {
        if (this.f3078a.containsKey(str)) {
            this.f3079b += aVar.f3082a - this.f3078a.get(str).f3082a;
        } else {
            this.f3079b += aVar.f3082a;
        }
        this.f3078a.put(str, aVar);
    }

    private static int j(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i != -1) {
            return i;
        }
        throw new EOFException();
    }

    static List<com.android.volley.e> k(b bVar) throws IOException {
        int iL = l(bVar);
        if (iL < 0) {
            throw new IOException("readHeaderList size=" + iL);
        }
        List<com.android.volley.e> listEmptyList = iL == 0 ? Collections.emptyList() : new ArrayList<>();
        for (int i = 0; i < iL; i++) {
            listEmptyList.add(new com.android.volley.e(n(bVar).intern(), n(bVar).intern()));
        }
        return listEmptyList;
    }

    static int l(InputStream inputStream) throws IOException {
        return (j(inputStream) << 24) | (j(inputStream) << 0) | 0 | (j(inputStream) << 8) | (j(inputStream) << 16);
    }

    static long m(InputStream inputStream) throws IOException {
        return ((((long) j(inputStream)) & 255) << 0) | 0 | ((((long) j(inputStream)) & 255) << 8) | ((((long) j(inputStream)) & 255) << 16) | ((((long) j(inputStream)) & 255) << 24) | ((((long) j(inputStream)) & 255) << 32) | ((((long) j(inputStream)) & 255) << 40) | ((((long) j(inputStream)) & 255) << 48) | ((255 & ((long) j(inputStream))) << 56);
    }

    static String n(b bVar) throws IOException {
        return new String(q(bVar, m(bVar)), "UTF-8");
    }

    private void p(String str) {
        a aVarRemove = this.f3078a.remove(str);
        if (aVarRemove != null) {
            this.f3079b -= aVarRemove.f3082a;
        }
    }

    static byte[] q(b bVar, long j) throws IOException {
        long jA = bVar.a();
        if (j >= 0 && j <= jA) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j + ", maxLength=" + jA);
    }

    static void r(List<com.android.volley.e> list, OutputStream outputStream) throws IOException {
        if (list == null) {
            s(outputStream, 0);
            return;
        }
        s(outputStream, list.size());
        for (com.android.volley.e eVar : list) {
            u(outputStream, eVar.a());
            u(outputStream, eVar.b());
        }
    }

    static void s(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static void t(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static void u(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        t(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    @Override // com.android.volley.a
    public synchronized void a() {
        try {
            int i = 0;
            if (!this.f3080c.exists()) {
                if (!this.f3080c.mkdirs()) {
                    com.android.volley.n.c("Unable to create cache dir %s", this.f3080c.getAbsolutePath());
                }
                return;
            }
            File[] fileArrListFiles = this.f3080c.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            int length = fileArrListFiles.length;
            while (true) {
                if (i >= length) {
                    return;
                }
                File file = fileArrListFiles[i];
                try {
                    long length2 = file.length();
                    b bVar = new b(new BufferedInputStream(d(file)), length2);
                    try {
                        a aVarB = a.b(bVar);
                        aVarB.f3082a = length2;
                        i(aVarB.f3083b, aVarB);
                        bVar.close();
                        i++;
                    } catch (Throwable th) {
                        bVar.close();
                        throw th;
                    }
                } catch (IOException unused) {
                    file.delete();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.android.volley.a
    public synchronized com.android.volley.a.C0110a b(String str) {
        a aVar = this.f3078a.get(str);
        if (aVar == null) {
            return null;
        }
        File fileF = f(str);
        try {
            b bVar = new b(new BufferedInputStream(d(fileF)), fileF.length());
            try {
                a aVarB = a.b(bVar);
                if (TextUtils.equals(str, aVarB.f3083b)) {
                    com.android.volley.a.C0110a c0110aC = aVar.c(q(bVar, bVar.a()));
                    bVar.close();
                    return c0110aC;
                }
                com.android.volley.n.b("%s: key=%s, found=%s", fileF.getAbsolutePath(), str, aVarB.f3083b);
                p(str);
                bVar.close();
                return null;
            } catch (Throwable th) {
                bVar.close();
                throw th;
            }
        } catch (IOException e2) {
            com.android.volley.n.b("%s: %s", fileF.getAbsolutePath(), e2.toString());
            o(str);
            return null;
        }
    }

    @Override // com.android.volley.a
    public synchronized void c(String str, com.android.volley.a.C0110a c0110a) {
        h(c0110a.f3023a.length);
        File fileF = f(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(e(fileF));
            a aVar = new a(str, c0110a);
            if (!aVar.d(bufferedOutputStream)) {
                bufferedOutputStream.close();
                com.android.volley.n.b("Failed to write header for %s", fileF.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(c0110a.f3023a);
            bufferedOutputStream.close();
            i(str, aVar);
        } catch (IOException unused) {
            if (fileF.delete()) {
                return;
            }
            com.android.volley.n.b("Could not clean up file %s", fileF.getAbsolutePath());
        }
    }

    InputStream d(File file) throws FileNotFoundException {
        return new FileInputStream(file);
    }

    OutputStream e(File file) throws FileNotFoundException {
        return new FileOutputStream(file);
    }

    public File f(String str) {
        return new File(this.f3080c, g(str));
    }

    public synchronized void o(String str) {
        boolean zDelete = f(str).delete();
        p(str);
        if (!zDelete) {
            com.android.volley.n.b("Could not delete cache entry for key=%s, filename=%s", str, g(str));
        }
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    static class b extends FilterInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f3088f;
        private long g;

        b(InputStream inputStream, long j) {
            super(inputStream);
            this.f3088f = j;
        }

        long a() {
            return this.f3088f - this.g;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.g++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.g += (long) i3;
            }
            return i3;
        }
    }

    public e(File file) {
        this(file, 5242880);
    }

    /* JADX INFO: compiled from: DiskBasedCache.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f3082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f3083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f3084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f3085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final long f3086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final long f3087f;
        final long g;
        final List<com.android.volley.e> h;

        private a(String str, String str2, long j, long j2, long j3, long j4, List<com.android.volley.e> list) {
            this.f3083b = str;
            this.f3084c = BuildConfig.FLAVOR.equals(str2) ? null : str2;
            this.f3085d = j;
            this.f3086e = j2;
            this.f3087f = j3;
            this.g = j4;
            this.h = list;
        }

        private static List<com.android.volley.e> a(com.android.volley.a.C0110a c0110a) {
            List<com.android.volley.e> list = c0110a.h;
            return list != null ? list : g.g(c0110a.g);
        }

        static a b(b bVar) throws IOException {
            if (e.l(bVar) == 538247942) {
                return new a(e.n(bVar), e.n(bVar), e.m(bVar), e.m(bVar), e.m(bVar), e.m(bVar), e.k(bVar));
            }
            throw new IOException();
        }

        com.android.volley.a.C0110a c(byte[] bArr) {
            com.android.volley.a.C0110a c0110a = new com.android.volley.a.C0110a();
            c0110a.f3023a = bArr;
            c0110a.f3024b = this.f3084c;
            c0110a.f3025c = this.f3085d;
            c0110a.f3026d = this.f3086e;
            c0110a.f3027e = this.f3087f;
            c0110a.f3028f = this.g;
            c0110a.g = g.h(this.h);
            c0110a.h = Collections.unmodifiableList(this.h);
            return c0110a;
        }

        boolean d(OutputStream outputStream) {
            try {
                e.s(outputStream, 538247942);
                e.u(outputStream, this.f3083b);
                String str = this.f3084c;
                if (str == null) {
                    str = BuildConfig.FLAVOR;
                }
                e.u(outputStream, str);
                e.t(outputStream, this.f3085d);
                e.t(outputStream, this.f3086e);
                e.t(outputStream, this.f3087f);
                e.t(outputStream, this.g);
                e.r(this.h, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e2) {
                com.android.volley.n.b("%s", e2.toString());
                return false;
            }
        }

        a(String str, com.android.volley.a.C0110a c0110a) {
            this(str, c0110a.f3024b, c0110a.f3025c, c0110a.f3026d, c0110a.f3027e, c0110a.f3028f, a(c0110a));
            this.f3082a = c0110a.f3023a.length;
        }
    }
}
