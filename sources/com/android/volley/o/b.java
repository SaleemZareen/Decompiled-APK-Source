package com.android.volley.o;

import com.android.volley.AuthFailureError;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.apache.http.q;
import org.apache.http.v;

/* JADX INFO: compiled from: BaseHttpStack.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i {
    @Override // com.android.volley.o.i
    @Deprecated
    public final q a(com.android.volley.i<?> iVar, Map<String, String> map) throws IOException, AuthFailureError {
        h hVarB = b(iVar, map);
        org.apache.http.f0.h hVar = new org.apache.http.f0.h(new org.apache.http.f0.n(new v("HTTP", 1, 1), hVarB.d(), BuildConfig.FLAVOR));
        ArrayList arrayList = new ArrayList();
        for (com.android.volley.e eVar : hVarB.c()) {
            arrayList.add(new org.apache.http.f0.b(eVar.a(), eVar.b()));
        }
        hVar.B((org.apache.http.d[]) arrayList.toArray(new org.apache.http.d[arrayList.size()]));
        InputStream inputStreamA = hVarB.a();
        if (inputStreamA != null) {
            org.apache.http.c0.b bVar = new org.apache.http.c0.b();
            bVar.s(inputStreamA);
            bVar.t(hVarB.b());
            hVar.d(bVar);
        }
        return hVar;
    }

    public abstract h b(com.android.volley.i<?> iVar, Map<String, String> map) throws IOException, AuthFailureError;
}
