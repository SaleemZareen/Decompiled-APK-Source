package com.jbs.hk.c.k;

import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ProfileUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static int a(String str) {
        List<com.jbs.hk.c.i.h> listB = b("male");
        for (int i = 0; i < listB.size(); i++) {
            if (listB.get(i).c().equalsIgnoreCase(str)) {
                return listB.get(i).b();
            }
        }
        return 0;
    }

    public static List<com.jbs.hk.c.i.h> b(String str) {
        if (str.equalsIgnoreCase("male") && str != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new com.jbs.hk.c.i.h(1, "Student", "#2196f3", "@drawable/student"));
            arrayList.add(new com.jbs.hk.c.i.h(2, "Professional", "#795548", "@drawable/professional"));
            arrayList.add(new com.jbs.hk.c.i.h(5, "Self Employed", "#795548", "@drawable/self_employed"));
            arrayList.add(new com.jbs.hk.c.i.h(4, "Retired", "#e91e63", "@drawable/retired"));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new com.jbs.hk.c.i.h(1, "Student", "#2196f3", "@drawable/female_student"));
        arrayList2.add(new com.jbs.hk.c.i.h(2, "Professional", "#795548", "@drawable/female_professional"));
        arrayList2.add(new com.jbs.hk.c.i.h(5, "Self Employed", "#795548", "@drawable/female_selfemployed"));
        arrayList2.add(new com.jbs.hk.c.i.h(3, "Housewife", "#33691e", "@drawable/housewife"));
        arrayList2.add(new com.jbs.hk.c.i.h(4, "Retired", "#e91e63", "@drawable/female_retired"));
        return arrayList2;
    }

    public static String c(int i, String str) {
        List<com.jbs.hk.c.i.h> listB = b(str);
        for (int i2 = 0; i2 < listB.size(); i2++) {
            if (listB.get(i2).b() == i) {
                return listB.get(i2).c();
            }
        }
        return BuildConfig.FLAVOR;
    }
}
