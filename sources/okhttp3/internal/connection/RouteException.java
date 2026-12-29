package okhttp3.internal.connection;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class RouteException extends RuntimeException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IOException f12273f;
    private IOException g;

    RouteException(IOException iOException) {
        super(iOException);
        this.f12273f = iOException;
        this.g = iOException;
    }

    void a(IOException iOException) {
        e.m0.e.a(this.f12273f, iOException);
        this.g = iOException;
    }

    public IOException b() {
        return this.f12273f;
    }

    public IOException c() {
        return this.g;
    }
}
