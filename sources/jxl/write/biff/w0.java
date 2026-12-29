package jxl.write.biff;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: MemoryDataOutput.java */
/* JADX INFO: loaded from: classes2.dex */
class w0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f12166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12168c = 0;

    static {
        jxl.common.b.a(w0.class);
    }

    public w0(int i, int i2) {
        this.f12166a = new byte[i];
        this.f12167b = i2;
    }

    @Override // jxl.write.biff.z
    public void close() throws IOException {
    }

    @Override // jxl.write.biff.z
    public int getPosition() {
        return this.f12168c;
    }

    @Override // jxl.write.biff.z
    public void t(byte[] bArr) {
        while (true) {
            int i = this.f12168c;
            int length = bArr.length + i;
            byte[] bArr2 = this.f12166a;
            if (length <= bArr2.length) {
                System.arraycopy(bArr, 0, bArr2, i, bArr.length);
                this.f12168c += bArr.length;
                return;
            } else {
                byte[] bArr3 = new byte[bArr2.length + this.f12167b];
                System.arraycopy(bArr2, 0, bArr3, 0, i);
                this.f12166a = bArr3;
            }
        }
    }

    @Override // jxl.write.biff.z
    public void u(OutputStream outputStream) throws IOException {
        outputStream.write(this.f12166a, 0, this.f12168c);
    }

    @Override // jxl.write.biff.z
    public void v(byte[] bArr, int i) {
        System.arraycopy(bArr, 0, this.f12166a, i, bArr.length);
    }
}
