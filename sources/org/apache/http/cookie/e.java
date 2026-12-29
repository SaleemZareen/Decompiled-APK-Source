package org.apache.http.cookie;

import java.io.Serializable;
import java.util.Comparator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: CookieIdentityComparator.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Serializable, Comparator<c> {
    private static final long serialVersionUID = 4466565437490631532L;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(c cVar, c cVar2) {
        int iCompareTo = cVar.getName().compareTo(cVar2.getName());
        if (iCompareTo == 0) {
            String strP = cVar.p();
            String str = BuildConfig.FLAVOR;
            if (strP == null) {
                strP = BuildConfig.FLAVOR;
            } else if (strP.indexOf(46) == -1) {
                strP = strP + ".local";
            }
            String strP2 = cVar2.p();
            if (strP2 != null) {
                if (strP2.indexOf(46) == -1) {
                    str = strP2 + ".local";
                } else {
                    str = strP2;
                }
            }
            iCompareTo = strP.compareToIgnoreCase(str);
        }
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        String strM = cVar.m();
        if (strM == null) {
            strM = "/";
        }
        String strM2 = cVar2.m();
        return strM.compareTo(strM2 != null ? strM2 : "/");
    }
}
