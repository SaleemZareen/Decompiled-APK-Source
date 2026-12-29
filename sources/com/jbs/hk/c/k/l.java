package com.jbs.hk.c.k;

import com.jbs.hk.c.database.Hkb_account;
import com.jbs.hk.c.database.Hkb_budget;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.database.Hkb_event;
import com.jbs.hk.c.database.Hkb_goal;
import com.jbs.hk.c.database.Hkb_voucher;
import com.orm.SugarRecord;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: QueryUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    public static int a(long j) {
        Hkb_account hkb_account = (Hkb_account) SugarRecord.findById(Hkb_account.class, Long.valueOf(j));
        if (hkb_account != null) {
            return hkb_account.getSync();
        }
        return 1;
    }

    public static int b(long j) {
        Hkb_category hkb_category = (Hkb_category) SugarRecord.findById(Hkb_category.class, Long.valueOf(j));
        if (hkb_category != null) {
            return hkb_category.getSync();
        }
        return 1;
    }

    public static int c(long j) {
        Hkb_event hkb_event = (Hkb_event) SugarRecord.findById(Hkb_event.class, Long.valueOf(j));
        if (hkb_event != null) {
            return hkb_event.getSync();
        }
        return 1;
    }

    public static int d(long j) {
        Hkb_goal hkb_goal = (Hkb_goal) SugarRecord.findById(Hkb_goal.class, Long.valueOf(j));
        if (hkb_goal != null) {
            return hkb_goal.getSync();
        }
        return 1;
    }

    public static List<Hkb_voucher> e(String str, long j, long j2, long j3, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        ArrayList arrayList = new ArrayList();
        if (str2.equals("YEARLY")) {
            return SugarRecord.findWithQuery(Hkb_voucher.class, "select * from hkbvoucher " + n("where (vchtype =? or vchtype=? or (vchtype=? and vchno in (?,?))) and vchyear = ? and active = 1 ", j, j2, str, j3, str11) + " order by " + str12 + " " + str10, l(new String[]{"Expense", "Income", "Transfer", "1", "1", str3}, j, j2, i, j3, str11));
        }
        if (str2.equals("HALF_YEARLY")) {
            return SugarRecord.findWithQuery(Hkb_voucher.class, "select * from hkbvoucher " + n("where (vchtype =? or vchtype=? or (vchtype=? and vchno in (?,?))) and month >= ? and month <= ? and vchyear = ? and active = 1 ", j, j2, str, j3, str11) + " order by " + str12 + " " + str10, l(new String[]{"Expense", "Income", "Transfer", "1", "1", String.valueOf(n.G(str6) + 1), String.valueOf(n.L(str6) + 1), str7}, j, j2, i, j3, str11));
        }
        if (str2.equals("QUARTERLY")) {
            return SugarRecord.findWithQuery(Hkb_voucher.class, "select * from hkbvoucher " + n("where (vchtype =? or vchtype=? or (vchtype=? and vchno in (?,?))) and month >= ? and month <= ? and vchyear = ? and active = 1 ", j, j2, str, j3, str11) + " order by " + str12 + " " + str10, l(new String[]{"Expense", "Income", "Transfer", "1", "1", String.valueOf(n.G(str8)), String.valueOf(n.L(str8)), str9}, j, j2, i, j3, str11));
        }
        if (str2.equals("MONTHLY")) {
            return SugarRecord.findWithQuery(Hkb_voucher.class, "select * from hkbvoucher " + n("where (vchtype =? or vchtype=? or (vchtype=? and vchno in (?,?))) and month = ? and vchyear = ? and active = 1 ", j, j2, str, j3, str11) + " order by " + str12 + " " + str10, l(new String[]{"Expense", "Income", "Transfer", "1", "1", str4, str5}, j, j2, i, j3, str11));
        }
        if (!str2.equals("ALL_TIME")) {
            return arrayList;
        }
        return SugarRecord.findWithQuery(Hkb_voucher.class, "select * from hkbvoucher " + n("where (vchtype =? or vchtype=? or (vchtype=? and vchno in (?,?))) and active = 1 ", j, j2, str, j3, str11) + " order by " + str12 + " " + str10, l(new String[]{"Expense", "Income", "Transfer", "1", "1"}, j, j2, i, j3, str11));
    }

    public static double f(String str, String str2, int i, String str3) {
        double dW;
        if (str.equals("MONTHLY")) {
            List listFind = SugarRecord.find(Hkb_budget.class, m(" budgetmonth = ? and budgetyear = ? and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(Integer.parseInt(str2) - 1), String.valueOf(i)}, 0L, Long.parseLong(str3)));
            if (listFind.size() == 1) {
                dW = ((Hkb_budget) listFind.get(0)).getBudgetvalue();
                return (int) dW;
            }
            return 0.0d;
        }
        if (str.equals("YEARLY")) {
            dW = n.W(m("where  budgetyear = ? and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3)));
        } else if (str.equals("HALF_YEARLY")) {
            if (!str2.equals("0-5")) {
                if (str2.equals("6-11")) {
                    dW = n.W(m("where budgetmonth > 5 and budgetmonth <= 12 and budgetyear = ?  and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3)));
                }
                return 0.0d;
            }
            dW = n.W(m("where  budgetmonth >= 0 and budgetmonth <= 5 and budgetyear = ? and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3)));
        } else if (str.equals("ALL_TIME")) {
            dW = n.W(m("where 1 and active = 1", 0L, Long.parseLong(str3)), k(new String[0], 0L, Long.parseLong(str3)));
        } else if (str2.equals("1-3")) {
            dW = n.W(m("where  budgetmonth >= 0 and budgetmonth <= 2 and budgetyear = ?  and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3)));
        } else if (str2.equals("4-6")) {
            dW = n.W(m("where budgetmonth > 2 and budgetmonth <= 5 and budgetyear = ? and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3)));
        } else {
            dW = str2.equals("7-9") ? n.W(m("where  budgetmonth > 5 and budgetmonth <= 8 and budgetyear = ? and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3))) : n.W(m("where budgetmonth > 8 and budgetmonth <= 12 and budgetyear = ? and active = 1", 0L, Long.parseLong(str3)), k(new String[]{String.valueOf(i)}, 0L, Long.parseLong(str3)));
        }
        return (int) dW;
    }

    public static double g(long j, long j2, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        double dV;
        double dV2;
        if (str.equals("YEARLY")) {
            return n.V(m("where vchyear <= ? and active = 1 ", j, j2), k(new String[]{str2}, j, j2), j);
        }
        if (str.equals("HALF_YEARLY")) {
            return j(j, j2, i, str, str2, str3, str4, str5, str6, str7, str8) + i(j, j2, i, str, str2, str3, str4, str5, str6, str7, str8) + h(j, j2, i, str, str2, str3, str4, str5, str6, str7, str8);
        }
        if (str.equals("QUARTERLY")) {
            dV = n.V(m("where month<=? and vchyear = ? and active = 1 ", j, j2), k(new String[]{String.valueOf(n.L(str7)), String.valueOf(str8)}, j, j2), j);
            dV2 = n.V(m("where month<=? and vchyear < ? and active = 1 ", j, j2), k(new String[]{String.valueOf(13), String.valueOf(str8)}, j, j2), 0L);
        } else {
            if (!str.equals("MONTHLY")) {
                if (str.equals("ALL_TIME")) {
                    return n.V(m("where active = 1", j, j2), k(new String[0], j, j2), j);
                }
                return 0.0d;
            }
            dV = n.V(m("where month<=? and vchyear = ? and active = 1 ", j, j2), k(new String[]{String.valueOf(str3), String.valueOf(str4)}, j, j2), j);
            dV2 = n.V(m("where month<=? and vchyear < ? and active = 1 ", j, j2), k(new String[]{String.valueOf(13), String.valueOf(str4)}, j, j2), 0L);
        }
        return dV2 + dV;
    }

    public static double h(long j, long j2, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (str.equals("YEARLY")) {
            return n.U(m("where " + n.b0(i) + " vchyear = ? and vchamount >= 0  and active = 1 ", j, j2), k(new String[]{str2}, j, j2));
        }
        if (str.equals("HALF_YEARLY")) {
            if (str5.equals("0-5")) {
                int iG = n.G(str5);
                return n.U(m("where " + n.b0(i) + " month>=? and month < ?and vchyear = ? and vchamount>=0  and active = 1 ", j, j2), k(new String[]{String.valueOf(iG + 1), String.valueOf(iG + 7), String.valueOf(str6)}, j, j2));
            }
            int iG2 = n.G(str5);
            return n.U(m("where " + n.b0(i) + " month>=? and month < ?and vchyear = ? and vchamount>=0  and active = 1 ", j, j2), k(new String[]{String.valueOf(iG2 + 1), String.valueOf(iG2 + 7), String.valueOf(str6)}, j, j2));
        }
        if (!str.equals("QUARTERLY")) {
            if (str.equals("MONTHLY")) {
                return n.U(m("where " + n.b0(i) + " month=? and vchyear = ? and vchamount>=0 and active = 1 ", j, j2), k(new String[]{String.valueOf(str3), str4}, j, j2));
            }
            if (!str.equals("ALL_TIME")) {
                return 0.0d;
            }
            return n.U(m(" where " + n.b0(i) + " vchamount>=0 and active = 1 ", j, j2), k(new String[0], j, j2));
        }
        if (str7.equals("1-3")) {
            int iG3 = n.G(str7);
            return n.U(m("where " + n.b0(i) + " month>=? and month < ?and vchyear = ? and vchamount>=0  and active = 1 ", j, j2), k(new String[]{String.valueOf(iG3), String.valueOf(iG3 + 3), String.valueOf(str8)}, j, j2));
        }
        if (str7.equals("4-6")) {
            int iG4 = n.G(str7);
            return n.U(m("where " + n.b0(i) + " month>=? and month < ?and vchyear = ? and vchamount>=0  and active = 1 ", j, j2), k(new String[]{String.valueOf(iG4), String.valueOf(iG4 + 3), String.valueOf(str8)}, j, j2));
        }
        if (str7.equals("7-9")) {
            int iG5 = n.G(str7);
            return n.U(m("where " + n.b0(i) + " month>=? and month < ?and vchyear = ? and vchamount>=0  and active = 1 ", j, j2), k(new String[]{String.valueOf(iG5), String.valueOf(iG5 + 3), String.valueOf(str8)}, j, j2));
        }
        int iG6 = n.G(str7);
        return n.U(m("where " + n.b0(i) + "  month>=? and month < ?and vchyear = ? and vchamount>=0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG6), String.valueOf(iG6 + 3), String.valueOf(str8)}, j, j2));
    }

    public static double i(long j, long j2, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        double dV;
        double dV2;
        if (str.equals("YEARLY")) {
            m("where vchyear < ?  and active = 1", j, j2);
            k(new String[]{str2}, j, j2);
            return n.V(m("where vchyear < ?  and active = 1", j, j2), k(new String[]{str2}, j, j2), j);
        }
        if (str.equals("HALF_YEARLY")) {
            dV = n.V(m("where month<? and vchyear < ? and active = 1", j, j2), k(new String[]{String.valueOf(13), String.valueOf(str6)}, j, j2), j);
            dV2 = n.V(m("where month<? and vchyear = ? and active = 1", j, j2), k(new String[]{String.valueOf(n.G(str5) + 1), String.valueOf(str6)}, j, j2), 0L);
        } else {
            if (!str.equals("QUARTERLY")) {
                if (str.equals("MONTHLY")) {
                    int i2 = Integer.parseInt(str3);
                    int i3 = Integer.parseInt(str4);
                    return n.V(m("where month<? and vchyear < ? and active = 1 ", j, j2), k(new String[]{String.valueOf(13), String.valueOf(i3)}, j, j2), 0L) + n.V(m("where month<? and vchyear = ? and active = 1 ", j, j2), k(new String[]{String.valueOf(i2), String.valueOf(i3)}, j, j2), j);
                }
                if (str.equals("ALL_TIME") && j != 0 && j2 == 0) {
                    return ((Hkb_account) SugarRecord.findById(Hkb_account.class, Long.valueOf(j))).getOpeningbalance();
                }
                return 0.0d;
            }
            dV = n.V(m("where month<? and vchyear = ? and active = 1 ", j, j2), k(new String[]{String.valueOf(n.G(str7)), String.valueOf(str8)}, j, j2), j);
            dV2 = n.V(m("where month<? and vchyear < ? and active = 1 ", j, j2), k(new String[]{String.valueOf(13), String.valueOf(str8)}, j, j2), 0L);
        }
        return dV2 + dV;
    }

    public static double j(long j, long j2, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        if (str.equals("YEARLY")) {
            return n.U(m("where " + n.b0(i) + "  vchyear = ? and vchamount < 0  and active = 1 ", j, j2), k(new String[]{str2}, j, j2));
        }
        if (str.equals("HALF_YEARLY")) {
            if (str5.equals("0-5")) {
                int iG = n.G(str5);
                return n.U(m("where " + n.b0(i) + "  month>=? and month < ?and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG + 1), String.valueOf(iG + 7), String.valueOf(str6)}, j, j2));
            }
            int iG2 = n.G(str5);
            return n.U(m("where " + n.b0(i) + " month>=? and month < ?and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG2 + 1), String.valueOf(iG2 + 7), String.valueOf(str6)}, j, j2));
        }
        if (!str.equals("QUARTERLY")) {
            if (str.equals("MONTHLY")) {
                return n.U(m("where " + n.b0(i) + "  month=? and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(str3), str4}, j, j2));
            }
            if (!str.equals("ALL_TIME")) {
                return 0.0d;
            }
            return n.U(m("where " + n.b0(i) + "  vchamount<0 and active = 1 ", j, j2), k(new String[0], j, j2));
        }
        if (str7.equals("1-3")) {
            int iG3 = n.G(str7);
            return n.U(m("where " + n.b0(i) + "  month>=? and month <?and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG3), String.valueOf(iG3 + 3), String.valueOf(str8)}, j, j2));
        }
        if (str7.equals("4-6")) {
            int iG4 = n.G(str7);
            return n.U(m("where " + n.b0(i) + "  month>=? and month <?and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG4), String.valueOf(iG4 + 3), String.valueOf(str8)}, j, j2));
        }
        if (str7.equals("7-9")) {
            int iG5 = n.G(str7);
            return n.U(m("where " + n.b0(i) + " month>=? and month <?and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG5), String.valueOf(iG5 + 3), String.valueOf(str8)}, j, j2));
        }
        int iG6 = n.G(str7);
        return n.U(m("where " + n.b0(i) + " month>=? and month <?and vchyear = ? and vchamount<0 and active = 1 ", j, j2), k(new String[]{String.valueOf(iG6), String.valueOf(iG6 + 3), String.valueOf(str8)}, j, j2));
    }

    public static String[] k(String[] strArr, long j, long j2) {
        if (j != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                arrayList.add(str);
            }
            arrayList.add(String.valueOf(j));
            strArr = (String[]) arrayList.toArray(new String[0]);
        }
        if (j2 == 0) {
            return strArr;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str2 : strArr) {
            arrayList2.add(str2);
        }
        arrayList2.add(String.valueOf(j2));
        return (String[]) arrayList2.toArray(new String[0]);
    }

    public static String[] l(String[] strArr, long j, long j2, int i, long j3, String str) {
        String[] strArr2 = strArr;
        if (j != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArr2) {
                arrayList.add(str2);
            }
            arrayList.add(String.valueOf(j));
            strArr2 = (String[]) arrayList.toArray(new String[0]);
            strArr2[3] = "0";
            strArr2[4] = "1";
        }
        if (j2 != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (String str3 : strArr2) {
                arrayList2.add(str3);
            }
            arrayList2.add(String.valueOf(j2));
            strArr2 = (String[]) arrayList2.toArray(new String[0]);
        }
        if (j3 != 0) {
            ArrayList arrayList3 = new ArrayList();
            for (String str4 : strArr2) {
                arrayList3.add(str4);
            }
            arrayList3.add(String.valueOf(j3));
            strArr2 = (String[]) arrayList3.toArray(new String[0]);
        }
        if (i != 0) {
            if (i == 2) {
                strArr2[0] = "Expense";
                strArr2[1] = "Expense";
                strArr2[2] = "Expense";
            } else if (i == 1) {
                strArr2[0] = "Income";
                strArr2[1] = "Income";
                strArr2[2] = "Income";
            } else if (i == 3) {
                strArr2[0] = BuildConfig.FLAVOR;
                strArr2[1] = BuildConfig.FLAVOR;
                strArr2[2] = "Transfer";
            }
        }
        if ((i != 0 && j != 0) || (i != 0 && j2 != 0)) {
            if (i == 2) {
                strArr2[0] = "Expense";
                strArr2[1] = "Expense";
                strArr2[2] = "Expense";
            } else if (i == 1) {
                strArr2[0] = "Income";
                strArr2[1] = "Income";
                strArr2[2] = "Income";
            } else if (i == 3) {
                strArr2[0] = BuildConfig.FLAVOR;
                strArr2[1] = BuildConfig.FLAVOR;
                strArr2[2] = "Transfer";
            }
        }
        return strArr2;
    }

    public static String m(String str, long j, long j2) {
        if (j != 0) {
            str = str + " and accountid = ? ";
        }
        if (j2 == 0) {
            return str;
        }
        return str + " and categoryid = ?";
    }

    public static String n(String str, long j, long j2, String str2, long j3, String str3) {
        if (j != 0) {
            str = str + " and accountid = ? ";
        }
        if (j2 != 0) {
            str = str + " and categoryid = ?";
        }
        if (j3 != 0) {
            str = str + " and eventid = ?";
        }
        if (!str2.equals(BuildConfig.FLAVOR)) {
            str = str + " and tag like '%" + str2 + "%'";
        }
        if (str3.equalsIgnoreCase(BuildConfig.FLAVOR) || !str3.contains("~")) {
            return str;
        }
        String[] strArrSplit = str3.split("~");
        return str + " and abs(vchamount) >= " + strArrSplit[0] + " and abs(vchamount) <= " + strArrSplit[1];
    }
}
