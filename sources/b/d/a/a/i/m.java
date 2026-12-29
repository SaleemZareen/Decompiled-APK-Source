package b.d.a.a.i;

import android.util.Base64;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: TransportContext.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: compiled from: TransportContext.java */
    public static abstract class a {
        public abstract m a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(b.d.a.a.d dVar);
    }

    public static a a() {
        c.b bVar = new c.b();
        bVar.d(b.d.a.a.d.DEFAULT);
        return bVar;
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract b.d.a.a.d d();

    public m e(b.d.a.a.d dVar) {
        a aVarA = a();
        aVarA.b(b());
        aVarA.d(dVar);
        aVarA.c(c());
        return aVarA.a();
    }

    public final String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = b();
        objArr[1] = d();
        objArr[2] = c() == null ? BuildConfig.FLAVOR : Base64.encodeToString(c(), 2);
        return String.format("TransportContext(%s, %s, %s)", objArr);
    }
}
