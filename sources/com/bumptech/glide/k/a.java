package com.bumptech.glide.k;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f3132f;
    private final File g;
    private final File h;
    private final File i;
    private final int j;
    private long k;
    private final int l;
    private Writer n;
    private int p;
    private long m = 0;
    private final LinkedHashMap<String, d> o = new LinkedHashMap<>(0, 0.75f, true);
    private long q = 0;
    final ThreadPoolExecutor r = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    private final Callable<Void> s = new CallableC0113a();

    /* JADX INFO: renamed from: com.bumptech.glide.k.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.java */
    class CallableC0113a implements Callable<Void> {
        CallableC0113a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (a.this) {
                if (a.this.n == null) {
                    return null;
                }
                a.this.M();
                if (a.this.v()) {
                    a.this.F();
                    a.this.p = 0;
                }
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0113a callableC0113a) {
            this();
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f3134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f3135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3136c;

        /* synthetic */ c(a aVar, d dVar, CallableC0113a callableC0113a) {
            this(dVar);
        }

        public void a() throws IOException {
            a.this.m(this, false);
        }

        public void b() {
            if (this.f3136c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() throws IOException {
            a.this.m(this, true);
            this.f3136c = true;
        }

        public File f(int i) throws IOException {
            File fileK;
            synchronized (a.this) {
                if (this.f3134a.f3143f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f3134a.f3142e) {
                    this.f3135b[i] = true;
                }
                fileK = this.f3134a.k(i);
                if (!a.this.f3132f.exists()) {
                    a.this.f3132f.mkdirs();
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f3134a = dVar;
            this.f3135b = dVar.f3142e ? null : new boolean[a.this.l];
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f3139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f3140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f3141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f3143f;
        private long g;

        /* synthetic */ d(a aVar, String str, CallableC0113a callableC0113a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.l) {
                m(strArr);
                throw null;
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f3139b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    m(strArr);
                    throw null;
                }
            }
        }

        public File j(int i) {
            return this.f3140c[i];
        }

        public File k(int i) {
            return this.f3141d[i];
        }

        public String l() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f3139b) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f3138a = str;
            this.f3139b = new long[a.this.l];
            this.f3140c = new File[a.this.l];
            this.f3141d = new File[a.this.l];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < a.this.l; i++) {
                sb.append(i);
                this.f3140c[i] = new File(a.this.f3132f, sb.toString());
                sb.append(".tmp");
                this.f3141d[i] = new File(a.this.f3132f, sb.toString());
                sb.setLength(length);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File[] f3144a;

        /* synthetic */ e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC0113a callableC0113a) {
            this(aVar, str, j, fileArr, jArr);
        }

        public File a(int i) {
            return this.f3144a[i];
        }

        private e(a aVar, String str, long j, File[] fileArr, long[] jArr) {
            this.f3144a = fileArr;
        }
    }

    private a(File file, int i, int i2, long j) {
        this.f3132f = file;
        this.j = i;
        this.g = new File(file, "journal");
        this.h = new File(file, "journal.tmp");
        this.i = new File(file, "journal.bkp");
        this.l = i2;
        this.k = j;
    }

    private void D() throws IOException {
        com.bumptech.glide.k.b bVar = new com.bumptech.glide.k.b(new FileInputStream(this.g), com.bumptech.glide.k.c.f3147a);
        try {
            String strF = bVar.f();
            String strF2 = bVar.f();
            String strF3 = bVar.f();
            String strF4 = bVar.f();
            String strF5 = bVar.f();
            if (!"libcore.io.DiskLruCache".equals(strF) || !"1".equals(strF2) || !Integer.toString(this.j).equals(strF3) || !Integer.toString(this.l).equals(strF4) || !BuildConfig.FLAVOR.equals(strF5)) {
                throw new IOException("unexpected journal header: [" + strF + ", " + strF2 + ", " + strF4 + ", " + strF5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    E(bVar.f());
                    i++;
                } catch (EOFException unused) {
                    this.p = i - this.o.size();
                    if (bVar.d()) {
                        F();
                    } else {
                        this.n = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g, true), com.bumptech.glide.k.c.f3147a));
                    }
                    com.bumptech.glide.k.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.k.c.a(bVar);
            throw th;
        }
    }

    private void E(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.o.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        d dVar = this.o.get(strSubstring);
        CallableC0113a callableC0113a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0113a);
            this.o.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f3142e = true;
            dVar.f3143f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f3143f = new c(this, dVar, callableC0113a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void F() throws IOException {
        Writer writer = this.n;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.h), com.bumptech.glide.k.c.f3147a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.j));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.l));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.o.values()) {
                if (dVar.f3143f != null) {
                    bufferedWriter.write("DIRTY " + dVar.f3138a + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + dVar.f3138a + dVar.l() + '\n');
                }
            }
            bufferedWriter.close();
            if (this.g.exists()) {
                K(this.g, this.i, true);
            }
            K(this.h, this.g, false);
            this.i.delete();
            this.n = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g, true), com.bumptech.glide.k.c.f3147a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    private static void K(File file, File file2, boolean z) throws IOException {
        if (z) {
            o(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() throws IOException {
        while (this.m > this.k) {
            I(this.o.entrySet().iterator().next().getKey());
        }
    }

    private void k() {
        if (this.n == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(c cVar, boolean z) throws IOException {
        d dVar = cVar.f3134a;
        if (dVar.f3143f != cVar) {
            throw new IllegalStateException();
        }
        if (z && !dVar.f3142e) {
            int i = 0;
            while (true) {
                if (i >= this.l) {
                    break;
                }
                if (!cVar.f3135b[i]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!dVar.k(i).exists()) {
                    cVar.a();
                    return;
                }
                i++;
            }
        }
        for (int i2 = 0; i2 < this.l; i2++) {
            File fileK = dVar.k(i2);
            if (!z) {
                o(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i2);
                fileK.renameTo(fileJ);
                long j = dVar.f3139b[i2];
                long length = fileJ.length();
                dVar.f3139b[i2] = length;
                this.m = (this.m - j) + length;
            }
        }
        this.p++;
        dVar.f3143f = null;
        if (dVar.f3142e || z) {
            dVar.f3142e = true;
            this.n.append((CharSequence) "CLEAN");
            this.n.append(' ');
            this.n.append((CharSequence) dVar.f3138a);
            this.n.append((CharSequence) dVar.l());
            this.n.append('\n');
            if (z) {
                long j2 = this.q;
                this.q = 1 + j2;
                dVar.g = j2;
            }
        } else {
            this.o.remove(dVar.f3138a);
            this.n.append((CharSequence) "REMOVE");
            this.n.append(' ');
            this.n.append((CharSequence) dVar.f3138a);
            this.n.append('\n');
        }
        this.n.flush();
        if (this.m > this.k || v()) {
            this.r.submit(this.s);
        }
    }

    private static void o(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c s(String str, long j) throws IOException {
        k();
        d dVar = this.o.get(str);
        CallableC0113a callableC0113a = null;
        if (j != -1 && (dVar == null || dVar.g != j)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0113a);
            this.o.put(str, dVar);
        } else if (dVar.f3143f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0113a);
        dVar.f3143f = cVar;
        this.n.append((CharSequence) "DIRTY");
        this.n.append(' ');
        this.n.append((CharSequence) str);
        this.n.append('\n');
        this.n.flush();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean v() {
        int i = this.p;
        return i >= 2000 && i >= this.o.size();
    }

    public static a x(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                K(file2, file3, false);
            }
        }
        a aVar = new a(file, i, i2, j);
        if (aVar.g.exists()) {
            try {
                aVar.D();
                aVar.y();
                return aVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                aVar.n();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i, i2, j);
        aVar2.F();
        return aVar2;
    }

    private void y() throws IOException {
        o(this.h);
        Iterator<d> it = this.o.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i = 0;
            if (next.f3143f == null) {
                while (i < this.l) {
                    this.m += next.f3139b[i];
                    i++;
                }
            } else {
                next.f3143f = null;
                while (i < this.l) {
                    o(next.j(i));
                    o(next.k(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public synchronized boolean I(String str) throws IOException {
        k();
        d dVar = this.o.get(str);
        int i = 0;
        if (dVar != null && dVar.f3143f == null) {
            while (true) {
                if (i >= this.l) {
                    this.p++;
                    this.n.append((CharSequence) "REMOVE");
                    this.n.append(' ');
                    this.n.append((CharSequence) str);
                    this.n.append('\n');
                    this.o.remove(str);
                    if (v()) {
                        this.r.submit(this.s);
                    }
                    return true;
                }
                File fileJ = dVar.j(i);
                if (fileJ.exists() && !fileJ.delete()) {
                    throw new IOException("failed to delete " + fileJ);
                }
                this.m -= dVar.f3139b[i];
                dVar.f3139b[i] = 0;
                i++;
            }
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.n == null) {
            return;
        }
        for (d dVar : new ArrayList(this.o.values())) {
            if (dVar.f3143f != null) {
                dVar.f3143f.a();
            }
        }
        M();
        this.n.close();
        this.n = null;
    }

    public void n() throws IOException {
        close();
        com.bumptech.glide.k.c.b(this.f3132f);
    }

    public c p(String str) throws IOException {
        return s(str, -1L);
    }

    public synchronized e u(String str) throws IOException {
        k();
        d dVar = this.o.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f3142e) {
            return null;
        }
        File[] fileArr = dVar.f3140c;
        int length = fileArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.p++;
                this.n.append((CharSequence) "READ");
                this.n.append(' ');
                this.n.append((CharSequence) str);
                this.n.append('\n');
                if (v()) {
                    this.r.submit(this.s);
                }
                return new e(this, str, dVar.g, dVar.f3140c, dVar.f3139b, null);
            }
            if (!fileArr[i].exists()) {
                return null;
            }
            i++;
        }
    }
}
