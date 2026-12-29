package com.google.firebase.crashlytics.d.h;

import android.content.Context;
import com.google.firebase.crashlytics.d.g.g;
import java.io.File;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f8224d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0238b f8226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.crashlytics.d.h.a f8227c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.d.h.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LogFileManager.java */
    public interface InterfaceC0238b {
        File a();
    }

    /* JADX INFO: compiled from: LogFileManager.java */
    private static final class c implements com.google.firebase.crashlytics.d.h.a {
        private c() {
        }

        @Override // com.google.firebase.crashlytics.d.h.a
        public void a() {
        }

        @Override // com.google.firebase.crashlytics.d.h.a
        public String b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.d.h.a
        public byte[] c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.d.h.a
        public void d() {
        }

        @Override // com.google.firebase.crashlytics.d.h.a
        public void e(long j, String str) {
        }
    }

    public b(Context context, InterfaceC0238b interfaceC0238b) {
        this(context, interfaceC0238b, null);
    }

    private File d(String str) {
        return new File(this.f8226b.a(), "crashlytics-userlog-" + str + ".temp");
    }

    public void a() {
        this.f8227c.d();
    }

    public byte[] b() {
        return this.f8227c.c();
    }

    public String c() {
        return this.f8227c.b();
    }

    public final void e(String str) {
        this.f8227c.a();
        this.f8227c = f8224d;
        if (str == null) {
            return;
        }
        if (g.k(this.f8225a, "com.crashlytics.CollectCustomLogs", true)) {
            f(d(str), 65536);
        } else {
            com.google.firebase.crashlytics.d.b.f().b("Preferences requested no custom logs. Aborting log file creation.");
        }
    }

    void f(File file, int i) {
        this.f8227c = new d(file, i);
    }

    public void g(long j, String str) {
        this.f8227c.e(j, str);
    }

    public b(Context context, InterfaceC0238b interfaceC0238b, String str) {
        this.f8225a = context;
        this.f8226b = interfaceC0238b;
        this.f8227c = f8224d;
        e(str);
    }
}
