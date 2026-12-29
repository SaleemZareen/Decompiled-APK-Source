package kotlin.m.e.a;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    private static final d b(a aVar) {
        return (d) aVar.getClass().getAnnotation(d.class);
    }

    private static final int c(a aVar) {
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            kotlin.n.c.f.b(declaredField, "field");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(a aVar) {
        String strC;
        kotlin.n.c.f.c(aVar, "$this$getStackTraceElementImpl");
        d dVarB = b(aVar);
        if (dVarB == null) {
            return null;
        }
        a(1, dVarB.v());
        int iC = c(aVar);
        int i = iC < 0 ? -1 : dVarB.l()[iC];
        String strB = g.f12223c.b(aVar);
        if (strB == null) {
            strC = dVarB.c();
        } else {
            strC = strB + '/' + dVarB.c();
        }
        return new StackTraceElement(strC, dVarB.m(), dVarB.f(), i);
    }
}
