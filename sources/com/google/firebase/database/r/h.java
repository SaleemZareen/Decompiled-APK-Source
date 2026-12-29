package com.google.firebase.database.r;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: PersistentConnection.java */
/* JADX INFO: loaded from: classes.dex */
public interface h {

    /* JADX INFO: compiled from: PersistentConnection.java */
    public interface a {
        void a();

        void b(boolean z);

        void c(Map<String, Object> map);

        void d(List<String> list, Object obj, boolean z, Long l);

        void e();

        void f(List<String> list, List<k> list2, Long l);
    }

    void a();

    void b(List<String> list, Object obj, l lVar);

    void d(List<String> list, Object obj, String str, l lVar);

    void e(String str);

    void f(List<String> list, Map<String, Object> map, g gVar, Long l, l lVar);

    void h(List<String> list, Map<String, Object> map, l lVar);

    void i(String str);

    void j(List<String> list, Map<String, Object> map);

    void m(String str);
}
