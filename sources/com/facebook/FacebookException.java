package com.facebook;

import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class FacebookException extends RuntimeException {
    static final long serialVersionUID = 1;

    class a implements com.facebook.internal.j.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3672a;

        a(FacebookException facebookException, String str) {
            this.f3672a = str;
        }

        @Override // com.facebook.internal.j.c
        public void a(boolean z) {
            if (z) {
                try {
                    com.facebook.internal.a0.e.b.c(this.f3672a);
                } catch (Exception unused) {
                }
            }
        }
    }

    public FacebookException() {
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getMessage();
    }

    public FacebookException(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !h.u() || random.nextInt(100) <= 50) {
            return;
        }
        com.facebook.internal.j.a(com.facebook.internal.j.d.ErrorReport, new a(this, str));
    }

    public FacebookException(String str, Throwable th) {
        super(str, th);
    }

    public FacebookException(Throwable th) {
        super(th);
    }
}
