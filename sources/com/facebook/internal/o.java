package com.facebook.internal;

/* JADX INFO: compiled from: InstallReferrerUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: compiled from: InstallReferrerUtil.java */
    static class a implements b.a.a.a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b.a.a.a.a f3840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f3841b;

        a(b.a.a.a.a aVar, b bVar) {
            this.f3840a = aVar;
            this.f3841b = bVar;
        }

        @Override // b.a.a.a.c
        public void a(int i) {
            if (i != 0) {
                if (i != 2) {
                    return;
                }
                o.e();
                return;
            }
            try {
                String strA = this.f3840a.a().a();
                if (strA != null && (strA.contains("fb") || strA.contains("facebook"))) {
                    this.f3841b.a(strA);
                }
                o.e();
            } catch (Exception unused) {
            }
        }

        @Override // b.a.a.a.c
        public void b() {
        }
    }

    /* JADX INFO: compiled from: InstallReferrerUtil.java */
    public interface b {
        void a(String str);
    }

    private static boolean b() {
        return com.facebook.h.e().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    private static void c(b bVar) {
        b.a.a.a.a aVarA = b.a.a.a.a.b(com.facebook.h.e()).a();
        aVarA.c(new a(aVarA, bVar));
    }

    public static void d(b bVar) {
        if (b()) {
            return;
        }
        c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        com.facebook.h.e().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
