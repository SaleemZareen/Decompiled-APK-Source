package org.apache.http.j0;

/* JADX INFO: compiled from: LangUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean b(Object[] objArr, Object[] objArr2) {
        if (objArr == null) {
            return objArr2 == null;
        }
        if (objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        for (int i = 0; i < objArr.length; i++) {
            if (!a(objArr[i], objArr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static int c(int i, int i2) {
        return (i * 37) + i2;
    }

    public static int d(int i, Object obj) {
        return c(i, obj != null ? obj.hashCode() : 0);
    }

    public static int e(int i, boolean z) {
        return c(i, z ? 1 : 0);
    }
}
