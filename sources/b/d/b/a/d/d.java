package b.d.b.a.d;

import java.io.IOException;

/* JADX INFO: compiled from: BackOffUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static boolean a(z zVar, c cVar) throws InterruptedException, IOException {
        long jB = cVar.b();
        if (jB == -1) {
            return false;
        }
        zVar.a(jB);
        return true;
    }
}
