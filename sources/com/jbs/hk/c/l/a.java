package com.jbs.hk.c.l;

import com.jbs.hk.c.c.y;
import com.jbs.hk.c.database.Hkb_budget;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.helper.i;
import com.jbs.hk.c.k.l;
import com.orm.SugarRecord;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BudgetWebService.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static void a(String str, String str2, String str3, String str4, y yVar) {
        String str5 = str2 == null ? "0" : str2;
        Hkb_category hkb_category = (Hkb_category) SugarRecord.findById(Hkb_category.class, Long.valueOf(str4));
        hkb_category.setBudget_amount(l.f(str3, str, Integer.parseInt(str5), str4));
        hkb_category.setBalance_amount(Math.abs(l.j(0L, hkb_category.getId().longValue(), 0, str3, str5, str, str5, str, str5, str + 1, str5)));
        yVar.z(hkb_category);
    }

    public static kotlin.g<List<Hkb_category>, Double> b(String str, String str2, String str3, String str4) {
        List listFind = SugarRecord.find(Hkb_category.class, "active = 1 and isexpense =1", new String[0]);
        double budget_amount = 0.0d;
        for (int i = 0; i < listFind.size(); i++) {
            ((Hkb_category) listFind.get(i)).setBudget_amount(l.f(str3, str, Integer.parseInt(str2), String.valueOf(((Hkb_category) listFind.get(i)).getId())));
            ((Hkb_category) listFind.get(i)).setBalance_amount(Math.abs(l.j(0L, ((Hkb_category) listFind.get(i)).getId().longValue(), 0, str3, str2, str, str2, str, str2, str, str2)));
            budget_amount += ((Hkb_category) listFind.get(i)).getBudget_amount();
        }
        listFind.add(0, new Hkb_category());
        return new kotlin.g<>(listFind, Double.valueOf(budget_amount));
    }

    public static void c(i iVar, long j, String str, y yVar) {
        List listFind = SugarRecord.find(Hkb_budget.class, "categoryid = ? and budgetyear = ?", String.valueOf(j), str);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listFind.size(); i++) {
            if (((Hkb_budget) listFind.get(i)).getBudgetvalue() > 0.0d) {
                arrayList.add(new com.jbs.hk.c.i.e(((Hkb_budget) listFind.get(i)).getBudgetmonth(), ((Hkb_budget) listFind.get(i)).getId().longValue(), ((Hkb_budget) listFind.get(i)).getCategoryid()));
            }
        }
        yVar.z(arrayList);
    }
}
