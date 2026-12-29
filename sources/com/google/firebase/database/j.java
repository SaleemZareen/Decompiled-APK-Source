package com.google.firebase.database;

import com.google.firebase.database.s.s;
import com.google.firebase.database.s.z;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: MutableData.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f8574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.l f8575b;

    j(com.google.firebase.database.u.n nVar) {
        this(new s(nVar), new com.google.firebase.database.s.l(BuildConfig.FLAVOR));
    }

    com.google.firebase.database.u.n a() {
        return this.f8574a.a(this.f8575b);
    }

    public Object b() {
        return a().getValue();
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f8574a.equals(jVar.f8574a) && this.f8575b.equals(jVar.f8575b)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        com.google.firebase.database.u.b bVarU = this.f8575b.U();
        StringBuilder sb = new StringBuilder();
        sb.append("MutableData { key = ");
        sb.append(bVarU != null ? bVarU.g() : "<none>");
        sb.append(", value = ");
        sb.append(this.f8574a.b().u1(true));
        sb.append(" }");
        return sb.toString();
    }

    private j(s sVar, com.google.firebase.database.s.l lVar) {
        this.f8574a = sVar;
        this.f8575b = lVar;
        z.g(lVar, b());
    }
}
