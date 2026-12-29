package jxl.write;

import java.text.SimpleDateFormat;
import jxl.biff.t;
import jxl.write.biff.r;

/* JADX INFO: compiled from: DateFormat.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends r implements t {
    public b(String str) {
        super(str);
        new SimpleDateFormat(str);
    }
}
