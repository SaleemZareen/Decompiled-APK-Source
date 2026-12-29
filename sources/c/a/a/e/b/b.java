package c.a.a.e.b;

/* JADX INFO: compiled from: ObjectHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static int a(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
