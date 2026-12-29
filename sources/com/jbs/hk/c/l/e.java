package com.jbs.hk.c.l;

import com.jbs.hk.c.c.y;
import com.jbs.hk.c.database.Hkb_account;
import com.jbs.hk.c.helper.i;
import com.jbs.hk.c.k.l;
import com.jbs.hk.c.k.n;
import com.orm.SugarRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: PfmDashboardWebServices.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: compiled from: PfmDashboardWebServices.java */
    class a implements Comparator<Hkb_account> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Hkb_account hkb_account, Hkb_account hkb_account2) {
            return Float.valueOf(((float) hkb_account2.getBalance_amount()) + ((float) hkb_account2.getOpeningbalance())).compareTo(Float.valueOf(((float) hkb_account.getBalance_amount()) + ((float) hkb_account.getOpeningbalance())));
        }
    }

    /* JADX INFO: compiled from: PfmDashboardWebServices.java */
    class b implements Comparator<Hkb_account> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Hkb_account hkb_account, Hkb_account hkb_account2) {
            return Float.valueOf(((float) hkb_account2.getBalance_amount()) + ((float) hkb_account2.getOpeningbalance())).compareTo(Float.valueOf(((float) hkb_account.getBalance_amount()) + ((float) hkb_account.getOpeningbalance())));
        }
    }

    /* JADX INFO: compiled from: PfmDashboardWebServices.java */
    class c implements Comparator<Hkb_account> {
        c() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Hkb_account hkb_account, Hkb_account hkb_account2) {
            return Float.valueOf(((float) hkb_account2.getBalance_amount()) + ((float) hkb_account2.getOpeningbalance())).compareTo(Float.valueOf(((float) hkb_account.getBalance_amount()) + ((float) hkb_account.getOpeningbalance())));
        }
    }

    /* JADX INFO: compiled from: PfmDashboardWebServices.java */
    class d implements Comparator<Hkb_account> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Hkb_account hkb_account, Hkb_account hkb_account2) {
            return Float.valueOf(((float) hkb_account2.getBalance_amount()) + ((float) hkb_account2.getOpeningbalance())).compareTo(Float.valueOf(((float) hkb_account.getBalance_amount()) + ((float) hkb_account.getOpeningbalance())));
        }
    }

    public static void a(boolean z, i iVar, String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, y yVar) {
        int i = 0;
        if (z) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Hkb_account());
            Hkb_account hkb_account = new Hkb_account();
            hkb_account.setBalance_amount(d(str3, str, str2));
            arrayList.add(hkb_account);
            List listFind = SugarRecord.find(Hkb_account.class, "active !=2 and acctype IN (\"Cash\",\"Bank\",\"null\",\"Person\")", new String[0]);
            while (i < listFind.size()) {
                ((Hkb_account) listFind.get(i)).setBalance_amount(l.g(((Hkb_account) listFind.get(i)).getId().longValue(), j2, 0, str3, str2, str, str2, str, str2, str, str2));
                i++;
            }
            Collections.sort(listFind, new b());
            arrayList.addAll(listFind);
            yVar.z(arrayList);
            return;
        }
        String str7 = str6.equals("all") ? "Cash,Bank,Person,Savings" : str6;
        String str8 = "active = 1 and acctype IN(";
        if (str7.contains(",")) {
            String[] strArrSplit = str7.split(",");
            for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                str8 = i2 == strArrSplit.length - 1 ? str8 + "\"" + strArrSplit[i2] + "\"" : str8 + "\"" + strArrSplit[i2] + "\",";
            }
        } else {
            str8 = "active = 1 and acctype IN(\"" + str7 + "\"";
        }
        List listFind2 = SugarRecord.find(Hkb_account.class, str8 + ")", new String[0]);
        while (i < listFind2.size()) {
            ((Hkb_account) listFind2.get(i)).setBalance_amount(l.g(((Hkb_account) listFind2.get(i)).getId().longValue(), j2, 0, str3, str2, str, str2, str, str2, str, str2));
            i++;
        }
        Collections.sort(listFind2, new a());
        yVar.z(listFind2);
    }

    public static kotlin.g<List<Hkb_account>, Double> b(boolean z, i iVar, String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, int i) {
        Double dValueOf = Double.valueOf(0.0d);
        if (z) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Hkb_account());
            Hkb_account hkb_account = new Hkb_account();
            hkb_account.setBalance_amount(d(str3, str, str2));
            arrayList.add(hkb_account);
            List listFind = SugarRecord.find(Hkb_account.class, "active !=2 and acctype IN (\"Cash\",\"Bank\",\"null\",\"Person\")", new String[0]);
            for (int i2 = 0; i2 < listFind.size(); i2++) {
                ((Hkb_account) listFind.get(i2)).setBalance_amount(l.g(((Hkb_account) listFind.get(i2)).getId().longValue(), j2, 0, str3, str2, str, str2, str, str2, str, str2));
            }
            Collections.sort(listFind, new d());
            arrayList.addAll(listFind);
            return new kotlin.g<>(arrayList, dValueOf);
        }
        String str7 = str6.equals("all") ? "Cash,Bank,Person,Savings" : str6;
        String str8 = "active = 1 and acctype IN(";
        if (str7.contains(",")) {
            String[] strArrSplit = str7.split(",");
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                str8 = i3 == strArrSplit.length - 1 ? str8 + "\"" + strArrSplit[i3] + "\"" : str8 + "\"" + strArrSplit[i3] + "\",";
            }
        } else {
            str8 = "active = 1 and acctype IN(\"" + str7 + "\"";
        }
        List listFind2 = SugarRecord.find(Hkb_account.class, str8 + ")", new String[0]);
        for (int i4 = 0; i4 < listFind2.size(); i4++) {
            double dG = l.g(((Hkb_account) listFind2.get(i4)).getId().longValue(), 0L, 0, "MONTHLY", str2, str, str2, str, str2, str, str2);
            ((Hkb_account) listFind2.get(i4)).setBalance_amount(dG);
            dValueOf = Double.valueOf(dValueOf.doubleValue() + dG);
        }
        Collections.sort(listFind2, new c());
        if (listFind2.size() > 6) {
            listFind2 = listFind2.subList(0, 6);
        }
        return new kotlin.g<>(listFind2, dValueOf);
    }

    public static ArrayList c(i iVar, String str, String str2, String str3, String str4, long j, long j2, String str5) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(n.q(com.jbs.hk.c.helper.e.b("0", str3, str2, str, str2, str, str2, str, str2), iVar.n().intValue(), false));
        arrayList.add(n.q(com.jbs.hk.c.helper.e.b("1", str3, str2, str, str2, str, str2, str, str2), iVar.n().intValue(), false));
        return arrayList;
    }

    private static double d(String str, String str2, String str3) {
        List listFind = SugarRecord.find(Hkb_account.class, "active != 2 order by active desc", new String[0]);
        double balance_amount = 0.0d;
        for (int i = 0; i < listFind.size(); i++) {
            ((Hkb_account) listFind.get(i)).setBalance_amount(l.g(((Hkb_account) listFind.get(i)).getId().longValue(), 0L, 0, str, str3, str2, str3, str2, str3, str2, str3));
            balance_amount += ((Hkb_account) listFind.get(i)).getBalance_amount();
        }
        return balance_amount;
    }
}
