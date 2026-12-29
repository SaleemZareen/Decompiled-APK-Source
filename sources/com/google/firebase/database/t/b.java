package com.google.firebase.database.t;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: DefaultLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<String> f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a f8979b;

    /* JADX INFO: compiled from: DefaultLogger.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8980a;

        static {
            int[] iArr = new int[d.a.values().length];
            f8980a = iArr;
            try {
                iArr[d.a.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8980a[d.a.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8980a[d.a.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8980a[d.a.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public b(d.a aVar, List<String> list) {
        if (list != null) {
            this.f8978a = new HashSet(list);
        } else {
            this.f8978a = null;
        }
        this.f8979b = aVar;
    }

    @Override // com.google.firebase.database.t.d
    public void a(d.a aVar, String str, String str2, long j) {
        if (g(aVar, str)) {
            c(aVar, str, str2, j);
            int i = a.f8980a[aVar.ordinal()];
            if (i == 1) {
                e(str, str2);
                return;
            }
            if (i == 2) {
                h(str, str2);
            } else if (i == 3) {
                f(str, str2);
            } else {
                if (i != 4) {
                    throw new RuntimeException("Should not reach here!");
                }
                d(str, str2);
            }
        }
    }

    @Override // com.google.firebase.database.t.d
    public d.a b() {
        return this.f8979b;
    }

    protected String c(d.a aVar, String str, String str2, long j) {
        throw null;
    }

    protected void d(String str, String str2) {
        throw null;
    }

    protected void e(String str, String str2) {
        throw null;
    }

    protected void f(String str, String str2) {
        throw null;
    }

    protected boolean g(d.a aVar, String str) {
        return aVar.ordinal() >= this.f8979b.ordinal() && (this.f8978a == null || aVar.ordinal() > d.a.DEBUG.ordinal() || this.f8978a.contains(str));
    }

    protected void h(String str, String str2) {
        throw null;
    }
}
