package jxl.write.biff;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ExcelDataOutput.java */
/* JADX INFO: loaded from: classes2.dex */
interface z {
    void close() throws IOException;

    int getPosition() throws IOException;

    void t(byte[] bArr) throws IOException;

    void u(OutputStream outputStream) throws IOException;

    void v(byte[] bArr, int i) throws IOException;
}
