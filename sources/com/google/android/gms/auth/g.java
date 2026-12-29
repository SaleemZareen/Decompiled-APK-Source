package com.google.android.gms.auth;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.internal.auth.e4;
import com.google.android.gms.internal.auth.i1;
import com.google.android.gms.internal.auth.l0;
import com.google.android.gms.internal.auth.x4;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.m;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f4686a = {"com.google", "com.google.work", "cn.google"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"InlinedApi"})
    public static final String f4687b = "androidPackageName";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ComponentName f4688c = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.gms.common.j.a f4689d = c.a("GoogleAuthUtil");

    public static String a(Context context, Account account, String str) throws IOException, GoogleAuthException {
        return b(context, account, str, new Bundle());
    }

    public static String b(Context context, Account account, String str, Bundle bundle) throws IOException, GoogleAuthException {
        n(account);
        return e(context, account, str, bundle).zza();
    }

    @Deprecated
    public static String c(Context context, String str, String str2) throws IOException, GoogleAuthException {
        return a(context, new Account(str, "com.google"), str2);
    }

    @Deprecated
    public static void d(Context context, String str) {
        AccountManager.get(context).invalidateAuthToken("com.google", str);
    }

    public static TokenData e(Context context, final Account account, final String str, Bundle bundle) throws GoogleAuthException, IOException {
        p.j("Calling this from your main thread can lead to deadlock");
        p.h(str, "Scope cannot be empty or null.");
        n(account);
        k(context, 8400000);
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        m(context, bundle2);
        l0.e(context);
        if (x4.c() && o(context)) {
            try {
                Bundle bundle3 = (Bundle) i(e4.a(context).a(account, str, bundle2), "token retrieval");
                j(bundle3);
                return g(bundle3);
            } catch (ApiException e2) {
                l(e2, "token retrieval");
            }
        }
        return (TokenData) h(context, f4688c, new f() { // from class: com.google.android.gms.auth.e
            @Override // com.google.android.gms.auth.f
            public final Object a(IBinder iBinder) {
                return g.f(account, str, bundle2, iBinder);
            }
        }, 0L);
    }

    static /* synthetic */ TokenData f(Account account, String str, Bundle bundle, IBinder iBinder) throws RemoteException, IOException, GoogleAuthException {
        Bundle bundleK0 = i1.y2(iBinder).k0(account, str, bundle);
        if (bundleK0 != null) {
            return g(bundleK0);
        }
        throw new IOException("Service call returned null");
    }

    private static TokenData g(Bundle bundle) throws GoogleAuthException, IOException {
        TokenData tokenData;
        Parcelable.Creator<TokenData> creator = TokenData.CREATOR;
        ClassLoader classLoader = TokenData.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        Bundle bundle2 = bundle.getBundle("tokenDetails");
        if (bundle2 == null) {
            tokenData = null;
        } else {
            if (classLoader != null) {
                bundle2.setClassLoader(classLoader);
            }
            tokenData = (TokenData) bundle2.getParcelable("TokenData");
        }
        if (tokenData != null) {
            return tokenData;
        }
        String string = bundle.getString("Error");
        p.k(string);
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        com.google.android.gms.internal.auth.g gVarA = com.google.android.gms.internal.auth.g.a(string);
        if (com.google.android.gms.internal.auth.g.g(gVarA)) {
            f4689d.h("isUserRecoverableError status: ".concat(String.valueOf(String.valueOf(gVarA))), new Object[0]);
            throw new UserRecoverableAuthException(string, intent);
        }
        if (com.google.android.gms.internal.auth.g.NETWORK_ERROR.equals(gVarA) || com.google.android.gms.internal.auth.g.SERVICE_UNAVAILABLE.equals(gVarA) || com.google.android.gms.internal.auth.g.INTNERNAL_ERROR.equals(gVarA) || com.google.android.gms.internal.auth.g.AUTH_SECURITY_ERROR.equals(gVarA) || com.google.android.gms.internal.auth.g.ACCOUNT_NOT_PRESENT.equals(gVarA)) {
            throw new IOException(string);
        }
        throw new GoogleAuthException(string);
    }

    private static Object h(Context context, ComponentName componentName, f fVar, long j) throws IOException, GoogleAuthException {
        com.google.android.gms.common.a aVar = new com.google.android.gms.common.a();
        com.google.android.gms.common.internal.g gVarC = com.google.android.gms.common.internal.g.c(context);
        try {
            try {
                if (!gVarC.a(componentName, aVar, "GoogleAuthUtil")) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    Object objA = fVar.a(aVar.a());
                    gVarC.e(componentName, aVar, "GoogleAuthUtil");
                    return objA;
                } catch (RemoteException | InterruptedException | TimeoutException e2) {
                    Log.i("GoogleAuthUtil", "Error on service connection.", e2);
                    throw new IOException("Error on service connection.", e2);
                }
            } catch (Throwable th) {
                gVarC.e(componentName, aVar, "GoogleAuthUtil");
                throw th;
            }
        } catch (SecurityException e3) {
            Log.w("GoogleAuthUtil", String.format("SecurityException while bind to auth service: %s", e3.getMessage()));
            throw new IOException("SecurityException while binding to Auth service.", e3);
        }
    }

    private static Object i(j jVar, String str) throws IOException, ApiException {
        try {
            return m.a(jVar);
        } catch (InterruptedException e2) {
            String str2 = String.format("Interrupted while waiting for the task of %s to finish.", str);
            f4689d.h(str2, new Object[0]);
            throw new IOException(str2, e2);
        } catch (CancellationException e3) {
            String str3 = String.format("Canceled while waiting for the task of %s to finish.", str);
            f4689d.h(str3, new Object[0]);
            throw new IOException(str3, e3);
        } catch (ExecutionException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof ApiException) {
                throw ((ApiException) cause);
            }
            String str4 = String.format("Unable to get a result for %s due to ExecutionException.", str);
            f4689d.h(str4, new Object[0]);
            throw new IOException(str4, e4);
        }
    }

    private static Object j(Object obj) throws IOException {
        if (obj != null) {
            return obj;
        }
        f4689d.h("Service call returned null.", new Object[0]);
        throw new IOException("Service unavailable.");
    }

    private static void k(Context context, int i) throws GoogleAuthException {
        try {
            com.google.android.gms.common.f.b(context.getApplicationContext(), i);
        } catch (GooglePlayServicesIncorrectManifestValueException e2) {
            e = e2;
            throw new GoogleAuthException(e.getMessage(), e);
        } catch (GooglePlayServicesNotAvailableException e3) {
            e = e3;
            throw new GoogleAuthException(e.getMessage(), e);
        } catch (GooglePlayServicesRepairableException e4) {
            throw new GooglePlayServicesAvailabilityException(e4.b(), e4.getMessage(), e4.a());
        }
    }

    private static void l(ApiException apiException, String str) {
        f4689d.h("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", str, Log.getStackTraceString(apiException));
    }

    private static void m(Context context, Bundle bundle) {
        String str = context.getApplicationInfo().packageName;
        bundle.putString("clientPackageName", str);
        String str2 = f4687b;
        if (TextUtils.isEmpty(bundle.getString(str2))) {
            bundle.putString(str2, str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    private static void n(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        String[] strArr = f4686a;
        for (int i = 0; i < 3; i++) {
            if (strArr[i].equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    private static boolean o(Context context) {
        if (com.google.android.gms.common.c.q().j(context, 17895000) != 0) {
            return false;
        }
        List listK = x4.a().k();
        String str = context.getApplicationInfo().packageName;
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }
}
