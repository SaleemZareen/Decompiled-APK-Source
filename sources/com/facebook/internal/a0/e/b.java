package com.facebook.internal.a0.e;

import com.facebook.GraphRequest;
import com.facebook.h;
import com.facebook.k;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: ErrorReportHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: ErrorReportHandler.java */
    static class a implements Comparator<com.facebook.internal.a0.e.a> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.facebook.internal.a0.e.a aVar, com.facebook.internal.a0.e.a aVar2) {
            return aVar.b(aVar2);
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.a0.e.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ErrorReportHandler.java */
    static class C0141b implements GraphRequest.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f3790a;

        C0141b(ArrayList arrayList) {
            this.f3790a = arrayList;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(k kVar) {
            try {
                if (kVar.g() == null && kVar.h().getBoolean("success")) {
                    for (int i = 0; this.f3790a.size() > i; i++) {
                        ((com.facebook.internal.a0.e.a) this.f3790a.get(i)).a();
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ErrorReportHandler.java */
    static class c implements FilenameFilter {
        c() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.matches(String.format("^%s[0-9]+.json$", "error_log_"));
        }
    }

    public static void a() {
        if (h.i()) {
            d();
        }
    }

    public static File[] b() {
        File fileC = com.facebook.internal.a0.c.c();
        return fileC == null ? new File[0] : fileC.listFiles(new c());
    }

    public static void c(String str) {
        try {
            new com.facebook.internal.a0.e.a(str).e();
        } catch (Exception unused) {
        }
    }

    public static void d() {
        File[] fileArrB = b();
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrB) {
            com.facebook.internal.a0.e.a aVar = new com.facebook.internal.a0.e.a(file);
            if (aVar.d()) {
                arrayList.add(aVar);
            }
        }
        Collections.sort(arrayList, new a());
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < arrayList.size() && i < 1000; i++) {
            jSONArray.put(arrayList.get(i));
        }
        com.facebook.internal.a0.c.h("error_reports", jSONArray, new C0141b(arrayList));
    }
}
