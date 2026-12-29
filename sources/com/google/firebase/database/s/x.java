package com.google.firebase.database.s;

/* JADX INFO: compiled from: ThreadInitializer.java */
/* JADX INFO: loaded from: classes.dex */
public interface x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f8970a = new a();

    /* JADX INFO: compiled from: ThreadInitializer.java */
    class a implements x {
        a() {
        }

        @Override // com.google.firebase.database.s.x
        public void a(Thread thread, String str) {
            thread.setName(str);
        }

        @Override // com.google.firebase.database.s.x
        public void b(Thread thread, boolean z) {
            thread.setDaemon(z);
        }

        @Override // com.google.firebase.database.s.x
        public void c(Thread thread, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
    }

    void a(Thread thread, String str);

    void b(Thread thread, boolean z);

    void c(Thread thread, Thread.UncaughtExceptionHandler uncaughtExceptionHandler);
}
