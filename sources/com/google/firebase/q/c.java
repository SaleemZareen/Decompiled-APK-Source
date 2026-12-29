package com.google.firebase.q;

import com.google.firebase.components.q;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f9503b;

    c(Set<f> set, d dVar) {
        this.f9502a = d(set);
        this.f9503b = dVar;
    }

    public static com.google.firebase.components.d<i> b() {
        com.google.firebase.components.d.b bVarA = com.google.firebase.components.d.a(i.class);
        bVarA.b(q.k(f.class));
        bVarA.f(b.b());
        return bVarA.d();
    }

    static /* synthetic */ i c(com.google.firebase.components.e eVar) {
        return new c(eVar.b(f.class), d.a());
    }

    private static String d(Set<f> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb.append(next.b());
            sb.append('/');
            sb.append(next.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.q.i
    public String a() {
        if (this.f9503b.b().isEmpty()) {
            return this.f9502a;
        }
        return this.f9502a + ' ' + d(this.f9503b.b());
    }
}
