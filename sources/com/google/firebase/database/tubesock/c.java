package com.google.firebase.database.tubesock;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import com.android.volley.o.k;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: WebSocket.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final AtomicInteger l = new AtomicInteger(0);
    private static final Charset m = Charset.forName("UTF-8");
    private static ThreadFactory n = Executors.defaultThreadFactory();
    private static com.google.firebase.database.tubesock.b o = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile d f8990a = d.NONE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Socket f8991b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.database.tubesock.d f8992c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final URI f8993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f8995f;
    private final h g;
    private final e h;
    private final com.google.firebase.database.t.c i;
    private final int j;
    private final Thread k;

    /* JADX INFO: compiled from: WebSocket.java */
    class a implements com.google.firebase.database.tubesock.b {
        a() {
        }

        @Override // com.google.firebase.database.tubesock.b
        public void a(Thread thread, String str) {
            thread.setName(str);
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.n();
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.tubesock.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WebSocket.java */
    static /* synthetic */ class C0269c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8997a;

        static {
            int[] iArr = new int[d.values().length];
            f8997a = iArr;
            try {
                iArr[d.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8997a[d.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8997a[d.CONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8997a[d.DISCONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8997a[d.DISCONNECTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WebSocket.java */
    private enum d {
        NONE,
        CONNECTING,
        CONNECTED,
        DISCONNECTING,
        DISCONNECTED
    }

    public c(com.google.firebase.database.r.d dVar, URI uri, String str, Map<String, String> map) {
        int iIncrementAndGet = l.incrementAndGet();
        this.j = iIncrementAndGet;
        this.k = j().newThread(new b());
        this.f8993d = uri;
        this.f8994e = dVar.f();
        this.i = new com.google.firebase.database.t.c(dVar.e(), "WebSocket", "sk_" + iIncrementAndGet);
        this.h = new e(uri, str, map);
        this.f8995f = new g(this);
        this.g = new h(this, "TubeSock", iIncrementAndGet);
    }

    private synchronized void d() {
        if (this.f8990a == d.DISCONNECTED) {
            return;
        }
        this.f8995f.h();
        this.g.i();
        if (this.f8991b != null) {
            try {
                this.f8991b.close();
            } catch (Exception e2) {
                this.f8992c.f(new WebSocketException("Failed to close", e2));
            }
        }
        this.f8990a = d.DISCONNECTED;
        this.f8992c.a();
    }

    private Socket f() {
        String scheme = this.f8993d.getScheme();
        String host = this.f8993d.getHost();
        int port = this.f8993d.getPort();
        if (scheme != null && scheme.equals("ws")) {
            if (port == -1) {
                port = 80;
            }
            try {
                return new Socket(host, port);
            } catch (UnknownHostException e2) {
                throw new WebSocketException("unknown host: " + host, e2);
            } catch (IOException e3) {
                throw new WebSocketException("error while creating socket to " + this.f8993d, e3);
            }
        }
        if (scheme == null || !scheme.equals("wss")) {
            throw new WebSocketException("unsupported protocol: " + scheme);
        }
        if (port == -1) {
            port = 443;
        }
        SSLSessionCache sSLSessionCache = null;
        try {
            if (this.f8994e != null) {
                sSLSessionCache = new SSLSessionCache(new File(this.f8994e));
            }
        } catch (IOException e4) {
            this.i.a("Failed to initialize SSL session cache", e4, new Object[0]);
        }
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLCertificateSocketFactory.getDefault(60000, sSLSessionCache).createSocket(host, port);
            if (HttpsURLConnection.getDefaultHostnameVerifier().verify(host, sSLSocket.getSession())) {
                return sSLSocket;
            }
            throw new WebSocketException("Error while verifying secure socket to " + this.f8993d);
        } catch (UnknownHostException e5) {
            throw new WebSocketException("unknown host: " + host, e5);
        } catch (IOException e6) {
            throw new WebSocketException("error while creating secure socket to " + this.f8993d, e6);
        }
    }

    static com.google.firebase.database.tubesock.b i() {
        return o;
    }

    static ThreadFactory j() {
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            try {
                Socket socketF = f();
                synchronized (this) {
                    try {
                        this.f8991b = socketF;
                        if (this.f8990a == d.DISCONNECTED) {
                            try {
                                this.f8991b.close();
                                this.f8991b = null;
                                c();
                                return;
                            } catch (IOException e2) {
                                throw new RuntimeException(e2);
                            }
                        }
                        DataInputStream dataInputStream = new DataInputStream(socketF.getInputStream());
                        OutputStream outputStream = socketF.getOutputStream();
                        outputStream.write(this.h.c());
                        byte[] bArr = new byte[k.DEFAULT_IMAGE_TIMEOUT_MS];
                        ArrayList arrayList = new ArrayList();
                        boolean z = false;
                        loop0: while (true) {
                            int i = 0;
                            while (true) {
                                if (z) {
                                    this.h.f((String) arrayList.get(0));
                                    arrayList.remove(0);
                                    HashMap<String, String> map = new HashMap<>();
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        String[] strArrSplit = ((String) it.next()).split(": ", 2);
                                        String str = strArrSplit[0];
                                        Locale locale = Locale.US;
                                        map.put(str.toLowerCase(locale), strArrSplit[1].toLowerCase(locale));
                                    }
                                    this.h.e(map);
                                    this.g.h(outputStream);
                                    this.f8995f.g(dataInputStream);
                                    this.f8990a = d.CONNECTED;
                                    this.g.d().start();
                                    this.f8992c.b();
                                    this.f8995f.f();
                                    break loop0;
                                }
                                int i2 = dataInputStream.read();
                                if (i2 == -1) {
                                    throw new WebSocketException("Connection closed before handshake was complete");
                                }
                                bArr[i] = (byte) i2;
                                i++;
                                if (bArr[i - 1] != 10 || bArr[i - 2] != 13) {
                                    if (i == 1000) {
                                        throw new WebSocketException("Unexpected long line in handshake: " + new String(bArr, m));
                                    }
                                }
                            }
                            String str2 = new String(bArr, m);
                            if (str2.trim().equals(BuildConfig.FLAVOR)) {
                                z = true;
                            } else {
                                arrayList.add(str2.trim());
                            }
                            bArr = new byte[k.DEFAULT_IMAGE_TIMEOUT_MS];
                        }
                        c();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                c();
                throw th2;
            }
        } catch (WebSocketException e3) {
            this.f8992c.f(e3);
            c();
        } catch (Throwable th3) {
            this.f8992c.f(new WebSocketException("error while connecting: " + th3.getMessage(), th3));
            c();
        }
    }

    private synchronized void o(byte b2, byte[] bArr) {
        try {
            if (this.f8990a != d.CONNECTED) {
                this.f8992c.f(new WebSocketException("error while sending data: not connected"));
            } else {
                try {
                    this.g.g(b2, true, bArr);
                } catch (IOException e2) {
                    this.f8992c.f(new WebSocketException("Failed to send frame", e2));
                    c();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void q() {
        try {
            this.f8990a = d.DISCONNECTING;
            this.g.i();
            this.g.g((byte) 8, true, new byte[0]);
        } catch (IOException e2) {
            this.f8992c.f(new WebSocketException("Failed to send close frame", e2));
        }
    }

    public void b() throws InterruptedException {
        if (this.g.d().getState() != Thread.State.NEW) {
            this.g.d().join();
        }
        h().join();
    }

    public synchronized void c() {
        int i = C0269c.f8997a[this.f8990a.ordinal()];
        if (i == 1) {
            this.f8990a = d.DISCONNECTED;
            return;
        }
        if (i == 2) {
            d();
            return;
        }
        if (i == 3) {
            q();
        } else if (i != 4) {
            if (i != 5) {
            }
        }
    }

    public synchronized void e() {
        if (this.f8990a != d.NONE) {
            this.f8992c.f(new WebSocketException("connect() already called"));
            c();
            return;
        }
        i().a(h(), "TubeSockReader-" + this.j);
        this.f8990a = d.CONNECTING;
        h().start();
    }

    com.google.firebase.database.tubesock.d g() {
        return this.f8992c;
    }

    Thread h() {
        return this.k;
    }

    void k(WebSocketException webSocketException) {
        this.f8992c.f(webSocketException);
        if (this.f8990a == d.CONNECTED) {
            c();
        }
        d();
    }

    void l() {
        d();
    }

    synchronized void m(byte[] bArr) {
        o((byte) 10, bArr);
    }

    public synchronized void p(String str) {
        o((byte) 1, str.getBytes(m));
    }

    public void r(com.google.firebase.database.tubesock.d dVar) {
        this.f8992c = dVar;
    }
}
