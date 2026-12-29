package com.jbs.hk.c.l;

import android.util.Log;
import com.jbs.hk.c.c.y;
import com.jbs.hk.c.database.Hkb_event;
import com.jbs.hk.c.helper.i;
import com.jbs.hk.c.k.n;
import com.orm.SugarRecord;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: EventWebService.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    public static long a(String str) {
        try {
            return new SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy").parse(str).getTime();
        } catch (ParseException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static void b(i iVar, int i, y yVar) {
        int i2 = 0;
        if (i != 0) {
            List listFind = SugarRecord.find(Hkb_event.class, "active = 1", new String[0]);
            ArrayList arrayList = new ArrayList();
            while (i2 < listFind.size()) {
                long jA = a(n.y().toString());
                a(n.d(((Hkb_event) listFind.get(i2)).getStartdate()).toString());
                if (jA >= a(n.d(((Hkb_event) listFind.get(i2)).getEnddate()).toString())) {
                    arrayList.add((Hkb_event) listFind.get(i2));
                }
                i2++;
            }
            if (arrayList.size() > 0) {
                yVar.z(arrayList);
                return;
            } else {
                yVar.a(BuildConfig.FLAVOR);
                return;
            }
        }
        List listFind2 = SugarRecord.find(Hkb_event.class, "active = 1", new String[0]);
        ArrayList arrayList2 = new ArrayList();
        while (i2 < listFind2.size()) {
            long jA2 = a(n.y().toString());
            Log.d("eventDates", String.valueOf(jA2));
            Log.d("eventDates", String.valueOf(a(n.d(((Hkb_event) listFind2.get(i2)).getStartdate()).toString())));
            long jA3 = a(n.d(((Hkb_event) listFind2.get(i2)).getEnddate()).toString());
            Log.d("eventDates", String.valueOf(jA3));
            if (jA2 <= jA3) {
                arrayList2.add((Hkb_event) listFind2.get(i2));
            }
            i2++;
        }
        if (arrayList2.size() > 0) {
            yVar.z(arrayList2);
        } else {
            yVar.a(BuildConfig.FLAVOR);
        }
    }
}
