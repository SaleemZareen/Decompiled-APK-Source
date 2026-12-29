package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Http2Connection.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Closeable {
    private static final ExecutorService D = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), e.m0.e.H("OkHttp Http2Connection", true));
    final okhttp3.internal.http2.i A;
    final l B;
    final Set<Integer> C;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f12344f;
    final j g;
    final String i;
    int j;
    int k;
    private boolean l;
    private final ScheduledExecutorService m;
    private final ExecutorService n;
    final okhttp3.internal.http2.k o;
    long w;
    final okhttp3.internal.http2.l y;
    final Socket z;
    final Map<Integer, okhttp3.internal.http2.h> h = new LinkedHashMap();
    private long p = 0;
    private long q = 0;
    private long r = 0;
    private long s = 0;
    private long t = 0;
    private long u = 0;
    long v = 0;
    okhttp3.internal.http2.l x = new okhttp3.internal.http2.l();

    /* JADX INFO: compiled from: Http2Connection.java */
    class a extends e.m0.d {
        final /* synthetic */ int g;
        final /* synthetic */ okhttp3.internal.http2.a h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i, okhttp3.internal.http2.a aVar) {
            super(str, objArr);
            this.g = i;
            this.h = aVar;
        }

        @Override // e.m0.d
        public void k() {
            try {
                e.this.b0(this.g, this.h);
            } catch (IOException e2) {
                e.this.p(e2);
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class b extends e.m0.d {
        final /* synthetic */ int g;
        final /* synthetic */ long h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.g = i;
            this.h = j;
        }

        @Override // e.m0.d
        public void k() {
            try {
                e.this.A.p(this.g, this.h);
            } catch (IOException e2) {
                e.this.p(e2);
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class c extends e.m0.d {
        c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // e.m0.d
        public void k() {
            e.this.a0(false, 2, 0);
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class d extends e.m0.d {
        final /* synthetic */ int g;
        final /* synthetic */ List h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.g = i;
            this.h = list;
        }

        @Override // e.m0.d
        public void k() {
            if (e.this.o.a(this.g, this.h)) {
                try {
                    e.this.A.n(this.g, okhttp3.internal.http2.a.CANCEL);
                    synchronized (e.this) {
                        try {
                            e.this.C.remove(Integer.valueOf(this.g));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http2Connection.java */
    class C0357e extends e.m0.d {
        final /* synthetic */ int g;
        final /* synthetic */ List h;
        final /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0357e(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.g = i;
            this.h = list;
            this.i = z;
        }

        @Override // e.m0.d
        public void k() {
            boolean zB = e.this.o.b(this.g, this.h, this.i);
            if (zB) {
                try {
                    e.this.A.n(this.g, okhttp3.internal.http2.a.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (zB || this.i) {
                synchronized (e.this) {
                    try {
                        e.this.C.remove(Integer.valueOf(this.g));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class f extends e.m0.d {
        final /* synthetic */ int g;
        final /* synthetic */ f.c h;
        final /* synthetic */ int i;
        final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i, f.c cVar, int i2, boolean z) {
            super(str, objArr);
            this.g = i;
            this.h = cVar;
            this.i = i2;
            this.j = z;
        }

        @Override // e.m0.d
        public void k() {
            try {
                boolean zD = e.this.o.d(this.g, this.h, this.i, this.j);
                if (zD) {
                    e.this.A.n(this.g, okhttp3.internal.http2.a.CANCEL);
                }
                if (zD || this.j) {
                    synchronized (e.this) {
                        e.this.C.remove(Integer.valueOf(this.g));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class g extends e.m0.d {
        final /* synthetic */ int g;
        final /* synthetic */ okhttp3.internal.http2.a h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Object[] objArr, int i, okhttp3.internal.http2.a aVar) {
            super(str, objArr);
            this.g = i;
            this.h = aVar;
        }

        @Override // e.m0.d
        public void k() {
            e.this.o.c(this.g, this.h);
            synchronized (e.this) {
                e.this.C.remove(Integer.valueOf(this.g));
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Socket f12345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f12346b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        f.e f12347c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        f.d f12348d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        j f12349e = j.f12351a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        okhttp3.internal.http2.k f12350f = okhttp3.internal.http2.k.f12376a;
        boolean g;
        int h;

        public h(boolean z) {
            this.g = z;
        }

        public e a() {
            return new e(this);
        }

        public h b(j jVar) {
            this.f12349e = jVar;
            return this;
        }

        public h c(int i) {
            this.h = i;
            return this;
        }

        public h d(Socket socket, String str, f.e eVar, f.d dVar) {
            this.f12345a = socket;
            this.f12346b = str;
            this.f12347c = eVar;
            this.f12348d = dVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    final class i extends e.m0.d {
        i() {
            super("OkHttp %s ping", e.this.i);
        }

        @Override // e.m0.d
        public void k() {
            boolean z;
            synchronized (e.this) {
                if (e.this.q < e.this.p) {
                    z = true;
                } else {
                    e.g(e.this);
                    z = false;
                }
            }
            if (z) {
                e.this.p(null);
            } else {
                e.this.a0(false, 1, 0);
            }
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    public static abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f12351a = new a();

        /* JADX INFO: compiled from: Http2Connection.java */
        class a extends j {
            a() {
            }

            @Override // okhttp3.internal.http2.e.j
            public void b(okhttp3.internal.http2.h hVar) throws IOException {
                hVar.d(okhttp3.internal.http2.a.REFUSED_STREAM, null);
            }
        }

        public void a(e eVar) {
        }

        public abstract void b(okhttp3.internal.http2.h hVar) throws IOException;
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    final class k extends e.m0.d {
        final boolean g;
        final int h;
        final int i;

        k(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", e.this.i, Integer.valueOf(i), Integer.valueOf(i2));
            this.g = z;
            this.h = i;
            this.i = i2;
        }

        @Override // e.m0.d
        public void k() {
            e.this.a0(this.g, this.h, this.i);
        }
    }

    /* JADX INFO: compiled from: Http2Connection.java */
    class l extends e.m0.d implements okhttp3.internal.http2.g.b {
        final okhttp3.internal.http2.g g;

        /* JADX INFO: compiled from: Http2Connection.java */
        class a extends e.m0.d {
            final /* synthetic */ okhttp3.internal.http2.h g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, okhttp3.internal.http2.h hVar) {
                super(str, objArr);
                this.g = hVar;
            }

            @Override // e.m0.d
            public void k() {
                try {
                    e.this.g.b(this.g);
                } catch (IOException e2) {
                    e.m0.j.f.l().s(4, "Http2Connection.Listener failure for " + e.this.i, e2);
                    try {
                        this.g.d(okhttp3.internal.http2.a.PROTOCOL_ERROR, e2);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Http2Connection.java */
        class b extends e.m0.d {
            final /* synthetic */ boolean g;
            final /* synthetic */ okhttp3.internal.http2.l h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, Object[] objArr, boolean z, okhttp3.internal.http2.l lVar) {
                super(str, objArr);
                this.g = z;
                this.h = lVar;
            }

            @Override // e.m0.d
            public void k() {
                l.this.l(this.g, this.h);
            }
        }

        /* JADX INFO: compiled from: Http2Connection.java */
        class c extends e.m0.d {
            c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // e.m0.d
            public void k() {
                e eVar = e.this;
                eVar.g.a(eVar);
            }
        }

        l(okhttp3.internal.http2.g gVar) {
            super("OkHttp %s", e.this.i);
            this.g = gVar;
        }

        @Override // okhttp3.internal.http2.g.b
        public void a() {
        }

        @Override // okhttp3.internal.http2.g.b
        public void b(boolean z, okhttp3.internal.http2.l lVar) {
            try {
                e.this.m.execute(new b("OkHttp %s ACK Settings", new Object[]{e.this.i}, z, lVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.g.b
        public void c(boolean z, int i, f.e eVar, int i2) throws IOException {
            if (e.this.M(i)) {
                e.this.D(i, eVar, i2, z);
                return;
            }
            okhttp3.internal.http2.h hVarS = e.this.s(i);
            if (hVarS == null) {
                e.this.c0(i, okhttp3.internal.http2.a.PROTOCOL_ERROR);
                long j = i2;
                e.this.T(j);
                eVar.skip(j);
                return;
            }
            hVarS.m(eVar, i2);
            if (z) {
                hVarS.n(e.m0.e.f11471c, true);
            }
        }

        @Override // okhttp3.internal.http2.g.b
        public void d(boolean z, int i, int i2) {
            if (!z) {
                try {
                    e.this.m.execute(e.this.new k(true, i, i2));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (e.this) {
                try {
                    if (i == 1) {
                        e.d(e.this);
                    } else if (i == 2) {
                        e.m(e.this);
                    } else if (i == 3) {
                        e.n(e.this);
                        e.this.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.g.b
        public void e(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.g.b
        public void f(int i, okhttp3.internal.http2.a aVar) {
            if (e.this.M(i)) {
                e.this.K(i, aVar);
                return;
            }
            okhttp3.internal.http2.h hVarN = e.this.N(i);
            if (hVarN != null) {
                hVarN.o(aVar);
            }
        }

        @Override // okhttp3.internal.http2.g.b
        public void g(boolean z, int i, int i2, List<okhttp3.internal.http2.b> list) {
            if (e.this.M(i)) {
                e.this.F(i, list, z);
                return;
            }
            synchronized (e.this) {
                okhttp3.internal.http2.h hVarS = e.this.s(i);
                if (hVarS != null) {
                    hVarS.n(e.m0.e.J(list), z);
                    return;
                }
                if (e.this.l) {
                    return;
                }
                e eVar = e.this;
                if (i <= eVar.j) {
                    return;
                }
                if (i % 2 == eVar.k % 2) {
                    return;
                }
                okhttp3.internal.http2.h hVar = new okhttp3.internal.http2.h(i, e.this, false, z, e.m0.e.J(list));
                e eVar2 = e.this;
                eVar2.j = i;
                eVar2.h.put(Integer.valueOf(i), hVar);
                e.D.execute(new a("OkHttp %s stream %d", new Object[]{e.this.i, Integer.valueOf(i)}, hVar));
            }
        }

        @Override // okhttp3.internal.http2.g.b
        public void h(int i, long j) {
            if (i == 0) {
                synchronized (e.this) {
                    e eVar = e.this;
                    eVar.w += j;
                    eVar.notifyAll();
                }
                return;
            }
            okhttp3.internal.http2.h hVarS = e.this.s(i);
            if (hVarS != null) {
                synchronized (hVarS) {
                    hVarS.a(j);
                }
            }
        }

        @Override // okhttp3.internal.http2.g.b
        public void i(int i, int i2, List<okhttp3.internal.http2.b> list) {
            e.this.I(i2, list);
        }

        @Override // okhttp3.internal.http2.g.b
        public void j(int i, okhttp3.internal.http2.a aVar, f.f fVar) {
            okhttp3.internal.http2.h[] hVarArr;
            fVar.O();
            synchronized (e.this) {
                hVarArr = (okhttp3.internal.http2.h[]) e.this.h.values().toArray(new okhttp3.internal.http2.h[e.this.h.size()]);
                e.this.l = true;
            }
            for (okhttp3.internal.http2.h hVar : hVarArr) {
                if (hVar.g() > i && hVar.j()) {
                    hVar.o(okhttp3.internal.http2.a.REFUSED_STREAM);
                    e.this.N(hVar.g());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.a] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, okhttp3.internal.http2.g] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // e.m0.d
        protected void k() throws Throwable {
            okhttp3.internal.http2.a aVar;
            okhttp3.internal.http2.a aVar2 = okhttp3.internal.http2.a.INTERNAL_ERROR;
            IOException e2 = null;
            try {
                try {
                    this.g.d(this);
                    while (this.g.b(false, this)) {
                    }
                    okhttp3.internal.http2.a aVar3 = okhttp3.internal.http2.a.NO_ERROR;
                    try {
                        e.this.o(aVar3, okhttp3.internal.http2.a.CANCEL, null);
                        aVar = aVar3;
                    } catch (IOException e3) {
                        e2 = e3;
                        okhttp3.internal.http2.a aVar4 = okhttp3.internal.http2.a.PROTOCOL_ERROR;
                        e eVar = e.this;
                        eVar.o(aVar4, aVar4, e2);
                        aVar = eVar;
                    }
                } catch (Throwable th) {
                    th = th;
                    e.this.o(aVar, aVar2, e2);
                    e.m0.e.f(this.g);
                    throw th;
                }
            } catch (IOException e4) {
                e2 = e4;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVar2;
                e.this.o(aVar, aVar2, e2);
                e.m0.e.f(this.g);
                throw th;
            }
            aVar2 = this.g;
            e.m0.e.f(aVar2);
        }

        void l(boolean z, okhttp3.internal.http2.l lVar) {
            okhttp3.internal.http2.h[] hVarArr;
            long j;
            synchronized (e.this.A) {
                synchronized (e.this) {
                    int iD = e.this.y.d();
                    if (z) {
                        e.this.y.a();
                    }
                    e.this.y.h(lVar);
                    int iD2 = e.this.y.d();
                    hVarArr = null;
                    if (iD2 == -1 || iD2 == iD) {
                        j = 0;
                    } else {
                        j = iD2 - iD;
                        if (!e.this.h.isEmpty()) {
                            hVarArr = (okhttp3.internal.http2.h[]) e.this.h.values().toArray(new okhttp3.internal.http2.h[e.this.h.size()]);
                        }
                    }
                }
                try {
                    e eVar = e.this;
                    eVar.A.a(eVar.y);
                } catch (IOException e2) {
                    e.this.p(e2);
                }
            }
            if (hVarArr != null) {
                for (okhttp3.internal.http2.h hVar : hVarArr) {
                    synchronized (hVar) {
                        hVar.a(j);
                    }
                }
            }
            e.D.execute(new c("OkHttp %s settings", e.this.i));
        }
    }

    e(h hVar) {
        okhttp3.internal.http2.l lVar = new okhttp3.internal.http2.l();
        this.y = lVar;
        this.C = new LinkedHashSet();
        this.o = hVar.f12350f;
        boolean z = hVar.g;
        this.f12344f = z;
        this.g = hVar.f12349e;
        int i2 = z ? 1 : 2;
        this.k = i2;
        if (z) {
            this.k = i2 + 2;
        }
        if (z) {
            this.x.i(7, 16777216);
        }
        String str = hVar.f12346b;
        this.i = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, e.m0.e.H(e.m0.e.p("OkHttp %s Writer", str), false));
        this.m = scheduledThreadPoolExecutor;
        if (hVar.h != 0) {
            i iVar = new i();
            int i3 = hVar.h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, i3, i3, TimeUnit.MILLISECONDS);
        }
        this.n = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), e.m0.e.H(e.m0.e.p("OkHttp %s Push Observer", str), true));
        lVar.i(7, 65535);
        lVar.i(5, 16384);
        this.w = lVar.d();
        this.z = hVar.f12345a;
        this.A = new okhttp3.internal.http2.i(hVar.f12348d, z);
        this.B = new l(new okhttp3.internal.http2.g(hVar.f12347c, z));
    }

    private synchronized void E(e.m0.d dVar) {
        if (!this.l) {
            this.n.execute(dVar);
        }
    }

    static /* synthetic */ long d(e eVar) {
        long j2 = eVar.q;
        eVar.q = 1 + j2;
        return j2;
    }

    static /* synthetic */ long g(e eVar) {
        long j2 = eVar.p;
        eVar.p = 1 + j2;
        return j2;
    }

    static /* synthetic */ long m(e eVar) {
        long j2 = eVar.s;
        eVar.s = 1 + j2;
        return j2;
    }

    static /* synthetic */ long n(e eVar) {
        long j2 = eVar.t;
        eVar.t = 1 + j2;
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(IOException iOException) {
        okhttp3.internal.http2.a aVar = okhttp3.internal.http2.a.PROTOCOL_ERROR;
        o(aVar, aVar, iOException);
    }

    private okhttp3.internal.http2.h x(int i2, List<okhttp3.internal.http2.b> list, boolean z) throws IOException {
        int i3;
        okhttp3.internal.http2.h hVar;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.A) {
            synchronized (this) {
                if (this.k > 1073741823) {
                    Q(okhttp3.internal.http2.a.REFUSED_STREAM);
                }
                if (this.l) {
                    throw new ConnectionShutdownException();
                }
                i3 = this.k;
                this.k = i3 + 2;
                hVar = new okhttp3.internal.http2.h(i3, this, z3, false, null);
                z2 = !z || this.w == 0 || hVar.f12361b == 0;
                if (hVar.k()) {
                    this.h.put(Integer.valueOf(i3), hVar);
                }
            }
            if (i2 == 0) {
                this.A.i(z3, i3, list);
            } else {
                if (this.f12344f) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                }
                this.A.m(i2, i3, list);
            }
        }
        if (z2) {
            this.A.flush();
        }
        return hVar;
    }

    void D(int i2, f.e eVar, int i3, boolean z) throws IOException {
        f.c cVar = new f.c();
        long j2 = i3;
        eVar.z1(j2);
        eVar.a1(cVar, j2);
        if (cVar.P() == j2) {
            E(new f("OkHttp %s Push Data[%s]", new Object[]{this.i, Integer.valueOf(i2)}, i2, cVar, i3, z));
            return;
        }
        throw new IOException(cVar.P() + " != " + i3);
    }

    void F(int i2, List<okhttp3.internal.http2.b> list, boolean z) {
        try {
            E(new C0357e("OkHttp %s Push Headers[%s]", new Object[]{this.i, Integer.valueOf(i2)}, i2, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    void I(int i2, List<okhttp3.internal.http2.b> list) {
        synchronized (this) {
            if (this.C.contains(Integer.valueOf(i2))) {
                c0(i2, okhttp3.internal.http2.a.PROTOCOL_ERROR);
                return;
            }
            this.C.add(Integer.valueOf(i2));
            try {
                E(new d("OkHttp %s Push Request[%s]", new Object[]{this.i, Integer.valueOf(i2)}, i2, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void K(int i2, okhttp3.internal.http2.a aVar) {
        E(new g("OkHttp %s Push Reset[%s]", new Object[]{this.i, Integer.valueOf(i2)}, i2, aVar));
    }

    boolean M(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    synchronized okhttp3.internal.http2.h N(int i2) {
        okhttp3.internal.http2.h hVarRemove;
        hVarRemove = this.h.remove(Integer.valueOf(i2));
        notifyAll();
        return hVarRemove;
    }

    void P() {
        synchronized (this) {
            long j2 = this.s;
            long j3 = this.r;
            if (j2 < j3) {
                return;
            }
            this.r = j3 + 1;
            this.u = System.nanoTime() + 1000000000;
            try {
                this.m.execute(new c("OkHttp %s ping", this.i));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public void Q(okhttp3.internal.http2.a aVar) throws IOException {
        synchronized (this.A) {
            synchronized (this) {
                if (this.l) {
                    return;
                }
                this.l = true;
                this.A.h(this.j, aVar, e.m0.e.f11469a);
            }
        }
    }

    public void R() throws IOException {
        S(true);
    }

    void S(boolean z) throws IOException {
        if (z) {
            this.A.b();
            this.A.o(this.x);
            int iD = this.x.d();
            if (iD != 65535) {
                this.A.p(0, iD - 65535);
            }
        }
        new Thread(this.B).start();
    }

    synchronized void T(long j2) {
        long j3 = this.v + j2;
        this.v = j3;
        if (j3 >= this.x.d() / 2) {
            e0(0, this.v);
            this.v = 0L;
        }
    }

    public void V(int i2, boolean z, f.c cVar, long j2) throws IOException {
        long j3;
        int iMin;
        long j4;
        if (j2 == 0) {
            this.A.d(z, i2, cVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        j3 = this.w;
                        if (j3 <= 0) {
                            if (!this.h.containsKey(Integer.valueOf(i2))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j2, j3), this.A.j());
                j4 = iMin;
                this.w -= j4;
            }
            j2 -= j4;
            this.A.d(z && j2 == 0, i2, cVar, iMin);
        }
    }

    void W(int i2, boolean z, List<okhttp3.internal.http2.b> list) throws IOException {
        this.A.i(z, i2, list);
    }

    void a0(boolean z, int i2, int i3) {
        try {
            this.A.k(z, i2, i3);
        } catch (IOException e2) {
            p(e2);
        }
    }

    void b0(int i2, okhttp3.internal.http2.a aVar) throws IOException {
        this.A.n(i2, aVar);
    }

    void c0(int i2, okhttp3.internal.http2.a aVar) {
        try {
            this.m.execute(new a("OkHttp %s stream %d", new Object[]{this.i, Integer.valueOf(i2)}, i2, aVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        o(okhttp3.internal.http2.a.NO_ERROR, okhttp3.internal.http2.a.CANCEL, null);
    }

    void e0(int i2, long j2) {
        try {
            this.m.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.i, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void flush() throws IOException {
        this.A.flush();
    }

    void o(okhttp3.internal.http2.a aVar, okhttp3.internal.http2.a aVar2, IOException iOException) {
        try {
            Q(aVar);
        } catch (IOException unused) {
        }
        okhttp3.internal.http2.h[] hVarArr = null;
        synchronized (this) {
            if (!this.h.isEmpty()) {
                hVarArr = (okhttp3.internal.http2.h[]) this.h.values().toArray(new okhttp3.internal.http2.h[this.h.size()]);
                this.h.clear();
            }
        }
        if (hVarArr != null) {
            for (okhttp3.internal.http2.h hVar : hVarArr) {
                try {
                    hVar.d(aVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.A.close();
        } catch (IOException unused3) {
        }
        try {
            this.z.close();
        } catch (IOException unused4) {
        }
        this.m.shutdown();
        this.n.shutdown();
    }

    synchronized okhttp3.internal.http2.h s(int i2) {
        return this.h.get(Integer.valueOf(i2));
    }

    public synchronized boolean u(long j2) {
        if (this.l) {
            return false;
        }
        return this.s >= this.r || j2 < this.u;
    }

    public synchronized int v() {
        return this.y.e(Integer.MAX_VALUE);
    }

    public okhttp3.internal.http2.h y(List<okhttp3.internal.http2.b> list, boolean z) throws IOException {
        return x(0, list, z);
    }
}
