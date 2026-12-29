package f;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Okio.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Logger f11598a = Logger.getLogger(l.class.getName());

    /* JADX INFO: compiled from: Okio.java */
    final class a implements s {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u f11599f;
        final /* synthetic */ OutputStream g;

        a(u uVar, OutputStream outputStream) {
            this.f11599f = uVar;
            this.g = outputStream;
        }

        @Override // f.s
        public void C(f.c cVar, long j) throws IOException {
            v.b(cVar.g, 0L, j);
            while (j > 0) {
                this.f11599f.f();
                p pVar = cVar.f11589f;
                int iMin = (int) Math.min(j, pVar.f11607c - pVar.f11606b);
                this.g.write(pVar.f11605a, pVar.f11606b, iMin);
                int i = pVar.f11606b + iMin;
                pVar.f11606b = i;
                long j2 = iMin;
                j -= j2;
                cVar.g -= j2;
                if (i == pVar.f11607c) {
                    cVar.f11589f = pVar.b();
                    q.a(pVar);
                }
            }
        }

        @Override // f.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.g.close();
        }

        @Override // f.s, java.io.Flushable
        public void flush() throws IOException {
            this.g.flush();
        }

        @Override // f.s
        public u r() {
            return this.f11599f;
        }

        public String toString() {
            return "sink(" + this.g + ")";
        }
    }

    /* JADX INFO: compiled from: Okio.java */
    final class b implements t {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u f11600f;
        final /* synthetic */ InputStream g;

        b(u uVar, InputStream inputStream) {
            this.f11600f = uVar;
            this.g = inputStream;
        }

        @Override // f.t
        public long a1(f.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.f11600f.f();
                p pVarT = cVar.T(1);
                int i = this.g.read(pVarT.f11605a, pVarT.f11607c, (int) Math.min(j, 8192 - pVarT.f11607c));
                if (i == -1) {
                    return -1L;
                }
                pVarT.f11607c += i;
                long j2 = i;
                cVar.g += j2;
                return j2;
            } catch (AssertionError e2) {
                if (l.c(e2)) {
                    throw new IOException(e2);
                }
                throw e2;
            }
        }

        @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.g.close();
        }

        @Override // f.t
        public u r() {
            return this.f11600f;
        }

        public String toString() {
            return "source(" + this.g + ")";
        }
    }

    /* JADX INFO: compiled from: Okio.java */
    final class c extends f.a {
        final /* synthetic */ Socket k;

        c(Socket socket) {
            this.k = socket;
        }

        @Override // f.a
        protected IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // f.a
        protected void t() {
            try {
                this.k.close();
            } catch (AssertionError e2) {
                if (!l.c(e2)) {
                    throw e2;
                }
                l.f11598a.log(Level.WARNING, "Failed to close timed out socket " + this.k, (Throwable) e2);
            } catch (Exception e3) {
                l.f11598a.log(Level.WARNING, "Failed to close timed out socket " + this.k, (Throwable) e3);
            }
        }
    }

    private l() {
    }

    public static d a(s sVar) {
        return new n(sVar);
    }

    public static e b(t tVar) {
        return new o(tVar);
    }

    static boolean c(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    private static s d(OutputStream outputStream, u uVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (uVar != null) {
            return new a(uVar, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static s e(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        f.a aVarI = i(socket);
        return aVarI.r(d(socket.getOutputStream(), aVarI));
    }

    public static t f(InputStream inputStream) {
        return g(inputStream, new u());
    }

    private static t g(InputStream inputStream, u uVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (uVar != null) {
            return new b(uVar, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    public static t h(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        f.a aVarI = i(socket);
        return aVarI.s(g(socket.getInputStream(), aVarI));
    }

    private static f.a i(Socket socket) {
        return new c(socket);
    }
}
