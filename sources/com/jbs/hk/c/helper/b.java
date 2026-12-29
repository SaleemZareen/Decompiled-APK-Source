package com.jbs.hk.c.helper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.jbs.hk.c.database.Hkb_account;
import com.jbs.hk.c.database.Hkb_budget;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.database.Hkb_event;
import com.jbs.hk.c.database.Hkb_goal;
import com.jbs.hk.c.database.Hkb_goal_trx;
import com.jbs.hk.c.database.Hkb_voucher;
import com.orm.SugarDb;
import com.orm.SugarRecord;
import java.util.List;

/* JADX INFO: compiled from: BackupRestoreQueryUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static List<Hkb_account> a(String str, String str2) {
        return SugarRecord.find(Hkb_account.class, "sync = ?", str);
    }

    public static List<Hkb_budget> b(String str, String str2) {
        return SugarRecord.find(Hkb_budget.class, "sync = ?", str);
    }

    public static List<Hkb_category> c(String str, String str2) {
        return SugarRecord.find(Hkb_category.class, "sync = ?", str);
    }

    public static List<Hkb_event> d(String str, String str2) {
        return SugarRecord.find(Hkb_event.class, "sync = ?", str);
    }

    public static List<Hkb_goal_trx> e(String str, String str2) {
        return SugarRecord.find(Hkb_goal_trx.class, "sync = ?", str);
    }

    public static List<Hkb_goal> f(String str, String str2) {
        return SugarRecord.find(Hkb_goal.class, "sync = ?", str);
    }

    public static List<Hkb_voucher> g(String str, String str2) {
        return SugarRecord.find(Hkb_voucher.class, "sync = ?", str);
    }

    public static double h(Context context) {
        SQLiteDatabase sQLiteDatabaseA = new SugarDb(context).a();
        String str = "update hkbaccount set sync = 0;update hkbcategory set sync = 0;update hkbevent set sync = 0;update hkbvoucher set sync = 0;";
        sQLiteDatabaseA.execSQL("update hkbaccount set sync = 0;");
        sQLiteDatabaseA.execSQL("update hkbcategory set sync = 0;");
        sQLiteDatabaseA.execSQL("update hkbevent set sync = 0;");
        sQLiteDatabaseA.execSQL("update hkbbudget set sync = 0;");
        sQLiteDatabaseA.execSQL("update hkbgoal set sync = 0;");
        sQLiteDatabaseA.execSQL("update hkbgoaltrx set sync = 0;");
        sQLiteDatabaseA.execSQL("update hkbvoucher set sync = 0;");
        return 1.0d;
    }
}
