package jxl.write.biff;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: FileDataOutput.java */
/* JADX INFO: loaded from: classes2.dex */
class e0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f12035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RandomAccessFile f12036b;

    static {
        jxl.common.b.a(e0.class);
    }

    public e0(File file) throws IOException {
        File fileCreateTempFile = File.createTempFile("jxl", ".tmp", file);
        this.f12035a = fileCreateTempFile;
        fileCreateTempFile.deleteOnExit();
        this.f12036b = new RandomAccessFile(this.f12035a, "rw");
    }

    @Override // jxl.write.biff.z
    public void close() throws IOException {
        this.f12036b.close();
        this.f12035a.delete();
    }

    @Override // jxl.write.biff.z
    public int getPosition() throws IOException {
        return (int) this.f12036b.getFilePointer();
    }

    @Override // jxl.write.biff.z
    public void t(byte[] bArr) throws IOException {
        this.f12036b.write(bArr);
    }

    @Override // jxl.write.biff.z
    public void u(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        this.f12036b.seek(0L);
        while (true) {
            int i = this.f12036b.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    @Override // jxl.write.biff.z
    public void v(byte[] bArr, int i) throws IOException {
        long filePointer = this.f12036b.getFilePointer();
        this.f12036b.seek(i);
        this.f12036b.write(bArr);
        this.f12036b.seek(filePointer);
    }
}
