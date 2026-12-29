package com.facebook;

import android.content.Intent;
import com.facebook.internal.x;
import com.facebook.internal.y;

/* JADX INFO: compiled from: ProfileManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile p f4002d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.p.a.a f4003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f4004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Profile f4005c;

    p(a.p.a.a aVar, o oVar) {
        y.i(aVar, "localBroadcastManager");
        y.i(oVar, "profileCache");
        this.f4003a = aVar;
        this.f4004b = oVar;
    }

    static p b() {
        if (f4002d == null) {
            synchronized (p.class) {
                if (f4002d == null) {
                    f4002d = new p(a.p.a.a.b(h.e()), new o());
                }
            }
        }
        return f4002d;
    }

    private void d(Profile profile, Profile profile2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile2);
        this.f4003a.d(intent);
    }

    private void f(Profile profile, boolean z) {
        Profile profile2 = this.f4005c;
        this.f4005c = profile;
        if (z) {
            if (profile != null) {
                this.f4004b.c(profile);
            } else {
                this.f4004b.a();
            }
        }
        if (x.b(profile2, profile)) {
            return;
        }
        d(profile2, profile);
    }

    Profile a() {
        return this.f4005c;
    }

    boolean c() {
        Profile profileB = this.f4004b.b();
        if (profileB == null) {
            return false;
        }
        f(profileB, false);
        return true;
    }

    void e(Profile profile) {
        f(profile, true);
    }
}
