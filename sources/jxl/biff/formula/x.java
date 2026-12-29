package jxl.biff.formula;

import java.util.HashMap;
import java.util.Locale;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: FunctionNames.java */
/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f11831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f11832b;

    static {
        jxl.common.b.a(x.class);
    }

    public x(Locale locale) {
        ResourceBundle bundle = ResourceBundle.getBundle("functions", locale);
        w[] wVarArrD = w.d();
        this.f11831a = new HashMap(wVarArrD.length);
        this.f11832b = new HashMap(wVarArrD.length);
        for (w wVar : wVarArrD) {
            String strG = wVar.g();
            String string = strG.length() != 0 ? bundle.getString(strG) : null;
            if (string != null) {
                this.f11831a.put(wVar, string);
                this.f11832b.put(string, wVar);
            }
        }
    }

    w a(String str) {
        return (w) this.f11832b.get(str);
    }

    String b(w wVar) {
        return (String) this.f11831a.get(wVar);
    }
}
