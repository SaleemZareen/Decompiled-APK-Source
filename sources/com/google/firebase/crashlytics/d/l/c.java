package com.google.firebase.crashlytics.d.l;

import android.content.Context;
import b.d.a.a.e;
import b.d.a.a.f;
import b.d.a.a.g;
import b.d.a.a.i.r;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.k;
import com.google.firebase.crashlytics.d.g.o;
import com.google.firebase.crashlytics.d.i.v;
import com.google.firebase.crashlytics.d.i.x.h;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f8516b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f8517c = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f8518d = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e<v, byte[]> f8519e = b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f<v> f8520a;

    c(f<v> fVar, e<v, byte[]> eVar) {
        this.f8520a = fVar;
    }

    public static c a(Context context) {
        r.f(context);
        g gVarG = r.c().g(new com.google.android.datatransport.cct.a(f8517c, f8518d));
        b.d.a.a.b bVarB = b.d.a.a.b.b("json");
        e<v, byte[]> eVar = f8519e;
        return new c(gVarG.b("FIREBASE_CRASHLYTICS_REPORT", v.class, bVarB, eVar), eVar);
    }

    static /* synthetic */ void b(k kVar, o oVar, Exception exc) {
        if (exc != null) {
            kVar.d(exc);
        } else {
            kVar.e(oVar);
        }
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public j<o> e(o oVar) {
        v vVarB = oVar.b();
        k kVar = new k();
        this.f8520a.b(b.d.a.a.c.f(vVarB), a.b(kVar, oVar));
        return kVar.a();
    }
}
