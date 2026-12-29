package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f5009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Scope> f5010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Scope> f5011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<com.google.android.gms.common.api.a<?>, a0> f5012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5014f;
    private final b.d.a.c.e.a g;
    private Integer h;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f5015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a.e.b<Scope> f5016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f5017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f5018d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b.d.a.c.e.a f5019e = b.d.a.c.e.a.o;

        public d a() {
            return new d(this.f5015a, this.f5016b, null, 0, null, this.f5017c, this.f5018d, this.f5019e, false);
        }

        public a b(String str) {
            this.f5017c = str;
            return this;
        }

        public final a c(Collection<Scope> collection) {
            if (this.f5016b == null) {
                this.f5016b = new a.e.b<>();
            }
            this.f5016b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f5015a = account;
            return this;
        }

        public final a e(String str) {
            this.f5018d = str;
            return this;
        }
    }

    public d(Account account, Set<Scope> set, Map<com.google.android.gms.common.api.a<?>, a0> map, int i, View view, String str, String str2, b.d.a.c.e.a aVar, boolean z) {
        this.f5009a = account;
        Set<Scope> setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f5010b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f5012d = map;
        this.f5013e = str;
        this.f5014f = str2;
        this.g = aVar == null ? b.d.a.c.e.a.o : aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator<a0> it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().f4998a);
        }
        this.f5011c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f5009a;
    }

    @Deprecated
    public String b() {
        Account account = this.f5009a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account c() {
        Account account = this.f5009a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set<Scope> d() {
        return this.f5011c;
    }

    public Set<Scope> e(com.google.android.gms.common.api.a<?> aVar) {
        a0 a0Var = this.f5012d.get(aVar);
        if (a0Var == null || a0Var.f4998a.isEmpty()) {
            return this.f5010b;
        }
        HashSet hashSet = new HashSet(this.f5010b);
        hashSet.addAll(a0Var.f4998a);
        return hashSet;
    }

    public String f() {
        return this.f5013e;
    }

    public Set<Scope> g() {
        return this.f5010b;
    }

    public final b.d.a.c.e.a h() {
        return this.g;
    }

    public final Integer i() {
        return this.h;
    }

    public final String j() {
        return this.f5014f;
    }

    public final Map<com.google.android.gms.common.api.a<?>, a0> k() {
        return this.f5012d;
    }

    public final void l(Integer num) {
        this.h = num;
    }
}
