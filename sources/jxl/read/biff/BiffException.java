package jxl.read.biff;

import jxl.JXLException;

/* JADX INFO: loaded from: classes2.dex */
public class BiffException extends JXLException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a f11984f = new a("The workbook is password protected");

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11985a;

        a(String str) {
            this.f11985a = str;
        }
    }

    public BiffException(a aVar) {
        super(aVar.f11985a);
    }
}
