package b.d.b.a.d;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LoggingStreamingContent.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a0 f2798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Level f2800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Logger f2801d;

    public t(a0 a0Var, Logger logger, Level level, int i) {
        this.f2798a = a0Var;
        this.f2801d = logger;
        this.f2800c = level;
        this.f2799b = i;
    }

    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        s sVar = new s(outputStream, this.f2801d, this.f2800c, this.f2799b);
        try {
            this.f2798a.a(sVar);
            sVar.a().close();
            outputStream.flush();
        } catch (Throwable th) {
            sVar.a().close();
            throw th;
        }
    }
}
