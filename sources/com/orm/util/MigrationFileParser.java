package com.orm.util;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes2.dex */
public class MigrationFileParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11290a;

    public MigrationFileParser(String str) {
        this.f11290a = str.replaceAll("(\\/\\*([\\s\\S]*?)\\*\\/)|(--(.)*)|(\n)", BuildConfig.FLAVOR);
    }

    public String[] a() {
        return this.f11290a.split(";");
    }
}
