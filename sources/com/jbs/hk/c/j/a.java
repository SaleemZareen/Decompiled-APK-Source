package com.jbs.hk.c.j;

import java.util.Map;
import retrofit2.d;
import retrofit2.z.c;
import retrofit2.z.e;
import retrofit2.z.j;
import retrofit2.z.o;

/* JADX INFO: compiled from: BackupAndRestoreApiService.java */
/* JADX INFO: loaded from: classes2.dex */
public interface a {
    @e
    @o("/goal/trx/save")
    d<String> a(@j Map<String, String> map, @c("u") String str);

    @e
    @o("/budget/save")
    d<String> b(@j Map<String, String> map, @c("u") String str);

    @e
    @o("/saving/save")
    d<String> c(@j Map<String, String> map, @c("u") String str);

    @e
    @o("/transactions/save")
    d<String> d(@j Map<String, String> map, @c("u") String str);

    @e
    @o("/account/save")
    d<String> e(@j Map<String, String> map, @c("u") String str);

    @e
    @o("/event/save")
    d<String> f(@j Map<String, String> map, @c("u") String str);

    @e
    @o("/category/save")
    d<String> g(@j Map<String, String> map, @c("u") String str);
}
