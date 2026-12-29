package b.a.a.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: InstallReferrerClientImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends b.a.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2118a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b.d.a.b.a.a f2120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f2121d;

    /* JADX INFO: renamed from: b.a.a.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstallReferrerClientImpl.java */
    private final class ServiceConnectionC0076b implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f2122a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b.a.a.b.a.a("InstallReferrerClient", "Install Referrer service connected.");
            b.this.f2120c = b.d.a.b.a.a.AbstractBinderC0083a.d2(iBinder);
            b.this.f2118a = 2;
            this.f2122a.a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            b.a.a.b.a.b("InstallReferrerClient", "Install Referrer service disconnected.");
            b.this.f2120c = null;
            b.this.f2118a = 0;
            this.f2122a.b();
        }

        private ServiceConnectionC0076b(c cVar) {
            if (cVar == null) {
                throw new RuntimeException("Please specify a listener to know when setup is done.");
            }
            this.f2122a = cVar;
        }
    }

    public b(Context context) {
        this.f2119b = context.getApplicationContext();
    }

    private boolean f() {
        try {
            return this.f2119b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Override // b.a.a.a.a
    public d a() throws RemoteException {
        if (!g()) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f2119b.getPackageName());
        try {
            return new d(this.f2120c.w1(bundle));
        } catch (RemoteException e2) {
            b.a.a.b.a.b("InstallReferrerClient", "RemoteException getting install referrer information");
            this.f2118a = 0;
            throw e2;
        }
    }

    @Override // b.a.a.a.a
    public void c(c cVar) {
        ServiceInfo serviceInfo;
        if (g()) {
            b.a.a.b.a.a("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
            cVar.a(0);
            return;
        }
        int i = this.f2118a;
        if (i == 1) {
            b.a.a.b.a.b("InstallReferrerClient", "Client is already in the process of connecting to the service.");
            cVar.a(3);
            return;
        }
        if (i == 3) {
            b.a.a.b.a.b("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
            cVar.a(3);
            return;
        }
        b.a.a.b.a.a("InstallReferrerClient", "Starting install referrer service setup.");
        this.f2121d = new ServiceConnectionC0076b(cVar);
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> listQueryIntentServices = this.f2119b.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f2118a = 0;
            b.a.a.b.a.a("InstallReferrerClient", "Install Referrer service unavailable on device.");
            cVar.a(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if (!"com.android.vending".equals(str) || str2 == null || !f()) {
            b.a.a.b.a.b("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
            this.f2118a = 0;
            cVar.a(2);
        } else {
            if (this.f2119b.bindService(new Intent(intent), this.f2121d, 1)) {
                b.a.a.b.a.a("InstallReferrerClient", "Service was bonded successfully.");
                return;
            }
            b.a.a.b.a.b("InstallReferrerClient", "Connection to service is blocked.");
            this.f2118a = 0;
            cVar.a(1);
        }
    }

    public boolean g() {
        return (this.f2118a != 2 || this.f2120c == null || this.f2121d == null) ? false : true;
    }
}
