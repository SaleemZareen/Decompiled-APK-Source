package com.google.firebase.database.r;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Connection.java */
/* JADX INFO: loaded from: classes.dex */
class b implements m.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f8634f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f8635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f8636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f8637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f8638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.database.t.c f8639e;

    /* JADX INFO: compiled from: Connection.java */
    public interface a {
        void c(long j, String str);

        void g(Map<String, Object> map);

        void k(EnumC0260b enumC0260b);

        void l(String str);

        void n(String str);
    }

    /* JADX INFO: renamed from: com.google.firebase.database.r.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Connection.java */
    public enum EnumC0260b {
        SERVER_RESET,
        OTHER
    }

    /* JADX INFO: compiled from: Connection.java */
    private enum c {
        REALTIME_CONNECTING,
        REALTIME_CONNECTED,
        REALTIME_DISCONNECTED
    }

    public b(d dVar, f fVar, String str, a aVar, String str2) {
        long j = f8634f;
        f8634f = 1 + j;
        this.f8635a = fVar;
        this.f8637c = aVar;
        this.f8639e = new com.google.firebase.database.t.c(dVar.e(), "Connection", "conn_" + j);
        this.f8638d = c.REALTIME_CONNECTING;
        this.f8636b = new m(dVar, fVar, str, this, str2);
    }

    private void e(long j, String str) {
        if (this.f8639e.f()) {
            this.f8639e.b("realtime connection established", new Object[0]);
        }
        this.f8638d = c.REALTIME_CONNECTED;
        this.f8637c.c(j, str);
    }

    private void f(String str) {
        if (this.f8639e.f()) {
            this.f8639e.b("Connection shutdown command received. Shutting down...", new Object[0]);
        }
        this.f8637c.n(str);
        c();
    }

    private void g(Map<String, Object> map) {
        if (this.f8639e.f()) {
            this.f8639e.b("Got control message: " + map.toString(), new Object[0]);
        }
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (this.f8639e.f()) {
                    this.f8639e.b("Got invalid control message: " + map.toString(), new Object[0]);
                }
                c();
                return;
            }
            if (str.equals("s")) {
                f((String) map.get("d"));
                return;
            }
            if (str.equals("r")) {
                j((String) map.get("d"));
                return;
            }
            if (str.equals("h")) {
                i((Map) map.get("d"));
                return;
            }
            if (this.f8639e.f()) {
                this.f8639e.b("Ignoring unknown control message: " + str, new Object[0]);
            }
        } catch (ClassCastException e2) {
            if (this.f8639e.f()) {
                this.f8639e.b("Failed to parse control message: " + e2.toString(), new Object[0]);
            }
            c();
        }
    }

    private void h(Map<String, Object> map) {
        if (this.f8639e.f()) {
            this.f8639e.b("received data message: " + map.toString(), new Object[0]);
        }
        this.f8637c.g(map);
    }

    private void i(Map<String, Object> map) {
        long jLongValue = ((Long) map.get("ts")).longValue();
        this.f8637c.l((String) map.get("h"));
        String str = (String) map.get("s");
        if (this.f8638d == c.REALTIME_CONNECTING) {
            this.f8636b.y();
            e(jLongValue, str);
        }
    }

    private void j(String str) {
        if (this.f8639e.f()) {
            this.f8639e.b("Got a reset; killing connection to " + this.f8635a.b() + "; Updating internalHost to " + str, new Object[0]);
        }
        this.f8637c.l(str);
        d(EnumC0260b.SERVER_RESET);
    }

    private void l(Map<String, Object> map, boolean z) {
        if (this.f8638d != c.REALTIME_CONNECTED) {
            this.f8639e.b("Tried to send on an unconnected connection", new Object[0]);
            return;
        }
        if (z) {
            this.f8639e.b("Sending data (contents hidden)", new Object[0]);
        } else {
            this.f8639e.b("Sending data: %s", map);
        }
        this.f8636b.v(map);
    }

    @Override // com.google.firebase.database.r.m.c
    public void a(Map<String, Object> map) {
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (this.f8639e.f()) {
                    this.f8639e.b("Failed to parse server message: missing message type:" + map.toString(), new Object[0]);
                }
                c();
                return;
            }
            if (str.equals("d")) {
                h((Map) map.get("d"));
                return;
            }
            if (str.equals("c")) {
                g((Map) map.get("d"));
                return;
            }
            if (this.f8639e.f()) {
                this.f8639e.b("Ignoring unknown server message type: " + str, new Object[0]);
            }
        } catch (ClassCastException e2) {
            if (this.f8639e.f()) {
                this.f8639e.b("Failed to parse server message: " + e2.toString(), new Object[0]);
            }
            c();
        }
    }

    @Override // com.google.firebase.database.r.m.c
    public void b(boolean z) {
        this.f8636b = null;
        if (z || this.f8638d != c.REALTIME_CONNECTING) {
            if (this.f8639e.f()) {
                this.f8639e.b("Realtime connection lost", new Object[0]);
            }
        } else if (this.f8639e.f()) {
            this.f8639e.b("Realtime connection failed", new Object[0]);
        }
        c();
    }

    public void c() {
        d(EnumC0260b.OTHER);
    }

    public void d(EnumC0260b enumC0260b) {
        c cVar = this.f8638d;
        c cVar2 = c.REALTIME_DISCONNECTED;
        if (cVar != cVar2) {
            if (this.f8639e.f()) {
                this.f8639e.b("closing realtime connection", new Object[0]);
            }
            this.f8638d = cVar2;
            m mVar = this.f8636b;
            if (mVar != null) {
                mVar.k();
                this.f8636b = null;
            }
            this.f8637c.k(enumC0260b);
        }
    }

    public void k() {
        if (this.f8639e.f()) {
            this.f8639e.b("Opening a connection", new Object[0]);
        }
        this.f8636b.t();
    }

    public void m(Map<String, Object> map, boolean z) {
        HashMap map2 = new HashMap();
        map2.put("t", "d");
        map2.put("d", map);
        l(map2, z);
    }
}
