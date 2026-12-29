package c.a.a.e.h;

/* JADX INFO: compiled from: Pow2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static int a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
