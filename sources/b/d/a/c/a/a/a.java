package b.d.a.c.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import b.d.a.c.d.a.d;
import b.d.a.c.d.a.e;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.p;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.gms.common.a f2422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f2423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f2425d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f2426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f2427f;
    private final boolean g;
    private final long h;

    /* JADX INFO: renamed from: b.d.a.c.a.a.a$a, reason: collision with other inner class name */
    public static final class C0085a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f2429b;

        public C0085a(String str, boolean z) {
            this.f2428a = str;
            this.f2429b = z;
        }

        public final String a() {
            return this.f2428a;
        }

        public final boolean b() {
            return this.f2429b;
        }

        public final String toString() {
            String str = this.f2428a;
            boolean z = this.f2429b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    static class b extends Thread {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference<a> f2430f;
        private long g;
        CountDownLatch h = new CountDownLatch(1);
        boolean i = false;

        public b(a aVar, long j) {
            this.f2430f = new WeakReference<>(aVar);
            this.g = j;
            start();
        }

        private final void a() {
            a aVar = this.f2430f.get();
            if (aVar != null) {
                aVar.a();
                this.i = true;
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (this.h.await(this.g, TimeUnit.MILLISECONDS)) {
                    return;
                }
                a();
            } catch (InterruptedException unused) {
                a();
            }
        }
    }

    private a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        p.k(context);
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f2427f = context;
        this.f2424c = false;
        this.h = j;
        this.g = z2;
    }

    public static C0085a b(Context context) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        c cVar = new c(context);
        boolean zA = cVar.a("gads:ad_id_app_context:enabled", false);
        float fB = cVar.b("gads:ad_id_app_context:ping_ratio", 0.0f);
        String strC = cVar.c("gads:ad_id_use_shared_preference:experiment_id", BuildConfig.FLAVOR);
        a aVar = new a(context, -1L, zA, cVar.a("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.h(false);
            C0085a c0085aC = aVar.c();
            aVar.i(c0085aC, zA, fB, SystemClock.elapsedRealtime() - jElapsedRealtime, strC, null);
            aVar.a();
            return c0085aC;
        } catch (Throwable th) {
            try {
                aVar.i(null, zA, fB, -1L, strC, th);
                throw th;
            } catch (Throwable th2) {
                aVar.a();
                throw th2;
            }
        }
    }

    public static void d(boolean z) {
    }

    private static com.google.android.gms.common.a e(Context context, boolean z) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int iJ = com.google.android.gms.common.d.h().j(context, 12451000);
            if (iJ != 0 && iJ != 2) {
                throw new IOException("Google Play services not available");
            }
            String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
            com.google.android.gms.common.a aVar = new com.google.android.gms.common.a();
            Intent intent = new Intent(str);
            intent.setPackage("com.google.android.gms");
            try {
                if (com.google.android.gms.common.l.a.b().a(context, intent, aVar, 1)) {
                    return aVar;
                }
                throw new IOException("Connection failure");
            } catch (Throwable th) {
                throw new IOException(th);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new GooglePlayServicesNotAvailableException(9);
        }
    }

    private static d f(Context context, com.google.android.gms.common.a aVar) throws IOException {
        try {
            return e.d2(aVar.b(10000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    private final void g() {
        synchronized (this.f2425d) {
            b bVar = this.f2426e;
            if (bVar != null) {
                bVar.h.countDown();
                try {
                    this.f2426e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.h > 0) {
                this.f2426e = new b(this, this.h);
            }
        }
    }

    private final void h(boolean z) throws GooglePlayServicesRepairableException, IllegalStateException, GooglePlayServicesNotAvailableException, IOException {
        p.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f2424c) {
                a();
            }
            com.google.android.gms.common.a aVarE = e(this.f2427f, this.g);
            this.f2422a = aVarE;
            this.f2423b = f(this.f2427f, aVarE);
            this.f2424c = true;
            if (z) {
                g();
            }
        }
    }

    private final boolean i(C0085a c0085a, boolean z, float f2, long j, String str, Throwable th) {
        if (Math.random() > f2) {
            return false;
        }
        HashMap map = new HashMap();
        map.put("app_context", z ? "1" : "0");
        if (c0085a != null) {
            map.put("limit_ad_tracking", c0085a.b() ? "1" : "0");
        }
        if (c0085a != null && c0085a.a() != null) {
            map.put("ad_id_size", Integer.toString(c0085a.a().length()));
        }
        if (th != null) {
            map.put("error", th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            map.put("experiment_id", str);
        }
        map.put("tag", "AdvertisingIdClient");
        map.put("time_spent", Long.toString(j));
        new b.d.a.c.a.a.b(this, map).start();
        return true;
    }

    public final void a() {
        p.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f2427f == null || this.f2422a == null) {
                return;
            }
            try {
                if (this.f2424c) {
                    com.google.android.gms.common.l.a.b().c(this.f2427f, this.f2422a);
                }
            } catch (Throwable th) {
                Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
            }
            this.f2424c = false;
            this.f2423b = null;
            this.f2422a = null;
        }
    }

    public C0085a c() throws IOException {
        C0085a c0085a;
        p.j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f2424c) {
                p.k(this.f2422a);
                p.k(this.f2423b);
                c0085a = new C0085a(this.f2423b.c(), this.f2423b.u(true));
            } else {
                synchronized (this.f2425d) {
                    b bVar = this.f2426e;
                    if (bVar == null || !bVar.i) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    h(false);
                    if (!this.f2424c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                    p.k(this.f2422a);
                    p.k(this.f2423b);
                    try {
                        c0085a = new C0085a(this.f2423b.c(), this.f2423b.u(true));
                    } catch (RemoteException e2) {
                        Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                        throw new IOException("Remote exception");
                    }
                } catch (Exception e3) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e3);
                }
            }
            throw th;
        }
        g();
        return c0085a;
    }

    protected void finalize() throws Throwable {
        a();
        super.finalize();
    }
}
