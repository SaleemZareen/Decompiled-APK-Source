package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BiometricViewModel.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f1280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BiometricPrompt.a f1281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BiometricPrompt.d f1282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BiometricPrompt.c f1283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.biometric.a f1284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f1285f;
    private DialogInterface.OnClickListener g;
    private CharSequence h;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private androidx.lifecycle.p<BiometricPrompt.b> o;
    private androidx.lifecycle.p<androidx.biometric.c> p;
    private androidx.lifecycle.p<CharSequence> q;
    private androidx.lifecycle.p<Boolean> r;
    private androidx.lifecycle.p<Boolean> s;
    private androidx.lifecycle.p<Boolean> u;
    private androidx.lifecycle.p<Integer> w;
    private androidx.lifecycle.p<CharSequence> x;
    private int i = 0;
    private boolean t = true;
    private int v = 0;

    /* JADX INFO: compiled from: BiometricViewModel.java */
    class a extends BiometricPrompt.a {
        a(f fVar) {
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static final class b extends androidx.biometric.a.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f1286a;

        b(f fVar) {
            this.f1286a = new WeakReference<>(fVar);
        }

        @Override // androidx.biometric.a.d
        void a(int i, CharSequence charSequence) {
            if (this.f1286a.get() == null || this.f1286a.get().w() || !this.f1286a.get().u()) {
                return;
            }
            this.f1286a.get().E(new androidx.biometric.c(i, charSequence));
        }

        @Override // androidx.biometric.a.d
        void b() {
            if (this.f1286a.get() == null || !this.f1286a.get().u()) {
                return;
            }
            this.f1286a.get().F(true);
        }

        @Override // androidx.biometric.a.d
        void c(CharSequence charSequence) {
            if (this.f1286a.get() != null) {
                this.f1286a.get().G(charSequence);
            }
        }

        @Override // androidx.biometric.a.d
        void d(BiometricPrompt.b bVar) {
            if (this.f1286a.get() == null || !this.f1286a.get().u()) {
                return;
            }
            if (bVar.a() == -1) {
                bVar = new BiometricPrompt.b(bVar.b(), this.f1286a.get().o());
            }
            this.f1286a.get().H(bVar);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f1287a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f1287a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: BiometricViewModel.java */
    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final WeakReference<f> f1288f;

        d(f fVar) {
            this.f1288f = new WeakReference<>(fVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.f1288f.get() != null) {
                this.f1288f.get().W(true);
            }
        }
    }

    private static <T> void a0(androidx.lifecycle.p<T> pVar, T t) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            pVar.l(t);
        } else {
            pVar.j(t);
        }
    }

    boolean A() {
        return this.n;
    }

    LiveData<Boolean> B() {
        if (this.s == null) {
            this.s = new androidx.lifecycle.p<>();
        }
        return this.s;
    }

    boolean C() {
        return this.j;
    }

    void D() {
        this.f1281b = null;
    }

    void E(androidx.biometric.c cVar) {
        if (this.p == null) {
            this.p = new androidx.lifecycle.p<>();
        }
        a0(this.p, cVar);
    }

    void F(boolean z) {
        if (this.r == null) {
            this.r = new androidx.lifecycle.p<>();
        }
        a0(this.r, Boolean.valueOf(z));
    }

    void G(CharSequence charSequence) {
        if (this.q == null) {
            this.q = new androidx.lifecycle.p<>();
        }
        a0(this.q, charSequence);
    }

    void H(BiometricPrompt.b bVar) {
        if (this.o == null) {
            this.o = new androidx.lifecycle.p<>();
        }
        a0(this.o, bVar);
    }

    void I(boolean z) {
        this.k = z;
    }

    void J(int i) {
        this.i = i;
    }

    void K(androidx.fragment.app.c cVar) {
        new WeakReference(cVar);
    }

    void L(BiometricPrompt.a aVar) {
        this.f1281b = aVar;
    }

    void M(Executor executor) {
        this.f1280a = executor;
    }

    void N(boolean z) {
        this.l = z;
    }

    void O(BiometricPrompt.c cVar) {
        this.f1283d = cVar;
    }

    void P(boolean z) {
        this.m = z;
    }

    void Q(boolean z) {
        if (this.u == null) {
            this.u = new androidx.lifecycle.p<>();
        }
        a0(this.u, Boolean.valueOf(z));
    }

    void R(boolean z) {
        this.t = z;
    }

    void S(CharSequence charSequence) {
        if (this.x == null) {
            this.x = new androidx.lifecycle.p<>();
        }
        a0(this.x, charSequence);
    }

    void T(int i) {
        this.v = i;
    }

    void U(int i) {
        if (this.w == null) {
            this.w = new androidx.lifecycle.p<>();
        }
        a0(this.w, Integer.valueOf(i));
    }

    void V(boolean z) {
        this.n = z;
    }

    void W(boolean z) {
        if (this.s == null) {
            this.s = new androidx.lifecycle.p<>();
        }
        a0(this.s, Boolean.valueOf(z));
    }

    void X(CharSequence charSequence) {
        this.h = charSequence;
    }

    void Y(BiometricPrompt.d dVar) {
        this.f1282c = dVar;
    }

    void Z(boolean z) {
        this.j = z;
    }

    int a() {
        BiometricPrompt.d dVar = this.f1282c;
        if (dVar != null) {
            return androidx.biometric.b.b(dVar, this.f1283d);
        }
        return 0;
    }

    androidx.biometric.a b() {
        if (this.f1284e == null) {
            this.f1284e = new androidx.biometric.a(new b(this));
        }
        return this.f1284e;
    }

    androidx.lifecycle.p<androidx.biometric.c> c() {
        if (this.p == null) {
            this.p = new androidx.lifecycle.p<>();
        }
        return this.p;
    }

    LiveData<CharSequence> d() {
        if (this.q == null) {
            this.q = new androidx.lifecycle.p<>();
        }
        return this.q;
    }

    LiveData<BiometricPrompt.b> e() {
        if (this.o == null) {
            this.o = new androidx.lifecycle.p<>();
        }
        return this.o;
    }

    int f() {
        return this.i;
    }

    g g() {
        if (this.f1285f == null) {
            this.f1285f = new g();
        }
        return this.f1285f;
    }

    BiometricPrompt.a h() {
        if (this.f1281b == null) {
            this.f1281b = new a(this);
        }
        return this.f1281b;
    }

    Executor i() {
        Executor executor = this.f1280a;
        return executor != null ? executor : new c();
    }

    BiometricPrompt.c j() {
        return this.f1283d;
    }

    CharSequence k() {
        BiometricPrompt.d dVar = this.f1282c;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    LiveData<CharSequence> l() {
        if (this.x == null) {
            this.x = new androidx.lifecycle.p<>();
        }
        return this.x;
    }

    int m() {
        return this.v;
    }

    LiveData<Integer> n() {
        if (this.w == null) {
            this.w = new androidx.lifecycle.p<>();
        }
        return this.w;
    }

    int o() {
        int iA = a();
        return (!androidx.biometric.b.d(iA) || androidx.biometric.b.c(iA)) ? -1 : 2;
    }

    DialogInterface.OnClickListener p() {
        if (this.g == null) {
            this.g = new d(this);
        }
        return this.g;
    }

    CharSequence q() {
        CharSequence charSequence = this.h;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f1282c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    CharSequence r() {
        BiometricPrompt.d dVar = this.f1282c;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    CharSequence s() {
        BiometricPrompt.d dVar = this.f1282c;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    LiveData<Boolean> t() {
        if (this.r == null) {
            this.r = new androidx.lifecycle.p<>();
        }
        return this.r;
    }

    boolean u() {
        return this.k;
    }

    boolean v() {
        BiometricPrompt.d dVar = this.f1282c;
        return dVar == null || dVar.f();
    }

    boolean w() {
        return this.l;
    }

    boolean x() {
        return this.m;
    }

    LiveData<Boolean> y() {
        if (this.u == null) {
            this.u = new androidx.lifecycle.p<>();
        }
        return this.u;
    }

    boolean z() {
        return this.t;
    }
}
