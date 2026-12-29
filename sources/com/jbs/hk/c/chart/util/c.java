package com.jbs.hk.c.chart.util;

import com.jbs.hk.c.chart.l;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: C4128c.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static ArrayList<com.jbs.hk.c.chart.b> a(ArrayList<l> arrayList, int i) throws GenColorException {
        return b(arrayList, b.b(arrayList.size(), i));
    }

    public static ArrayList<com.jbs.hk.c.chart.b> b(ArrayList<l> arrayList, ArrayList<com.jbs.hk.c.chart.c> arrayList2) throws GenColorException {
        ArrayList<com.jbs.hk.c.chart.b> arrayList3 = new ArrayList<>();
        Iterator<l> it = arrayList.iterator();
        float fD = 0.0f;
        while (it.hasNext()) {
            fD += it.next().d();
        }
        double d2 = 0.0d;
        int i = 0;
        for (l lVar : arrayList) {
            double dFloor = Math.floor((lVar.d() / fD) * 100.0f);
            d2 += dFloor;
            arrayList3.add(new com.jbs.hk.c.chart.b(dFloor, lVar.b() == -1 ? arrayList2.get(i).a() : lVar.b(), lVar.c(), i, lVar.a()));
            i++;
        }
        if (d2 < 100.0d) {
            double d3 = 100.0d - d2;
            int size = arrayList3.size();
            for (int i2 = 0; i2 < size && d3 >= 1.0d; i2++) {
                d3 -= 1.0d;
                arrayList3.get(i2).b(arrayList3.get(i2).g() + 1.0d);
            }
        }
        return arrayList3;
    }
}
