package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.os.j;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.util.m;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.n;
import com.google.firebase.components.t;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final Object i = new Object();
    private static final Executor j = new d();
    static final Map<String, c> k = new a.e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f8036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f8037d;
    private final t<com.google.firebase.p.a> g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f8038e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f8039f = new AtomicBoolean();
    private final List<b> h = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface b {
        void a(boolean z);
    }

    /* JADX INFO: renamed from: com.google.firebase.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    private static class C0235c implements com.google.android.gms.common.api.internal.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference<C0235c> f8040a = new AtomicReference<>();

        private C0235c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (m.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f8040a.get() == null) {
                    C0235c c0235c = new C0235c();
                    if (f8040a.compareAndSet(null, c0235c)) {
                        com.google.android.gms.common.api.internal.c.c(application);
                        com.google.android.gms.common.api.internal.c.b().a(c0235c);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.c.a
        public void a(boolean z) {
            synchronized (c.i) {
                for (c cVar : new ArrayList(c.k.values())) {
                    if (cVar.f8038e.get()) {
                        cVar.w(z);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    private static class d implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Handler f8041a = new Handler(Looper.getMainLooper());

        private d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f8041a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(24)
    private static class e extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference<e> f8042b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f8043a;

        public e(Context context) {
            this.f8043a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f8042b.get() == null) {
                e eVar = new e(context);
                if (f8042b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f8043a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (c.i) {
                Iterator<c> it = c.k.values().iterator();
                while (it.hasNext()) {
                    it.next().o();
                }
            }
            c();
        }
    }

    protected c(Context context, String str, i iVar) {
        new CopyOnWriteArrayList();
        p.k(context);
        this.f8034a = context;
        p.g(str);
        this.f8035b = str;
        p.k(iVar);
        this.f8036c = iVar;
        List<com.google.firebase.o.b<com.google.firebase.components.i>> listA = com.google.firebase.components.g.b(context, ComponentDiscoveryService.class).a();
        n.b bVarE = n.e(j);
        bVarE.c(listA);
        bVarE.b(new FirebaseCommonRegistrar());
        bVarE.a(com.google.firebase.components.d.n(context, Context.class, new Class[0]));
        bVarE.a(com.google.firebase.components.d.n(this, c.class, new Class[0]));
        bVarE.a(com.google.firebase.components.d.n(iVar, i.class, new Class[0]));
        this.f8037d = bVarE.d();
        this.g = new t<>(com.google.firebase.b.a(this, context));
    }

    private void f() {
        p.o(!this.f8039f.get(), "FirebaseApp was deleted");
    }

    private static List<String> h() {
        ArrayList arrayList = new ArrayList();
        synchronized (i) {
            Iterator<c> it = k.values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().l());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static c j() {
        c cVar;
        synchronized (i) {
            cVar = k.get("[DEFAULT]");
            if (cVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + com.google.android.gms.common.util.n.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cVar;
    }

    public static c k(String str) {
        c cVar;
        String str2;
        synchronized (i) {
            cVar = k.get(v(str));
            if (cVar == null) {
                List<String> listH = h();
                if (listH.isEmpty()) {
                    str2 = BuildConfig.FLAVOR;
                } else {
                    str2 = "Available app names: " + TextUtils.join(", ", listH);
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!j.a(this.f8034a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            e.b(this.f8034a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.f8037d.h(t());
    }

    public static c p(Context context) {
        synchronized (i) {
            if (k.containsKey("[DEFAULT]")) {
                return j();
            }
            i iVarA = i.a(context);
            if (iVarA == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return q(context, iVarA);
        }
    }

    public static c q(Context context, i iVar) {
        return r(context, iVar, "[DEFAULT]");
    }

    public static c r(Context context, i iVar, String str) {
        c cVar;
        C0235c.c(context);
        String strV = v(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (i) {
            Map<String, c> map = k;
            p.o(!map.containsKey(strV), "FirebaseApp name " + strV + " already exists!");
            p.l(context, "Application context cannot be null.");
            cVar = new c(context, strV, iVar);
            map.put(strV, cVar);
        }
        cVar.o();
        return cVar;
    }

    static /* synthetic */ com.google.firebase.p.a u(c cVar, Context context) {
        return new com.google.firebase.p.a(context, cVar.n(), (com.google.firebase.m.c) cVar.f8037d.a(com.google.firebase.m.c.class));
    }

    private static String v(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<b> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    public void e(b bVar) {
        f();
        if (this.f8038e.get() && com.google.android.gms.common.api.internal.c.b().d()) {
            bVar.a(true);
        }
        this.h.add(bVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f8035b.equals(((c) obj).l());
        }
        return false;
    }

    public <T> T g(Class<T> cls) {
        f();
        return (T) this.f8037d.a(cls);
    }

    public int hashCode() {
        return this.f8035b.hashCode();
    }

    public Context i() {
        f();
        return this.f8034a;
    }

    public String l() {
        f();
        return this.f8035b;
    }

    public i m() {
        f();
        return this.f8036c;
    }

    public String n() {
        return com.google.android.gms.common.util.c.e(l().getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.e(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        f();
        return this.g.get().b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        com.google.android.gms.common.internal.n.a aVarD = com.google.android.gms.common.internal.n.d(this);
        aVarD.a("name", this.f8035b);
        aVarD.a("options", this.f8036c);
        return aVarD.toString();
    }
}
