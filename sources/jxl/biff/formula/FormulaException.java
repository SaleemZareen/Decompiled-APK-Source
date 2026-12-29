package jxl.biff.formula;

import jxl.JXLException;

/* JADX INFO: loaded from: classes2.dex */
public class FormulaException extends JXLException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a f11767f = new a("Unrecognized token");
    static final a g = new a("Unrecognized function");
    public static final a h = new a("Only biff8 formulas are supported");
    static final a i = new a("Lexical error:  ");
    static final a j = new a("Incorrect arguments supplied to function");
    static final a k = new a("Could not find sheet");
    static final a l = new a("Could not find named cell");

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11768a;

        a(String str) {
            this.f11768a = str;
        }
    }

    public FormulaException(a aVar) {
        super(aVar.f11768a);
    }

    public FormulaException(a aVar, int i2) {
        super(aVar.f11768a + " " + i2);
    }

    public FormulaException(a aVar, String str) {
        super(aVar.f11768a + " " + str);
    }
}
