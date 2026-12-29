package a.k.a;

import a.k.a.b;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: DynamicAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T extends b<T>> implements a.k.a.a.b {
    public static final k m = new c("scaleX");
    public static final k n = new d("scaleY");
    public static final k o = new e("rotation");
    public static final k p = new f("rotationX");
    public static final k q = new g("rotationY");
    public static final k r = new a("alpha");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Object f550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final a.k.a.c f551e;
    private float j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f547a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f548b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f549c = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f552f = false;
    float g = Float.MAX_VALUE;
    float h = -Float.MAX_VALUE;
    private long i = 0;
    private final ArrayList<i> k = new ArrayList<>();
    private final ArrayList<j> l = new ArrayList<>();

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class a extends k {
        a(String str) {
            super(str, null);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getAlpha();
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f2) {
            view.setAlpha(f2);
        }
    }

    /* JADX INFO: renamed from: a.k.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class C0024b extends k {
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class c extends k {
        c(String str) {
            super(str, null);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleX();
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f2) {
            view.setScaleX(f2);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class d extends k {
        d(String str) {
            super(str, null);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getScaleY();
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f2) {
            view.setScaleY(f2);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class e extends k {
        e(String str) {
            super(str, null);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotation();
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f2) {
            view.setRotation(f2);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class f extends k {
        f(String str) {
            super(str, null);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationX();
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f2) {
            view.setRotationX(f2);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class g extends k {
        g(String str) {
            super(str, null);
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float a(View view) {
            return view.getRotationY();
        }

        @Override // a.k.a.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(View view, float f2) {
            view.setRotationY(f2);
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f554b;

        h() {
        }
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public interface i {
        void a(b bVar, boolean z, float f2, float f3);
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public interface j {
        void a(b bVar, float f2, float f3);
    }

    /* JADX INFO: compiled from: DynamicAnimation.java */
    public static abstract class k extends a.k.a.c<View> {
        /* synthetic */ k(String str, C0024b c0024b) {
            this(str);
        }

        private k(String str) {
            super(str);
        }
    }

    <K> b(K k2, a.k.a.c<K> cVar) {
        this.f550d = k2;
        this.f551e = cVar;
        if (cVar == o || cVar == p || cVar == q) {
            this.j = 0.1f;
            return;
        }
        if (cVar == r) {
            this.j = 0.00390625f;
        } else if (cVar == m || cVar == n) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    private void c(boolean z) {
        this.f552f = false;
        a.k.a.a.d().g(this);
        this.i = 0L;
        this.f549c = false;
        for (int i2 = 0; i2 < this.k.size(); i2++) {
            if (this.k.get(i2) != null) {
                this.k.get(i2).a(this, z, this.f548b, this.f547a);
            }
        }
        g(this.k);
    }

    private float d() {
        return this.f551e.a(this.f550d);
    }

    private static <T> void g(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void k() {
        if (this.f552f) {
            return;
        }
        this.f552f = true;
        if (!this.f549c) {
            this.f548b = d();
        }
        float f2 = this.f548b;
        if (f2 > this.g || f2 < this.h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        a.k.a.a.d().a(this, 0L);
    }

    @Override // a.k.a.a.b
    public boolean a(long j2) {
        long j3 = this.i;
        if (j3 == 0) {
            this.i = j2;
            h(this.f548b);
            return false;
        }
        this.i = j2;
        boolean zL = l(j2 - j3);
        float fMin = Math.min(this.f548b, this.g);
        this.f548b = fMin;
        float fMax = Math.max(fMin, this.h);
        this.f548b = fMax;
        h(fMax);
        if (zL) {
            c(false);
        }
        return zL;
    }

    public void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.f552f) {
            c(true);
        }
    }

    float e() {
        return this.j * 0.75f;
    }

    public boolean f() {
        return this.f552f;
    }

    void h(float f2) {
        this.f551e.b(this.f550d, f2);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            if (this.l.get(i2) != null) {
                this.l.get(i2).a(this, this.f548b, this.f547a);
            }
        }
        g(this.l);
    }

    public T i(float f2) {
        this.f548b = f2;
        this.f549c = true;
        return this;
    }

    public void j() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f552f) {
            return;
        }
        k();
    }

    abstract boolean l(long j2);
}
