package org.apache.http.cookie;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: compiled from: CookiePathComparator.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements Serializable, Comparator<c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f12550f = new g();
    private static final long serialVersionUID = 7523645369616405818L;

    private String b(c cVar) {
        String strM = cVar.m();
        if (strM == null) {
            strM = "/";
        }
        if (strM.endsWith("/")) {
            return strM;
        }
        return strM + '/';
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(c cVar, c cVar2) {
        String strB = b(cVar);
        String strB2 = b(cVar2);
        if (strB.equals(strB2)) {
            return 0;
        }
        if (strB.startsWith(strB2)) {
            return -1;
        }
        return strB2.startsWith(strB) ? 1 : 0;
    }
}
