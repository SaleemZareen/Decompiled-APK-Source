package a.o.a;

import a.e.h;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
class b extends a.o.a.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static boolean f581c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f583b;

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends p<D> implements a.o.b.b.InterfaceC0028b<D> {
        private final int k;
        private final Bundle l;
        private final a.o.b.b<D> m;
        private k n;
        private C0026b<D> o;
        private a.o.b.b<D> p;

        a(int i, Bundle bundle, a.o.b.b<D> bVar, a.o.b.b<D> bVar2) {
            this.k = i;
            this.l = bundle;
            this.m = bVar;
            this.p = bVar2;
            bVar.t(i, this);
        }

        @Override // a.o.b.b.InterfaceC0028b
        public void a(a.o.b.b<D> bVar, D d2) {
            if (b.f581c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                l(d2);
                return;
            }
            if (b.f581c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            j(d2);
        }

        @Override // androidx.lifecycle.LiveData
        protected void h() {
            if (b.f581c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.m.w();
        }

        @Override // androidx.lifecycle.LiveData
        protected void i() {
            if (b.f581c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.m.x();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void k(q<? super D> qVar) {
            super.k(qVar);
            this.n = null;
            this.o = null;
        }

        @Override // androidx.lifecycle.p, androidx.lifecycle.LiveData
        public void l(D d2) {
            super.l(d2);
            a.o.b.b<D> bVar = this.p;
            if (bVar != null) {
                bVar.u();
                this.p = null;
            }
        }

        a.o.b.b<D> m(boolean z) {
            if (b.f581c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.m.c();
            this.m.b();
            C0026b<D> c0026b = this.o;
            if (c0026b != null) {
                k(c0026b);
                if (z) {
                    c0026b.c();
                }
            }
            this.m.z(this);
            if ((c0026b == null || c0026b.b()) && !z) {
                return this.m;
            }
            this.m.u();
            return this.p;
        }

        public void n(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.k);
            printWriter.print(" mArgs=");
            printWriter.println(this.l);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.m);
            this.m.h(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.o != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.o);
                this.o.a(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(o().e(e()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(f());
        }

        a.o.b.b<D> o() {
            return this.m;
        }

        void p() {
            k kVar = this.n;
            C0026b<D> c0026b = this.o;
            if (kVar == null || c0026b == null) {
                return;
            }
            super.k(c0026b);
            g(kVar, c0026b);
        }

        a.o.b.b<D> q(k kVar, a.o.a.a.InterfaceC0025a<D> interfaceC0025a) {
            C0026b<D> c0026b = new C0026b<>(this.m, interfaceC0025a);
            g(kVar, c0026b);
            C0026b<D> c0026b2 = this.o;
            if (c0026b2 != null) {
                k(c0026b2);
            }
            this.n = kVar;
            this.o = c0026b;
            return this.m;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.k);
            sb.append(" : ");
            a.h.k.a.a(this.m, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a.o.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class C0026b<D> implements q<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.o.b.b<D> f584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a.o.a.a.InterfaceC0025a<D> f585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f586c = false;

        C0026b(a.o.b.b<D> bVar, a.o.a.a.InterfaceC0025a<D> interfaceC0025a) {
            this.f584a = bVar;
            this.f585b = interfaceC0025a;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f586c);
        }

        boolean b() {
            return this.f586c;
        }

        void c() {
            if (this.f586c) {
                if (b.f581c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f584a);
                }
                this.f585b.x(this.f584a);
            }
        }

        @Override // androidx.lifecycle.q
        public void onChanged(D d2) {
            if (b.f581c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f584a + ": " + this.f584a.e(d2));
            }
            this.f585b.m(this.f584a, d2);
            this.f586c = true;
        }

        public String toString() {
            return this.f585b.toString();
        }
    }

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class c extends w {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final x.b f587c = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h<a> f588a = new h<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f589b = false;

        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class a implements x.b {
            a() {
            }

            @Override // androidx.lifecycle.x.b
            public <T extends w> T create(Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        static c c(z zVar) {
            return (c) new x(zVar, f587c).a(c.class);
        }

        public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f588a.q() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.f588a.q(); i++) {
                    a aVarR = this.f588a.r(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f588a.l(i));
                    printWriter.print(": ");
                    printWriter.println(aVarR.toString());
                    aVarR.n(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void b() {
            this.f589b = false;
        }

        <D> a<D> d(int i) {
            return this.f588a.g(i);
        }

        boolean e() {
            return this.f589b;
        }

        void f() {
            int iQ = this.f588a.q();
            for (int i = 0; i < iQ; i++) {
                this.f588a.r(i).p();
            }
        }

        void g(int i, a aVar) {
            this.f588a.m(i, aVar);
        }

        void h() {
            this.f589b = true;
        }

        @Override // androidx.lifecycle.w
        protected void onCleared() {
            super.onCleared();
            int iQ = this.f588a.q();
            for (int i = 0; i < iQ; i++) {
                this.f588a.r(i).m(true);
            }
            this.f588a.c();
        }
    }

    b(k kVar, z zVar) {
        this.f582a = kVar;
        this.f583b = c.c(zVar);
    }

    private <D> a.o.b.b<D> e(int i, Bundle bundle, a.o.a.a.InterfaceC0025a<D> interfaceC0025a, a.o.b.b<D> bVar) {
        try {
            this.f583b.h();
            a.o.b.b<D> bVarN = interfaceC0025a.n(i, bundle);
            if (bVarN == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (bVarN.getClass().isMemberClass() && !Modifier.isStatic(bVarN.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + bVarN);
            }
            a aVar = new a(i, bundle, bVarN, bVar);
            if (f581c) {
                Log.v("LoaderManager", "  Created new loader " + aVar);
            }
            this.f583b.g(i, aVar);
            this.f583b.b();
            return aVar.q(this.f582a, interfaceC0025a);
        } catch (Throwable th) {
            this.f583b.b();
            throw th;
        }
    }

    @Override // a.o.a.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f583b.a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // a.o.a.a
    public <D> a.o.b.b<D> c(int i, Bundle bundle, a.o.a.a.InterfaceC0025a<D> interfaceC0025a) {
        if (this.f583b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarD = this.f583b.d(i);
        if (f581c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (aVarD == null) {
            return e(i, bundle, interfaceC0025a, null);
        }
        if (f581c) {
            Log.v("LoaderManager", "  Re-using existing loader " + aVarD);
        }
        return aVarD.q(this.f582a, interfaceC0025a);
    }

    @Override // a.o.a.a
    public void d() {
        this.f583b.f();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        a.h.k.a.a(this.f582a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
