package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.measurement.internal.s6;
import com.google.android.gms.tasks.m;
import com.google.firebase.installations.f;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile FirebaseAnalytics f7897b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f7898a;

    public FirebaseAnalytics(g0 g0Var) {
        p.k(g0Var);
        this.f7898a = g0Var;
    }

    @Keep
    public static FirebaseAnalytics getInstance(@RecentlyNonNull Context context) {
        if (f7897b == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f7897b == null) {
                    f7897b = new FirebaseAnalytics(g0.t(context, null, null, null, null));
                }
            }
        }
        return f7897b;
    }

    @Keep
    public static s6 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        g0 g0VarT = g0.t(context, null, null, null, bundle);
        if (g0VarT == null) {
            return null;
        }
        return new b(g0VarT);
    }

    public void a(@RecentlyNonNull String str, Bundle bundle) {
        this.f7898a.x(str, bundle);
    }

    @RecentlyNonNull
    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) m.b(f.l().c(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        } catch (ExecutionException e3) {
            throw new IllegalStateException(e3.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(@RecentlyNonNull Activity activity, String str, String str2) {
        this.f7898a.D(activity, str, str2);
    }
}
