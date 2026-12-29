package com.jbs.hk.c.database;

import com.orm.SugarRecord;

/* JADX INFO: loaded from: classes2.dex */
public class Hkb_budget extends SugarRecord {
    int active = 1;
    int budgetmonth;
    double budgetvalue;
    int budgetyear;
    long categoryid;
    String flex1;
    String flex2;
    String flex3;
    String flex4;
    String flex5;
    String flex6;
    String flex7;
    int sync;

    public Hkb_budget() {
    }

    public int getActive() {
        return this.active;
    }

    public int getBudgetmonth() {
        return this.budgetmonth;
    }

    public double getBudgetvalue() {
        return this.budgetvalue;
    }

    public int getBudgetyear() {
        return this.budgetyear;
    }

    public long getCategoryid() {
        return this.categoryid;
    }

    public int getSync() {
        return this.sync;
    }

    public void setActive(int i) {
        this.active = i;
    }

    public void setBudgetmonth(int i) {
        this.budgetmonth = i;
    }

    public void setBudgetvalue(double d2) {
        this.budgetvalue = d2;
    }

    public void setBudgetyear(int i) {
        this.budgetyear = i;
    }

    public void setCategoryid(int i) {
        this.categoryid = i;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public String toString() {
        return "Hkb_budget{categoryid=" + this.categoryid + ", budgetvalue=" + this.budgetvalue + ", budgetmonth=" + this.budgetmonth + ", budgetyear=" + this.budgetyear + ", sync=" + this.sync + ", active=" + this.active + '}';
    }

    public Hkb_budget(long j, double d2, int i, int i2) {
        this.categoryid = j;
        this.budgetvalue = d2;
        this.budgetmonth = i;
        this.budgetyear = i2;
    }
}
