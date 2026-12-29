package org.apache.http.client.o;

import java.nio.charset.Charset;
import org.apache.http.c0.f;
import org.apache.http.c0.h;
import org.apache.http.client.s.e;
import org.apache.http.i0.d;
import org.apache.http.u;

/* JADX INFO: compiled from: UrlEncodedFormEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends h {
    public a(Iterable<? extends u> iterable, Charset charset) {
        super(e.h(iterable, charset != null ? charset : d.f12627a), f.b("application/x-www-form-urlencoded", charset));
    }
}
