package com.google.android.gms.internal.drive;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import com.google.android.gms.drive.DriveId;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class s extends com.google.android.gms.common.internal.f<r0> {
    private final String G;
    private final Bundle H;
    protected final boolean I;
    private volatile DriveId J;
    private volatile boolean K;
    private final Map<DriveId, Map<Object, Object>> L;
    private final Map<Object, Object> M;
    private final Map<DriveId, Map<Object, Object>> N;
    private final Map<DriveId, Map<Object, Object>> O;

    public s(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar, Bundle bundle) {
        super(context, looper, 11, dVar, bVar, cVar);
        this.K = false;
        this.L = new HashMap();
        this.M = new HashMap();
        this.N = new HashMap();
        this.O = new HashMap();
        this.G = dVar.f();
        this.H = bundle;
        Intent intent = new Intent("com.google.android.gms.drive.events.HANDLE_EVENT");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        int size = listQueryIntentServices.size();
        if (size == 0) {
            this.I = false;
            return;
        }
        if (size != 1) {
            String action = intent.getAction();
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 72);
            sb.append("AndroidManifest.xml can only define one service that handles the ");
            sb.append(action);
            sb.append(" action");
            throw new IllegalStateException(sb.toString());
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        if (serviceInfo.exported) {
            this.I = true;
            return;
        }
        String str = serviceInfo.name;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 60);
        sb2.append("Drive event service ");
        sb2.append(str);
        sb2.append(" must be exported in AndroidManifest.xml");
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Bundle G() {
        String packageName = E().getPackageName();
        com.google.android.gms.common.internal.p.k(packageName);
        com.google.android.gms.common.internal.p.n(!p0().d().isEmpty());
        Bundle bundle = new Bundle();
        if (!packageName.equals(this.G)) {
            bundle.putString("proxy_package_name", this.G);
        }
        bundle.putAll(this.H);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String K() {
        return "com.google.android.gms.drive.internal.IDriveService";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String L() {
        return "com.google.android.gms.drive.ApiService.START";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final void T(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (bundle != null) {
            bundle.setClassLoader(s.class.getClassLoader());
            this.J = (DriveId) bundle.getParcelable("com.google.android.gms.drive.root_id");
            this.K = true;
        }
        super.T(i, iBinder, bundle, i2);
    }

    @Override // com.google.android.gms.common.internal.c
    public final boolean U() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int k() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final void s() {
        if (a()) {
            try {
                ((r0) J()).H0(new zzad());
            } catch (RemoteException unused) {
            }
        }
        super.s();
        synchronized (this.L) {
            this.L.clear();
        }
        synchronized (this.M) {
            this.M.clear();
        }
        synchronized (this.N) {
            this.N.clear();
        }
        synchronized (this.O) {
            this.O.clear();
        }
    }

    public final DriveId s0() {
        return this.J;
    }

    public final boolean t0() {
        return this.K;
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final boolean u() {
        return (E().getPackageName().equals(this.G) && com.google.android.gms.common.util.p.a(E(), Process.myUid())) ? false : true;
    }

    public final boolean u0() {
        return this.I;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final /* synthetic */ IInterface y(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.drive.internal.IDriveService");
        return iInterfaceQueryLocalInterface instanceof r0 ? (r0) iInterfaceQueryLocalInterface : new s0(iBinder);
    }
}
