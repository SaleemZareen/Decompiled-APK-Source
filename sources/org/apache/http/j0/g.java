package org.apache.http.j0;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: EntityUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static void a(org.apache.http.j jVar) throws IOException {
        InputStream inputStreamM;
        if (jVar == null || !jVar.i() || (inputStreamM = jVar.m()) == null) {
            return;
        }
        inputStreamM.close();
    }
}
