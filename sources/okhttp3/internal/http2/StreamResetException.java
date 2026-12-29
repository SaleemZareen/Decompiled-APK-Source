package okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class StreamResetException extends IOException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f12318f;

    public StreamResetException(a aVar) {
        super("stream was reset: " + aVar);
        this.f12318f = aVar;
    }
}
