package com.google.firebase.database.s;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: RepoInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8930c;

    public void a(com.google.firebase.l.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f8928a = aVar.a() + ":" + aVar.b();
        this.f8929b = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f8929b == oVar.f8929b && this.f8928a.equals(oVar.f8928a)) {
            return this.f8930c.equals(oVar.f8930c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f8928a.hashCode() * 31) + (this.f8929b ? 1 : 0)) * 31) + this.f8930c.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("http");
        sb.append(this.f8929b ? "s" : BuildConfig.FLAVOR);
        sb.append("://");
        sb.append(this.f8928a);
        return sb.toString();
    }
}
