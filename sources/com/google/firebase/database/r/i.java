package com.google.firebase.database.r;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PersistentConnectionImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements com.google.firebase.database.r.b.a, com.google.firebase.database.r.h {
    private static long C;
    private long A;
    private boolean B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.r.h.a f8651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.r.f f8652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8653c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8656f;
    private com.google.firebase.database.r.b g;
    private Map<Long, InterfaceC0261i> k;
    private List<k> l;
    private Map<Long, n> m;
    private Map<Long, l> n;
    private Map<o, m> o;
    private String p;
    private boolean q;
    private final com.google.firebase.database.r.d r;
    private final com.google.firebase.database.r.c s;
    private final ScheduledExecutorService t;
    private final com.google.firebase.database.t.c u;
    private final com.google.firebase.database.r.n.a v;
    private String w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashSet<String> f8654d = new HashSet<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f8655e = true;
    private j h = j.Disconnected;
    private long i = 0;
    private long j = 0;
    private long x = 0;
    private int y = 0;
    private ScheduledFuture<?> z = null;

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.z = null;
            if (i.this.T()) {
                i.this.i("connection_idle");
            } else {
                i.this.Q();
            }
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f8658f;

        /* JADX INFO: compiled from: PersistentConnectionImpl.java */
        class a implements com.google.firebase.database.r.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f8659a;

            a(long j) {
                this.f8659a = j;
            }

            @Override // com.google.firebase.database.r.c.a
            public void a(String str) {
                if (this.f8659a != i.this.x) {
                    i.this.u.b("Ignoring getToken error, because this was not the latest attempt.", new Object[0]);
                    return;
                }
                i.this.h = j.Disconnected;
                i.this.u.b("Error fetching token: " + str, new Object[0]);
                i.this.u0();
            }

            @Override // com.google.firebase.database.r.c.a
            public void b(String str) {
                if (this.f8659a != i.this.x) {
                    i.this.u.b("Ignoring getToken result, because this was not the latest attempt.", new Object[0]);
                } else if (i.this.h == j.GettingToken) {
                    i.this.u.b("Successfully fetched token, opening connection", new Object[0]);
                    i.this.b0(str);
                } else {
                    com.google.firebase.database.r.e.b(i.this.h == j.Disconnected, "Expected connection state disconnected, but was %s", i.this.h);
                    i.this.u.b("Not opening connection after token refresh, because connection was set to disconnected", new Object[0]);
                }
            }
        }

        b(boolean z) {
            this.f8658f = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.u.b("Trying to fetch auth token", new Object[0]);
            com.google.firebase.database.r.e.b(i.this.h == j.Disconnected, "Not in disconnected state: %s", i.this.h);
            i.this.h = j.GettingToken;
            i.r(i.this);
            i.this.s.a(this.f8658f, new a(i.this.x));
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class c implements InterfaceC0261i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.r.l f8661a;

        c(i iVar, com.google.firebase.database.r.l lVar) {
            this.f8661a = lVar;
        }

        @Override // com.google.firebase.database.r.i.InterfaceC0261i
        public void a(Map<String, Object> map) {
            String str = (String) map.get("s");
            String str2 = null;
            if (str.equals("ok")) {
                str = null;
            } else {
                str2 = (String) map.get("d");
            }
            com.google.firebase.database.r.l lVar = this.f8661a;
            if (lVar != null) {
                lVar.a(str, str2);
            }
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class d implements InterfaceC0261i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f8662a;

        d(boolean z) {
            this.f8662a = z;
        }

        @Override // com.google.firebase.database.r.i.InterfaceC0261i
        public void a(Map<String, Object> map) {
            i.this.h = j.Connected;
            String str = (String) map.get("s");
            if (str.equals("ok")) {
                i.this.y = 0;
                i.this.f8651a.b(true);
                if (this.f8662a) {
                    i.this.g0();
                    return;
                }
                return;
            }
            i.this.p = null;
            i.this.q = true;
            i.this.f8651a.b(false);
            String str2 = (String) map.get("d");
            i.this.u.b("Authentication failed: " + str + " (" + str2 + ")", new Object[0]);
            i.this.g.c();
            if (str.equals("invalid_token")) {
                i.w(i.this);
                if (i.this.y >= 3) {
                    i.this.v.d();
                    i.this.u.i("Provided authentication credentials are invalid. This usually indicates your FirebaseApp instance was not initialized correctly. Make sure your google-services.json file has the correct firebase_url and api_key. You can re-download google-services.json from https://console.firebase.google.com/.");
                }
            }
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class e implements InterfaceC0261i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f8665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n f8666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.database.r.l f8667d;

        e(String str, long j, n nVar, com.google.firebase.database.r.l lVar) {
            this.f8664a = str;
            this.f8665b = j;
            this.f8666c = nVar;
            this.f8667d = lVar;
        }

        @Override // com.google.firebase.database.r.i.InterfaceC0261i
        public void a(Map<String, Object> map) {
            if (i.this.u.f()) {
                i.this.u.b(this.f8664a + " response: " + map, new Object[0]);
            }
            if (((n) i.this.m.get(Long.valueOf(this.f8665b))) == this.f8666c) {
                i.this.m.remove(Long.valueOf(this.f8665b));
                if (this.f8667d != null) {
                    String str = (String) map.get("s");
                    if (str.equals("ok")) {
                        this.f8667d.a(null, null);
                    } else {
                        this.f8667d.a(str, (String) map.get("d"));
                    }
                }
            } else if (i.this.u.f()) {
                i.this.u.b("Ignoring on complete for put " + this.f8665b + " because it was removed already.", new Object[0]);
            }
            i.this.Q();
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class f implements InterfaceC0261i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Long f8669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f8670b;

        f(Long l, l lVar) {
            this.f8669a = l;
            this.f8670b = lVar;
        }

        @Override // com.google.firebase.database.r.i.InterfaceC0261i
        public void a(Map<String, Object> map) {
            if (((l) i.this.n.get(this.f8669a)) == this.f8670b) {
                i.this.n.remove(this.f8669a);
                this.f8670b.d().a(map);
            } else if (i.this.u.f()) {
                i.this.u.b("Ignoring on complete for get " + this.f8669a + " because it was removed already.", new Object[0]);
            }
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class g implements InterfaceC0261i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f8672a;

        g(m mVar) {
            this.f8672a = mVar;
        }

        @Override // com.google.firebase.database.r.i.InterfaceC0261i
        public void a(Map<String, Object> map) {
            String str = (String) map.get("s");
            if (str.equals("ok")) {
                Map map2 = (Map) map.get("d");
                if (map2.containsKey("w")) {
                    i.this.w0((List) map2.get("w"), this.f8672a.f8684b);
                }
            }
            if (((m) i.this.o.get(this.f8672a.d())) == this.f8672a) {
                if (str.equals("ok")) {
                    this.f8672a.f8683a.a(null, null);
                    return;
                }
                i.this.d0(this.f8672a.d());
                this.f8672a.f8683a.a(str, (String) map.get("d"));
            }
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    class h implements InterfaceC0261i {
        h() {
        }

        @Override // com.google.firebase.database.r.i.InterfaceC0261i
        public void a(Map<String, Object> map) {
            String str = (String) map.get("s");
            if (str.equals("ok")) {
                return;
            }
            String str2 = (String) map.get("d");
            if (i.this.u.f()) {
                i.this.u.b("Failed to send stats: " + str + " (message: " + str2 + ")", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.google.firebase.database.r.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    interface InterfaceC0261i {
        void a(Map<String, Object> map);
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    private enum j {
        Disconnected,
        GettingToken,
        Connecting,
        Authenticating,
        Connected
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<String> f8677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f8678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final com.google.firebase.database.r.l f8679d;

        public String a() {
            return this.f8676a;
        }

        public Object b() {
            return this.f8678c;
        }

        public com.google.firebase.database.r.l c() {
            return this.f8679d;
        }

        public List<String> d() {
            return this.f8677b;
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    private static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, Object> f8680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0261i f8681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8682c;

        /* JADX INFO: Access modifiers changed from: private */
        public InterfaceC0261i d() {
            return this.f8681b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, Object> e() {
            return this.f8680a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean f() {
            if (this.f8682c) {
                return false;
            }
            this.f8682c = true;
            return true;
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    private static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.database.r.l f8683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o f8684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.firebase.database.r.g f8685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Long f8686d;

        /* synthetic */ m(com.google.firebase.database.r.l lVar, o oVar, Long l, com.google.firebase.database.r.g gVar, com.google.firebase.database.r.j jVar) {
            this(lVar, oVar, l, gVar);
        }

        public com.google.firebase.database.r.g c() {
            return this.f8685c;
        }

        public o d() {
            return this.f8684b;
        }

        public Long e() {
            return this.f8686d;
        }

        public String toString() {
            return this.f8684b.toString() + " (Tag: " + this.f8686d + ")";
        }

        private m(com.google.firebase.database.r.l lVar, o oVar, Long l, com.google.firebase.database.r.g gVar) {
            this.f8683a = lVar;
            this.f8684b = oVar;
            this.f8685c = gVar;
            this.f8686d = l;
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    private static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, Object> f8688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.firebase.database.r.l f8689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8690d;

        /* synthetic */ n(String str, Map map, com.google.firebase.database.r.l lVar, com.google.firebase.database.r.j jVar) {
            this(str, map, lVar);
        }

        public String a() {
            return this.f8687a;
        }

        public com.google.firebase.database.r.l b() {
            return this.f8689c;
        }

        public Map<String, Object> c() {
            return this.f8688b;
        }

        public void d() {
            this.f8690d = true;
        }

        public boolean e() {
            return this.f8690d;
        }

        private n(String str, Map<String, Object> map, com.google.firebase.database.r.l lVar) {
            this.f8687a = str;
            this.f8688b = map;
            this.f8689c = lVar;
        }
    }

    /* JADX INFO: compiled from: PersistentConnectionImpl.java */
    private static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f8691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, Object> f8692b;

        public o(List<String> list, Map<String, Object> map) {
            this.f8691a = list;
            this.f8692b = map;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            if (this.f8691a.equals(oVar.f8691a)) {
                return this.f8692b.equals(oVar.f8692b);
            }
            return false;
        }

        public int hashCode() {
            return (this.f8691a.hashCode() * 31) + this.f8692b.hashCode();
        }

        public String toString() {
            return com.google.firebase.database.r.e.d(this.f8691a) + " (params: " + this.f8692b + ")";
        }
    }

    public i(com.google.firebase.database.r.d dVar, com.google.firebase.database.r.f fVar, com.google.firebase.database.r.h.a aVar) {
        this.f8651a = aVar;
        this.r = dVar;
        ScheduledExecutorService scheduledExecutorServiceD = dVar.d();
        this.t = scheduledExecutorServiceD;
        this.s = dVar.b();
        this.f8652b = fVar;
        this.o = new HashMap();
        this.k = new HashMap();
        this.m = new HashMap();
        this.n = new ConcurrentHashMap();
        this.l = new ArrayList();
        com.google.firebase.database.r.n.a.b bVar = new com.google.firebase.database.r.n.a.b(scheduledExecutorServiceD, dVar.e(), "ConnectionRetryHelper");
        bVar.d(1000L);
        bVar.e(1.3d);
        bVar.c(30000L);
        bVar.b(0.7d);
        this.v = bVar.a();
        long j2 = C;
        C = 1 + j2;
        this.u = new com.google.firebase.database.t.c(dVar.e(), "PersistentConnection", "pc_" + j2);
        this.w = null;
        Q();
    }

    private boolean M() {
        return this.h == j.Connected;
    }

    private boolean N() {
        return this.h == j.Connected;
    }

    private void O() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, n>> it = this.m.entrySet().iterator();
        while (it.hasNext()) {
            n value = it.next().getValue();
            if (value.c().containsKey("h") && value.e()) {
                arrayList.add(value);
                it.remove();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).b().a("disconnected", null);
        }
    }

    private boolean P() {
        j jVar = this.h;
        return jVar == j.Authenticating || jVar == j.Connected;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        if (U()) {
            ScheduledFuture<?> scheduledFuture = this.z;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.z = this.t.schedule(new a(), 60000L, TimeUnit.MILLISECONDS);
            return;
        }
        if (V("connection_idle")) {
            com.google.firebase.database.r.e.a(!U());
            m("connection_idle");
        }
    }

    private Map<String, Object> R(List<String> list, Object obj, String str) {
        HashMap map = new HashMap();
        map.put("p", com.google.firebase.database.r.e.d(list));
        map.put("d", obj);
        if (str != null) {
            map.put("h", str);
        }
        return map;
    }

    private void S(long j2) {
        if (this.u.f()) {
            this.u.b("handling timestamp", new Object[0]);
        }
        long jCurrentTimeMillis = j2 - System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("serverTimeOffset", Long.valueOf(jCurrentTimeMillis));
        this.f8651a.c(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean T() {
        return U() && System.currentTimeMillis() > this.A + 60000;
    }

    private boolean U() {
        return this.o.isEmpty() && this.k.isEmpty() && !this.B && this.m.isEmpty();
    }

    private long W() {
        long j2 = this.j;
        this.j = 1 + j2;
        return j2;
    }

    private void X(String str, String str2) {
        this.u.b("Auth token revoked: " + str + " (" + str2 + ")", new Object[0]);
        this.p = null;
        this.q = true;
        this.f8651a.b(false);
        this.g.c();
    }

    private void Y(String str, Map<String, Object> map) {
        if (this.u.f()) {
            this.u.b("handleServerMessage: " + str + " " + map, new Object[0]);
        }
        if (str.equals("d") || str.equals("m")) {
            boolean zEquals = str.equals("m");
            String str2 = (String) map.get("p");
            Object obj = map.get("d");
            Long lC = com.google.firebase.database.r.e.c(map.get("t"));
            if (!zEquals || !(obj instanceof Map) || ((Map) obj).size() != 0) {
                this.f8651a.d(com.google.firebase.database.r.e.e(str2), obj, zEquals, lC);
                return;
            }
            if (this.u.f()) {
                this.u.b("ignoring empty merge for path " + str2, new Object[0]);
                return;
            }
            return;
        }
        if (!str.equals("rm")) {
            if (str.equals("c")) {
                Z(com.google.firebase.database.r.e.e((String) map.get("p")));
                return;
            }
            if (str.equals("ac")) {
                X((String) map.get("s"), (String) map.get("d"));
                return;
            }
            if (str.equals("sd")) {
                a0(map);
                return;
            }
            if (this.u.f()) {
                this.u.b("Unrecognized action from server: " + str, new Object[0]);
                return;
            }
            return;
        }
        String str3 = (String) map.get("p");
        List<String> listE = com.google.firebase.database.r.e.e(str3);
        Object obj2 = map.get("d");
        Long lC2 = com.google.firebase.database.r.e.c(map.get("t"));
        ArrayList arrayList = new ArrayList();
        for (Map map2 : (List) obj2) {
            String str4 = (String) map2.get("s");
            String str5 = (String) map2.get("e");
            List<String> listE2 = null;
            List<String> listE3 = str4 != null ? com.google.firebase.database.r.e.e(str4) : null;
            if (str5 != null) {
                listE2 = com.google.firebase.database.r.e.e(str5);
            }
            arrayList.add(new com.google.firebase.database.r.k(listE3, listE2, map2.get("m")));
        }
        if (!arrayList.isEmpty()) {
            this.f8651a.f(listE, arrayList, lC2);
            return;
        }
        if (this.u.f()) {
            this.u.b("Ignoring empty range merge for path " + str3, new Object[0]);
        }
    }

    private void Z(List<String> list) {
        Collection<m> collectionE0 = e0(list);
        if (collectionE0 != null) {
            Iterator<m> it = collectionE0.iterator();
            while (it.hasNext()) {
                it.next().f8683a.a("permission_denied", null);
            }
        }
    }

    private void a0(Map<String, Object> map) {
        this.u.e((String) map.get("msg"));
    }

    private void c0(String str, List<String> list, Object obj, String str2, com.google.firebase.database.r.l lVar) {
        Map<String, Object> mapR = R(list, obj, str2);
        long j2 = this.i;
        this.i = 1 + j2;
        this.m.put(Long.valueOf(j2), new n(str, mapR, lVar, null));
        if (N()) {
            o0(j2);
        }
        this.A = System.currentTimeMillis();
        Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m d0(o oVar) {
        if (this.u.f()) {
            this.u.b("removing query " + oVar, new Object[0]);
        }
        if (this.o.containsKey(oVar)) {
            m mVar = this.o.get(oVar);
            this.o.remove(oVar);
            Q();
            return mVar;
        }
        if (!this.u.f()) {
            return null;
        }
        this.u.b("Trying to remove listener for QuerySpec " + oVar + " but no listener exists.", new Object[0]);
        return null;
    }

    private Collection<m> e0(List<String> list) {
        if (this.u.f()) {
            this.u.b("removing all listens at path " + list, new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<o, m> entry : this.o.entrySet()) {
            o key = entry.getKey();
            m value = entry.getValue();
            if (key.f8691a.equals(list)) {
                arrayList.add(value);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.o.remove(((m) it.next()).d());
        }
        Q();
        return arrayList;
    }

    private void f0() {
        if (this.u.f()) {
            this.u.b("calling restore state", new Object[0]);
        }
        j jVar = this.h;
        com.google.firebase.database.r.e.b(jVar == j.Connecting, "Wanted to restore auth, but was in wrong state: %s", jVar);
        if (this.p == null) {
            if (this.u.f()) {
                this.u.b("Not restoring auth because token is null.", new Object[0]);
            }
            this.h = j.Connected;
            g0();
            return;
        }
        if (this.u.f()) {
            this.u.b("Restoring auth.", new Object[0]);
        }
        this.h = j.Authenticating;
        i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0() {
        j jVar = this.h;
        com.google.firebase.database.r.e.b(jVar == j.Connected, "Should be connected if we're restoring state, but we are: %s", jVar);
        if (this.u.f()) {
            this.u.b("Restoring outstanding listens", new Object[0]);
        }
        for (m mVar : this.o.values()) {
            if (this.u.f()) {
                this.u.b("Restoring listen " + mVar.d(), new Object[0]);
            }
            m0(mVar);
        }
        if (this.u.f()) {
            this.u.b("Restoring writes.", new Object[0]);
        }
        ArrayList arrayList = new ArrayList(this.m.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o0(((Long) it.next()).longValue());
        }
        for (k kVar : this.l) {
            n0(kVar.a(), kVar.d(), kVar.b(), kVar.c());
        }
        this.l.clear();
        if (this.u.f()) {
            this.u.b("Restoring reads.", new Object[0]);
        }
        ArrayList arrayList2 = new ArrayList(this.n.keySet());
        Collections.sort(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            l0((Long) it2.next());
        }
    }

    private void h0(String str, Map<String, Object> map, InterfaceC0261i interfaceC0261i) {
        p0(str, false, map, interfaceC0261i);
    }

    private void i0() {
        j0(true);
    }

    private void j0(boolean z) {
        com.google.firebase.database.r.e.b(P(), "Must be connected to send auth, but was: %s", this.h);
        com.google.firebase.database.r.e.b(this.p != null, "Auth token must be set to authenticate!", new Object[0]);
        d dVar = new d(z);
        HashMap map = new HashMap();
        com.google.firebase.database.v.a aVarC = com.google.firebase.database.v.a.c(this.p);
        if (aVarC == null) {
            map.put("cred", this.p);
            p0("auth", true, map, dVar);
        } else {
            map.put("cred", aVarC.b());
            if (aVarC.a() != null) {
                map.put("authvar", aVarC.a());
            }
            p0("gauth", true, map, dVar);
        }
    }

    private void k0() {
        HashMap map = new HashMap();
        if (this.r.h()) {
            map.put("persistence.android.enabled", 1);
        }
        map.put("sdk.android." + this.r.c().replace('.', '-'), 1);
        if (this.u.f()) {
            this.u.b("Sending first connection stats", new Object[0]);
        }
        q0(map);
    }

    private void l0(Long l2) {
        com.google.firebase.database.r.e.b(M(), "sendGet called when we can't send gets", new Object[0]);
        l lVar = this.n.get(l2);
        if (lVar.f() || !this.u.f()) {
            h0("g", lVar.e(), new f(l2, lVar));
            return;
        }
        this.u.b("get" + l2 + " cancelled, ignoring.", new Object[0]);
    }

    private void m0(m mVar) {
        Map<String, Object> map = new HashMap<>();
        map.put("p", com.google.firebase.database.r.e.d(mVar.d().f8691a));
        Object objE = mVar.e();
        if (objE != null) {
            map.put("q", mVar.f8684b.f8692b);
            map.put("t", objE);
        }
        com.google.firebase.database.r.g gVarC = mVar.c();
        map.put("h", gVarC.d());
        if (gVarC.c()) {
            com.google.firebase.database.r.a aVarB = gVarC.b();
            ArrayList arrayList = new ArrayList();
            Iterator<List<String>> it = aVarB.b().iterator();
            while (it.hasNext()) {
                arrayList.add(com.google.firebase.database.r.e.d(it.next()));
            }
            HashMap map2 = new HashMap();
            map2.put("hs", aVarB.a());
            map2.put("ps", arrayList);
            map.put("ch", map2);
        }
        h0("q", map, new g(mVar));
    }

    private void n0(String str, List<String> list, Object obj, com.google.firebase.database.r.l lVar) {
        HashMap map = new HashMap();
        map.put("p", com.google.firebase.database.r.e.d(list));
        map.put("d", obj);
        h0(str, map, new c(this, lVar));
    }

    private void o0(long j2) {
        com.google.firebase.database.r.e.b(N(), "sendPut called when we can't send writes (we're disconnected or writes are paused).", new Object[0]);
        n nVar = this.m.get(Long.valueOf(j2));
        com.google.firebase.database.r.l lVarB = nVar.b();
        String strA = nVar.a();
        nVar.d();
        h0(strA, nVar.c(), new e(strA, j2, nVar, lVarB));
    }

    private void p0(String str, boolean z, Map<String, Object> map, InterfaceC0261i interfaceC0261i) {
        long jW = W();
        HashMap map2 = new HashMap();
        map2.put("r", Long.valueOf(jW));
        map2.put("a", str);
        map2.put("b", map);
        this.g.m(map2, z);
        this.k.put(Long.valueOf(jW), interfaceC0261i);
    }

    private void q0(Map<String, Integer> map) {
        if (map.isEmpty()) {
            if (this.u.f()) {
                this.u.b("Not sending stats because stats are empty", new Object[0]);
            }
        } else {
            HashMap map2 = new HashMap();
            map2.put("c", map);
            h0("s", map2, new h());
        }
    }

    static /* synthetic */ long r(i iVar) {
        long j2 = iVar.x;
        iVar.x = 1 + j2;
        return j2;
    }

    private void r0() {
        com.google.firebase.database.r.e.b(P(), "Must be connected to send unauth.", new Object[0]);
        com.google.firebase.database.r.e.b(this.p == null, "Auth token must not be set.", new Object[0]);
        h0("unauth", Collections.emptyMap(), null);
    }

    private void s0(m mVar) {
        HashMap map = new HashMap();
        map.put("p", com.google.firebase.database.r.e.d(mVar.f8684b.f8691a));
        Long lE = mVar.e();
        if (lE != null) {
            map.put("q", mVar.d().f8692b);
            map.put("t", lE);
        }
        h0("n", map, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        if (t0()) {
            j jVar = this.h;
            com.google.firebase.database.r.e.b(jVar == j.Disconnected, "Not in disconnected state: %s", jVar);
            boolean z = this.q;
            this.u.b("Scheduling connection attempt", new Object[0]);
            this.q = false;
            this.v.c(new b(z));
        }
    }

    private void v0() {
        j0(false);
    }

    static /* synthetic */ int w(i iVar) {
        int i = iVar.y;
        iVar.y = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(List<String> list, o oVar) {
        if (list.contains("no_index")) {
            String str = "\".indexOn\": \"" + oVar.f8692b.get("i") + '\"';
            this.u.i("Using an unspecified index. Your data will be downloaded and filtered on the client. Consider adding '" + str + "' at " + com.google.firebase.database.r.e.d(oVar.f8691a) + " to your security and Firebase Database rules for better performance");
        }
    }

    public boolean V(String str) {
        return this.f8654d.contains(str);
    }

    @Override // com.google.firebase.database.r.h
    public void a() {
        u0();
    }

    @Override // com.google.firebase.database.r.h
    public void b(List<String> list, Object obj, com.google.firebase.database.r.l lVar) {
        c0("p", list, obj, null, lVar);
    }

    public void b0(String str) {
        j jVar = this.h;
        com.google.firebase.database.r.e.b(jVar == j.GettingToken, "Trying to open network connection while in the wrong state: %s", jVar);
        if (str == null) {
            this.f8651a.b(false);
        }
        this.p = str;
        this.h = j.Connecting;
        com.google.firebase.database.r.b bVar = new com.google.firebase.database.r.b(this.r, this.f8652b, this.f8653c, this, this.w);
        this.g = bVar;
        bVar.k();
    }

    @Override // com.google.firebase.database.r.b.a
    public void c(long j2, String str) {
        if (this.u.f()) {
            this.u.b("onReady", new Object[0]);
        }
        this.f8656f = System.currentTimeMillis();
        S(j2);
        if (this.f8655e) {
            k0();
        }
        f0();
        this.f8655e = false;
        this.w = str;
        this.f8651a.a();
    }

    @Override // com.google.firebase.database.r.h
    public void d(List<String> list, Object obj, String str, com.google.firebase.database.r.l lVar) {
        c0("p", list, obj, str, lVar);
    }

    @Override // com.google.firebase.database.r.h
    public void e(String str) {
        this.u.b("Auth token refreshed.", new Object[0]);
        this.p = str;
        if (P()) {
            if (str != null) {
                v0();
            } else {
                r0();
            }
        }
    }

    @Override // com.google.firebase.database.r.h
    public void f(List<String> list, Map<String, Object> map, com.google.firebase.database.r.g gVar, Long l2, com.google.firebase.database.r.l lVar) {
        o oVar = new o(list, map);
        if (this.u.f()) {
            this.u.b("Listening on " + oVar, new Object[0]);
        }
        com.google.firebase.database.r.e.b(!this.o.containsKey(oVar), "listen() called twice for same QuerySpec.", new Object[0]);
        if (this.u.f()) {
            this.u.b("Adding listen query: " + oVar, new Object[0]);
        }
        m mVar = new m(lVar, oVar, l2, gVar, null);
        this.o.put(oVar, mVar);
        if (P()) {
            m0(mVar);
        }
        Q();
    }

    @Override // com.google.firebase.database.r.b.a
    public void g(Map<String, Object> map) {
        if (map.containsKey("r")) {
            InterfaceC0261i interfaceC0261iRemove = this.k.remove(Long.valueOf(((Integer) map.get("r")).intValue()));
            if (interfaceC0261iRemove != null) {
                interfaceC0261iRemove.a((Map) map.get("b"));
                return;
            }
            return;
        }
        if (map.containsKey("error")) {
            return;
        }
        if (map.containsKey("a")) {
            Y((String) map.get("a"), (Map) map.get("b"));
            return;
        }
        if (this.u.f()) {
            this.u.b("Ignoring unknown message: " + map, new Object[0]);
        }
    }

    @Override // com.google.firebase.database.r.h
    public void h(List<String> list, Map<String, Object> map, com.google.firebase.database.r.l lVar) {
        c0("m", list, map, null, lVar);
    }

    @Override // com.google.firebase.database.r.h
    public void i(String str) {
        if (this.u.f()) {
            this.u.b("Connection interrupted for: " + str, new Object[0]);
        }
        this.f8654d.add(str);
        com.google.firebase.database.r.b bVar = this.g;
        if (bVar != null) {
            bVar.c();
            this.g = null;
        } else {
            this.v.b();
            this.h = j.Disconnected;
        }
        this.v.e();
    }

    @Override // com.google.firebase.database.r.h
    public void j(List<String> list, Map<String, Object> map) {
        o oVar = new o(list, map);
        if (this.u.f()) {
            this.u.b("unlistening on " + oVar, new Object[0]);
        }
        m mVarD0 = d0(oVar);
        if (mVarD0 != null && P()) {
            s0(mVarD0);
        }
        Q();
    }

    @Override // com.google.firebase.database.r.b.a
    public void k(com.google.firebase.database.r.b.EnumC0260b enumC0260b) {
        boolean z = false;
        if (this.u.f()) {
            this.u.b("Got on disconnect due to " + enumC0260b.name(), new Object[0]);
        }
        this.h = j.Disconnected;
        this.g = null;
        this.B = false;
        this.k.clear();
        O();
        if (t0()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = this.f8656f;
            long j3 = jCurrentTimeMillis - j2;
            if (j2 > 0 && j3 > 30000) {
                z = true;
            }
            if (enumC0260b == com.google.firebase.database.r.b.EnumC0260b.SERVER_RESET || z) {
                this.v.e();
            }
            u0();
        }
        this.f8656f = 0L;
        this.f8651a.e();
    }

    @Override // com.google.firebase.database.r.b.a
    public void l(String str) {
        this.f8653c = str;
    }

    @Override // com.google.firebase.database.r.h
    public void m(String str) {
        if (this.u.f()) {
            this.u.b("Connection no longer interrupted for: " + str, new Object[0]);
        }
        this.f8654d.remove(str);
        if (t0() && this.h == j.Disconnected) {
            u0();
        }
    }

    @Override // com.google.firebase.database.r.b.a
    public void n(String str) {
        if (this.u.f()) {
            this.u.b("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: " + str, new Object[0]);
        }
        i("server_kill");
    }

    boolean t0() {
        return this.f8654d.size() == 0;
    }
}
