package com.google.firebase.crashlytics.d.h;

import com.google.firebase.crashlytics.d.g.g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: classes.dex */
class d implements com.google.firebase.crashlytics.d.h.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f8235d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f8238c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    class a implements c.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f8239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f8240b;

        a(d dVar, byte[] bArr, int[] iArr) {
            this.f8239a = bArr;
            this.f8240b = iArr;
        }

        @Override // com.google.firebase.crashlytics.d.h.c.d
        public void a(InputStream inputStream, int i) throws IOException {
            try {
                inputStream.read(this.f8239a, this.f8240b[0], i);
                int[] iArr = this.f8240b;
                iArr[0] = iArr[0] + i;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f8241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8242b;

        b(byte[] bArr, int i) {
            this.f8241a = bArr;
            this.f8242b = i;
        }
    }

    d(File file, int i) {
        this.f8236a = file;
        this.f8237b = i;
    }

    private void f(long j, String str) {
        if (this.f8238c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i = this.f8237b / 4;
            if (str.length() > i) {
                str = "..." + str.substring(str.length() - i);
            }
            this.f8238c.g(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f8235d));
            while (!this.f8238c.n() && this.f8238c.I() > this.f8237b) {
                this.f8238c.y();
            }
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().e("There was a problem writing to the Crashlytics log.", e2);
        }
    }

    private b g() {
        if (!this.f8236a.exists()) {
            return null;
        }
        h();
        c cVar = this.f8238c;
        if (cVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[cVar.I()];
        try {
            this.f8238c.k(new a(this, bArr, iArr));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().e("A problem occurred while reading the Crashlytics log file.", e2);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f8238c == null) {
            try {
                this.f8238c = new c(this.f8236a);
            } catch (IOException e2) {
                com.google.firebase.crashlytics.d.b.f().e("Could not open log file: " + this.f8236a, e2);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.d.h.a
    public void a() {
        g.e(this.f8238c, "There was a problem closing the Crashlytics log file.");
        this.f8238c = null;
    }

    @Override // com.google.firebase.crashlytics.d.h.a
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, f8235d);
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.d.h.a
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i = bVarG.f8242b;
        byte[] bArr = new byte[i];
        System.arraycopy(bVarG.f8241a, 0, bArr, 0, i);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.d.h.a
    public void d() {
        a();
        this.f8236a.delete();
    }

    @Override // com.google.firebase.crashlytics.d.h.a
    public void e(long j, String str) {
        h();
        f(j, str);
    }
}
