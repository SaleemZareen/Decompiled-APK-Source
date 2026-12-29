package jxl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import jxl.write.biff.t2;
import jxl.write.m;

/* JADX INFO: compiled from: Workbook.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static m a(File file, j jVar) throws IOException {
        return new t2(new FileOutputStream(file), true, jVar);
    }

    public static String b() {
        return "2.6.12";
    }
}
