package okhttp3.internal.http2;

/* JADX INFO: compiled from: ErrorCode.java */
/* JADX INFO: loaded from: classes2.dex */
public enum a {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12319f;

    a(int i) {
        this.f12319f = i;
    }

    public static a a(int i) {
        for (a aVar : values()) {
            if (aVar.f12319f == i) {
                return aVar;
            }
        }
        return null;
    }
}
