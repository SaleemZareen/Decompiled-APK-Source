package b.d.b.a.d;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LoggingByteArrayOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2795f;
    private final int g;
    private boolean h;
    private final Level i;
    private final Logger j;

    public q(Logger logger, Level level, int i) {
        x.d(logger);
        this.j = logger;
        x.d(level);
        this.i = level;
        x.a(i >= 0);
        this.g = i;
    }

    private static void a(StringBuilder sb, int i) {
        if (i == 1) {
            sb.append("1 byte");
        } else {
            sb.append(NumberFormat.getInstance().format(i));
            sb.append(" bytes");
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!this.h) {
            if (this.f2795f != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("Total: ");
                a(sb, this.f2795f);
                int i = ((ByteArrayOutputStream) this).count;
                if (i != 0 && i < this.f2795f) {
                    sb.append(" (logging first ");
                    a(sb, ((ByteArrayOutputStream) this).count);
                    sb.append(")");
                }
                this.j.config(sb.toString());
                if (((ByteArrayOutputStream) this).count != 0) {
                    this.j.log(this.i, toString("UTF-8").replaceAll("[\\x00-\\x09\\x0B\\x0C\\x0E-\\x1F\\x7F]", " "));
                }
            }
            this.h = true;
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i) {
        x.a(!this.h);
        this.f2795f++;
        if (((ByteArrayOutputStream) this).count < this.g) {
            super.write(i);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        x.a(!this.h);
        this.f2795f += i2;
        int i3 = ((ByteArrayOutputStream) this).count;
        int i4 = this.g;
        if (i3 < i4) {
            int i5 = i3 + i2;
            if (i5 > i4) {
                i2 += i4 - i5;
            }
            super.write(bArr, i, i2);
        }
    }
}
