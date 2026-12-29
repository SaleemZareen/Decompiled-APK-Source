package org.apache.http.j0;

/* JADX INFO: compiled from: Asserts.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static void a(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static void b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(str + " is null");
    }
}
