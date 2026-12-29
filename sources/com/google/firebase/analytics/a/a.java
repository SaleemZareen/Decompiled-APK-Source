package com.google.firebase.analytics.a;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.firebase.analytics.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0234a {
    }

    public interface b {
        void a(int i, Bundle bundle);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f7899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f7900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f7901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f7902d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f7903e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f7904f;
        public Bundle g;
        public String h;
        public Bundle i;
        public long j;
        public String k;
        public Bundle l;
        public long m;
        public boolean n;
        public long o;
    }

    Map<String, Object> a(boolean z);

    void b(c cVar);

    List<c> c(String str, String str2);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void d(String str, String str2, Object obj);

    InterfaceC0234a e(String str, b bVar);

    void f(String str, String str2, Bundle bundle);

    int g(String str);
}
