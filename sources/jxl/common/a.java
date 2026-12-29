package jxl.common;

/* JADX INFO: compiled from: Assert.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static void a(boolean z) {
        if (!z) {
            throw new AssertionFailed();
        }
    }

    public static void b(boolean z, String str) {
        if (!z) {
            throw new AssertionFailed(str);
        }
    }
}
