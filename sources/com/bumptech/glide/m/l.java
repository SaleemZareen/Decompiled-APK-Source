package com.bumptech.glide.m;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.s;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RequestManagerRetriever.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f3571f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.i f3572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<FragmentManager, k> f3573b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<androidx.fragment.app.l, o> f3574c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f3575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f3576e;

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.m.l.b
        public com.bumptech.glide.i a(com.bumptech.glide.c cVar, h hVar, m mVar, Context context) {
            return new com.bumptech.glide.i(cVar, hVar, mVar, context);
        }
    }

    /* JADX INFO: compiled from: RequestManagerRetriever.java */
    public interface b {
        com.bumptech.glide.i a(com.bumptech.glide.c cVar, h hVar, m mVar, Context context);
    }

    public l(b bVar) {
        new a.e.a();
        new a.e.a();
        new Bundle();
        this.f3576e = bVar == null ? f3571f : bVar;
        this.f3575d = new Handler(Looper.getMainLooper(), this);
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17 && activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @Deprecated
    private com.bumptech.glide.i b(Context context, FragmentManager fragmentManager, Fragment fragment, boolean z) {
        k kVarH = h(fragmentManager, fragment, z);
        com.bumptech.glide.i iVarD = kVarH.d();
        if (iVarD != null) {
            return iVarD;
        }
        com.bumptech.glide.i iVarA = this.f3576e.a(com.bumptech.glide.c.c(context), kVarH.b(), kVarH.e(), context);
        kVarH.i(iVarA);
        return iVarA;
    }

    private com.bumptech.glide.i f(Context context) {
        if (this.f3572a == null) {
            synchronized (this) {
                if (this.f3572a == null) {
                    this.f3572a = this.f3576e.a(com.bumptech.glide.c.c(context.getApplicationContext()), new com.bumptech.glide.m.b(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.f3572a;
    }

    private k h(FragmentManager fragmentManager, Fragment fragment, boolean z) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null && (kVar = this.f3573b.get(fragmentManager)) == null) {
            kVar = new k();
            kVar.h(fragment);
            if (z) {
                kVar.b().d();
            }
            this.f3573b.put(fragmentManager, kVar);
            fragmentManager.beginTransaction().add(kVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f3575d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar;
    }

    private o j(androidx.fragment.app.l lVar, androidx.fragment.app.Fragment fragment, boolean z) {
        o oVar = (o) lVar.Z("com.bumptech.glide.manager");
        if (oVar == null && (oVar = this.f3574c.get(lVar)) == null) {
            oVar = new o();
            oVar.H(fragment);
            if (z) {
                oVar.B().d();
            }
            this.f3574c.put(lVar, oVar);
            s sVarJ = lVar.j();
            sVarJ.f(oVar, "com.bumptech.glide.manager");
            sVarJ.k();
            this.f3575d.obtainMessage(2, lVar).sendToTarget();
        }
        return oVar;
    }

    private static boolean k(Activity activity) {
        return !activity.isFinishing();
    }

    private com.bumptech.glide.i l(Context context, androidx.fragment.app.l lVar, androidx.fragment.app.Fragment fragment, boolean z) {
        o oVarJ = j(lVar, fragment, z);
        com.bumptech.glide.i iVarD = oVarJ.D();
        if (iVarD != null) {
            return iVarD;
        }
        com.bumptech.glide.i iVarA = this.f3576e.a(com.bumptech.glide.c.c(context), oVarJ.B(), oVarJ.E(), context);
        oVarJ.I(iVarA);
        return iVarA;
    }

    public com.bumptech.glide.i c(Activity activity) {
        if (com.bumptech.glide.r.k.o()) {
            return d(activity.getApplicationContext());
        }
        a(activity);
        return b(activity, activity.getFragmentManager(), null, k(activity));
    }

    public com.bumptech.glide.i d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (com.bumptech.glide.r.k.p() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.c) {
                return e((androidx.fragment.app.c) context);
            }
            if (context instanceof Activity) {
                return c((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                return d(((ContextWrapper) context).getBaseContext());
            }
        }
        return f(context);
    }

    public com.bumptech.glide.i e(androidx.fragment.app.c cVar) {
        if (com.bumptech.glide.r.k.o()) {
            return d(cVar.getApplicationContext());
        }
        a(cVar);
        return l(cVar, cVar.getSupportFragmentManager(), null, k(cVar));
    }

    @Deprecated
    k g(Activity activity) {
        return h(activity.getFragmentManager(), null, k(activity));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Object objRemove;
        Object obj2;
        int i = message.what;
        Object obj3 = null;
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                z = false;
                obj2 = null;
            } else {
                obj = (androidx.fragment.app.l) message.obj;
                objRemove = this.f3574c.remove(obj);
            }
            if (z && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z;
        }
        obj = (FragmentManager) message.obj;
        objRemove = this.f3573b.remove(obj);
        Object obj4 = obj;
        obj3 = objRemove;
        obj2 = obj4;
        if (z) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z;
    }

    o i(androidx.fragment.app.c cVar) {
        return j(cVar.getSupportFragmentManager(), null, k(cVar));
    }
}
