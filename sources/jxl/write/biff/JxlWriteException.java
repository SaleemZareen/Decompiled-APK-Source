package jxl.write.biff;

import jxl.write.WriteException;

/* JADX INFO: loaded from: classes2.dex */
public class JxlWriteException extends WriteException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static a f11986f = new a("Attempt to modify a referenced format");
    static a g = new a("Cell has already been added to a worksheet");
    static a h = new a("The maximum number of rows permitted on a worksheet been exceeded");
    static a i = new a("The maximum number of columns permitted on a worksheet has been exceeded");
    static a j = new a("Error encounted when copying additional property sets");

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11987a;

        a(String str) {
            this.f11987a = str;
        }
    }

    public JxlWriteException(a aVar) {
        super(aVar.f11987a);
    }
}
