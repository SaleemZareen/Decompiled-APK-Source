package com.jbs.hk.c.database;

import com.orm.SugarRecord;

/* JADX INFO: loaded from: classes2.dex */
public class Core_area extends SugarRecord {
    private int area_id;
    private String area_name;
    private String city_code;
    private int city_id;

    public Core_area(int i, int i2, String str, String str2) {
        this.area_id = i;
        this.city_id = i2;
        this.area_name = str;
        this.city_code = str2;
    }

    public int getArea_id() {
        return this.area_id;
    }

    public String getArea_name() {
        return this.area_name;
    }

    public String getCity_code() {
        return this.city_code;
    }

    public int getCity_id() {
        return this.city_id;
    }

    public void setArea_id(int i) {
        this.area_id = i;
    }

    public void setArea_name(String str) {
        this.area_name = str;
    }

    public void setCity_code(String str) {
        this.city_code = str;
    }

    public void setCity_id(int i) {
        this.city_id = i;
    }

    public Core_area() {
    }
}
