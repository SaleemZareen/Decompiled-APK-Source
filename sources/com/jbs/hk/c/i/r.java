package com.jbs.hk.c.i;

import com.jbs.hk.c.database.Hkb_account;
import com.jbs.hk.c.database.Hkb_budget;
import com.jbs.hk.c.database.Hkb_category;
import com.jbs.hk.c.database.Hkb_event;
import com.jbs.hk.c.database.Hkb_goal;
import com.jbs.hk.c.database.Hkb_goal_trx;
import com.jbs.hk.c.database.Hkb_voucher;
import java.util.List;

/* JADX INFO: compiled from: UnsyncedRecordListModel.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static r i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<Hkb_voucher> f11128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<Hkb_account> f11129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<Hkb_goal> f11130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<Hkb_goal_trx> f11131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<Hkb_event> f11132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Hkb_budget> f11133f;
    public List<Hkb_category> g;
    private int h = 0;

    public static r h() {
        if (i == null) {
            i = new r();
        }
        return i;
    }

    private void l(int i2) {
        this.h = i2;
    }

    public synchronized void a() {
        this.h--;
    }

    public List<Hkb_account> b() {
        return this.f11129b;
    }

    public List<Hkb_budget> c() {
        return this.f11133f;
    }

    public List<Hkb_category> d() {
        return this.g;
    }

    public List<Hkb_event> e() {
        return this.f11132e;
    }

    public List<Hkb_goal_trx> f() {
        return this.f11131d;
    }

    public List<Hkb_goal> g() {
        return this.f11130c;
    }

    public synchronized int i() {
        return this.h;
    }

    public List<Hkb_voucher> j() {
        return this.f11128a;
    }

    public int k() {
        this.f11129b = com.jbs.hk.c.helper.b.a(String.valueOf(0), String.valueOf(2));
        this.g = com.jbs.hk.c.helper.b.c(String.valueOf(0), String.valueOf(2));
        this.f11132e = com.jbs.hk.c.helper.b.d(String.valueOf(0), String.valueOf(2));
        this.f11133f = com.jbs.hk.c.helper.b.b(String.valueOf(0), String.valueOf(2));
        this.f11130c = com.jbs.hk.c.helper.b.f(String.valueOf(0), String.valueOf(2));
        this.f11131d = com.jbs.hk.c.helper.b.e(String.valueOf(0), String.valueOf(2));
        List<Hkb_voucher> listG = com.jbs.hk.c.helper.b.g(String.valueOf(0), String.valueOf(2));
        this.f11128a = listG;
        l(listG.size() + this.f11129b.size() + this.f11130c.size() + this.f11131d.size() + this.g.size() + this.f11132e.size() + this.f11133f.size());
        return this.h;
    }
}
