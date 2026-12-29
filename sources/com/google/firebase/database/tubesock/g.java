package com.google.firebase.database.tubesock;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: WebSocketReceiver.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f9005b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a.b f9008e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DataInputStream f9004a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f9006c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f9007d = new byte[R.styleable.AppCompatTheme_tooltipForegroundColor];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f9009f = false;

    g(c cVar) {
        this.f9005b = null;
        this.f9005b = cVar;
    }

    private void a(boolean z, byte b2, byte[] bArr) {
        if (b2 == 9) {
            if (!z) {
                throw new WebSocketException("PING must not fragment across frames");
            }
            c(bArr);
            return;
        }
        a.b bVar = this.f9008e;
        if (bVar != null && b2 != 0) {
            throw new WebSocketException("Failed to continue outstanding frame");
        }
        if (bVar == null && b2 == 0) {
            throw new WebSocketException("Received continuing frame, but there's nothing to continue");
        }
        if (bVar == null) {
            this.f9008e = a.a(b2);
        }
        if (!this.f9008e.a(bArr)) {
            throw new WebSocketException("Failed to decode frame");
        }
        if (z) {
            f fVarB = this.f9008e.b();
            this.f9008e = null;
            if (fVarB == null) {
                throw new WebSocketException("Failed to decode whole message");
            }
            this.f9006c.e(fVarB);
        }
    }

    private void b(WebSocketException webSocketException) {
        h();
        this.f9005b.k(webSocketException);
    }

    private void c(byte[] bArr) {
        if (bArr.length > 125) {
            throw new WebSocketException("PING frame too long");
        }
        this.f9005b.m(bArr);
    }

    private long d(byte[] bArr, int i) {
        return (((long) bArr[i + 0]) << 56) + (((long) (bArr[i + 1] & 255)) << 48) + (((long) (bArr[i + 2] & 255)) << 40) + (((long) (bArr[i + 3] & 255)) << 32) + (((long) (bArr[i + 4] & 255)) << 24) + ((long) ((bArr[i + 5] & 255) << 16)) + ((long) ((bArr[i + 6] & 255) << 8)) + ((long) ((bArr[i + 7] & 255) << 0));
    }

    private int e(byte[] bArr, int i, int i2) throws IOException {
        this.f9004a.readFully(bArr, i, i2);
        return i2;
    }

    void f() {
        this.f9006c = this.f9005b.g();
        while (!this.f9009f) {
            try {
                e(this.f9007d, 0, 1);
                byte[] bArr = this.f9007d;
                boolean z = (bArr[0] & 128) != 0;
                if ((bArr[0] & 112) != 0) {
                    throw new WebSocketException("Invalid frame received");
                }
                byte b2 = (byte) (bArr[0] & 15);
                e(bArr, 1, 1);
                byte[] bArr2 = this.f9007d;
                byte b3 = bArr2[1];
                long jD = 0;
                if (b3 < 126) {
                    jD = b3;
                } else if (b3 == 126) {
                    e(bArr2, 2, 2);
                    byte[] bArr3 = this.f9007d;
                    jD = (((long) (bArr3[2] & 255)) << 8) | ((long) (bArr3[3] & 255));
                } else if (b3 == 127) {
                    e(bArr2, 2, 8);
                    jD = d(this.f9007d, 2);
                }
                int i = (int) jD;
                byte[] bArr4 = new byte[i];
                e(bArr4, 0, i);
                if (b2 == 8) {
                    this.f9005b.l();
                } else if (b2 != 10) {
                    if (b2 != 1 && b2 != 2 && b2 != 9 && b2 != 0) {
                        throw new WebSocketException("Unsupported opcode: " + ((int) b2));
                    }
                    a(z, b2, bArr4);
                }
            } catch (WebSocketException e2) {
                b(e2);
            } catch (SocketTimeoutException unused) {
            } catch (IOException e3) {
                b(new WebSocketException("IO Error", e3));
            }
        }
    }

    void g(DataInputStream dataInputStream) {
        this.f9004a = dataInputStream;
    }

    void h() {
        this.f9009f = true;
    }
}
