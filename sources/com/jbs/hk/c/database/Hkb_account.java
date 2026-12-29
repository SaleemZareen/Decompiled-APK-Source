package com.jbs.hk.c.database;

import com.orm.SugarRecord;

/* JADX INFO: loaded from: classes2.dex */
public class Hkb_account extends SugarRecord {
    String accnature;
    String account_currency;
    String acctype;
    int active;
    double balance_amount;
    String bank_name;
    String boxcolor;
    String boxicon;
    String descr;
    String flex1;
    String flex2;
    String flex3;
    String flex4;
    String flex5;
    String flex6;
    String glaccno;
    double openingbalance;
    int sync;
    int system_defined;
    String title;
    int user_id;

    public Hkb_account(String str, double d2, int i) {
        this.title = str;
        this.balance_amount = d2;
        this.user_id = i;
        this.active = 1;
    }

    public String getAccnature() {
        return this.accnature;
    }

    public String getAccount_currency() {
        return this.account_currency;
    }

    public String getAcctype() {
        return this.acctype;
    }

    public int getActive() {
        return this.active;
    }

    public double getBalance_amount() {
        return this.balance_amount;
    }

    public String getBank_name() {
        return this.bank_name;
    }

    public String getBoxcolor() {
        return this.boxcolor;
    }

    public String getBoxicon() {
        return this.boxicon;
    }

    public String getDescr() {
        return this.descr;
    }

    public String getFlex1() {
        return this.flex1;
    }

    public String getFlex2() {
        return this.flex2;
    }

    public String getGlaccno() {
        return this.glaccno;
    }

    public double getOpeningbalance() {
        return this.openingbalance;
    }

    public int getSync() {
        return this.sync;
    }

    public int getSystem_defined() {
        return this.system_defined;
    }

    public String getTitle() {
        return this.title;
    }

    public int getUser_id() {
        return this.user_id;
    }

    public void setAccnature(String str) {
        this.accnature = str;
    }

    public void setAccount_currency(String str) {
        this.account_currency = str;
    }

    public void setAcctype(String str) {
        this.acctype = str;
    }

    public void setActive(int i) {
        this.active = i;
    }

    public void setBalance_amount(double d2) {
        this.balance_amount = d2;
    }

    public void setBank_name(String str) {
        this.bank_name = str;
    }

    public void setBoxcolor(String str) {
        this.boxcolor = str;
    }

    public void setBoxicon(String str) {
        this.boxicon = str;
    }

    public void setDescr(String str) {
        this.descr = str;
    }

    public void setFlex1(String str) {
        this.flex1 = str;
    }

    public void setFlex2(String str) {
        this.flex2 = str;
    }

    public void setGlaccno(String str) {
        this.glaccno = str;
    }

    public void setOpeningbalance(double d2) {
        this.openingbalance = d2;
    }

    public void setSync(int i) {
        this.sync = i;
    }

    public void setSystem_defined(int i) {
        this.system_defined = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUser_id(int i) {
        this.user_id = i;
    }

    public String toString() {
        return "Hkb_account{title='" + this.title + "', balance_amount=" + this.balance_amount + ", user_id=" + this.user_id + ", active=" + this.active + ", sync=" + this.sync + ", bank_name='" + this.bank_name + "', account_currency='" + this.account_currency + "', system_defined=" + this.system_defined + ", acctype='" + this.acctype + "', glaccno='" + this.glaccno + "', accnature='" + this.accnature + "', descr='" + this.descr + "', boxicon='" + this.boxicon + "', flex1='" + this.flex1 + "', flex2='" + this.flex2 + "', boxcolor='" + this.boxcolor + "', openingbalance=" + this.openingbalance + ", flex3='" + this.flex3 + "', flex4='" + this.flex4 + "', flex5='" + this.flex5 + "', flex6='" + this.flex6 + "'}";
    }

    public Hkb_account(String str, double d2, int i, String str2, String str3, int i2) {
        this.title = str;
        this.balance_amount = d2;
        this.user_id = i;
        this.boxcolor = str2;
        this.boxicon = str3;
        this.active = i2;
    }

    public Hkb_account(String str, double d2, int i, String str2, String str3, int i2, double d3) {
        this.title = str;
        this.balance_amount = d2;
        this.user_id = i;
        this.boxcolor = str2;
        this.boxicon = str3;
        this.active = i2;
        this.openingbalance = d3;
    }

    public Hkb_account() {
    }
}
