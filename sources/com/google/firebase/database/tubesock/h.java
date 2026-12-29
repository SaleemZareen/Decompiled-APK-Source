package com.google.firebase.database.tubesock;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: WebSocketWriter.java */
/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BlockingQueue<ByteBuffer> f9010a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f9014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WritableByteChannel f9015f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Random f9011b = new Random();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f9012c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9013d = false;
    private final Thread g = c.j().newThread(new a());

    /* JADX INFO: compiled from: WebSocketWriter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f();
        }
    }

    h(c cVar, String str, int i) {
        c.i().a(d(), str + "Writer-" + i);
        this.f9014e = cVar;
        this.f9010a = new LinkedBlockingQueue();
    }

    private ByteBuffer b(byte b2, boolean z, byte[] bArr) throws IOException {
        int i = z ? 6 : 2;
        int length = bArr.length;
        if (length >= 126) {
            i = length <= 65535 ? i + 2 : i + 8;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + i);
        byteBufferAllocate.put((byte) (b2 | (-128)));
        if (length < 126) {
            if (z) {
                length |= 128;
            }
            byteBufferAllocate.put((byte) length);
        } else if (length <= 65535) {
            byteBufferAllocate.put((byte) (z ? 254 : 126));
            byteBufferAllocate.putShort((short) length);
        } else {
            byteBufferAllocate.put((byte) (z ? 255 : 127));
            byteBufferAllocate.putInt(0);
            byteBufferAllocate.putInt(length);
        }
        if (z) {
            byte[] bArrC = c();
            byteBufferAllocate.put(bArrC);
            for (int i2 = 0; i2 < bArr.length; i2++) {
                byteBufferAllocate.put((byte) (bArr[i2] ^ bArrC[i2 % 4]));
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private byte[] c() {
        byte[] bArr = new byte[4];
        this.f9011b.nextBytes(bArr);
        return bArr;
    }

    private void e(WebSocketException webSocketException) {
        this.f9014e.k(webSocketException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        while (!this.f9012c && !Thread.interrupted()) {
            try {
                j();
            } catch (IOException e2) {
                e(new WebSocketException("IO Exception", e2));
                return;
            } catch (InterruptedException unused) {
                return;
            }
        }
        for (int i = 0; i < this.f9010a.size(); i++) {
            j();
        }
    }

    private void j() throws InterruptedException, IOException {
        this.f9015f.write(this.f9010a.take());
    }

    Thread d() {
        return this.g;
    }

    synchronized void g(byte b2, boolean z, byte[] bArr) throws IOException {
        ByteBuffer byteBufferB = b(b2, z, bArr);
        if (this.f9012c && (this.f9013d || b2 != 8)) {
            throw new WebSocketException("Shouldn't be sending");
        }
        if (b2 == 8) {
            this.f9013d = true;
        }
        this.f9010a.add(byteBufferB);
    }

    void h(OutputStream outputStream) {
        this.f9015f = Channels.newChannel(outputStream);
    }

    void i() {
        this.f9012c = true;
    }
}
