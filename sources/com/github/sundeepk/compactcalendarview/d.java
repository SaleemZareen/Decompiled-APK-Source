package com.github.sundeepk.compactcalendarview;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: EventsContainer.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, List<c>> f4429a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Calendar f4430b;

    public d(Calendar calendar) {
        this.f4430b = calendar;
    }

    private c b(long j) {
        this.f4430b.setTimeInMillis(j);
        int i = this.f4430b.get(5);
        List<c> list = this.f4429a.get(d(this.f4430b));
        if (list == null) {
            return null;
        }
        for (c cVar : list) {
            this.f4430b.setTimeInMillis(cVar.b());
            if (this.f4430b.get(5) == i) {
                return cVar;
            }
        }
        return null;
    }

    private String d(Calendar calendar) {
        return calendar.get(1) + "_" + calendar.get(2);
    }

    void a(com.github.sundeepk.compactcalendarview.g.a aVar) {
        this.f4430b.setTimeInMillis(aVar.b());
        String strD = d(this.f4430b);
        List<c> arrayList = this.f4429a.get(strD);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        c cVarB = b(aVar.b());
        if (cVarB == null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(aVar);
            arrayList.add(new c(aVar.b(), arrayList2));
        } else {
            cVarB.a().add(aVar);
        }
        this.f4429a.put(strD, arrayList);
    }

    List<c> c(int i, int i2) {
        return this.f4429a.get(i2 + "_" + i);
    }
}
