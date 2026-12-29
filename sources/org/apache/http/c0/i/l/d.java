package org.apache.http.c0.i.l;

import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.c0.f;

/* JADX INFO: compiled from: FileBody.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f12471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12472c;

    public d(File file, f fVar, String str) {
        super(fVar);
        org.apache.http.j0.a.i(file, "File");
        this.f12471b = file;
        this.f12472c = str;
    }

    @Override // org.apache.http.c0.i.l.b
    public void a(OutputStream outputStream) throws IOException {
        org.apache.http.j0.a.i(outputStream, "Output stream");
        FileInputStream fileInputStream = new FileInputStream(this.f12471b);
        try {
            byte[] bArr = new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } finally {
            fileInputStream.close();
        }
    }

    @Override // org.apache.http.c0.i.l.c
    public String b() {
        return "binary";
    }

    @Override // org.apache.http.c0.i.l.c
    public long c() {
        return this.f12471b.length();
    }

    @Override // org.apache.http.c0.i.l.b
    public String f() {
        return this.f12472c;
    }
}
