package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hf f6030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o1 f6031b;

    private p1(o1 o1Var) {
        ge geVar = ge.f5875b;
        this.f6031b = o1Var;
        this.f6030a = geVar;
    }

    public static p1 a(char c2) {
        return new p1(new om(new ad('.')));
    }

    public static p1 b(String str) {
        zg zgVarB = rk.b("[.-]");
        if (!((ch) zgVarB.a(BuildConfig.FLAVOR)).f5786a.matches()) {
            return new p1(new c0(zgVarB));
        }
        throw new IllegalArgumentException(q1.c("The pattern may not match the empty string: %s", zgVarB));
    }

    public final List<String> c(CharSequence charSequence) {
        Objects.requireNonNull(charSequence);
        Iterator<String> itA = this.f6031b.a(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (itA.hasNext()) {
            arrayList.add(itA.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
