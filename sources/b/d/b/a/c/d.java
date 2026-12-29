package b.d.b.a.c;

import b.d.b.a.d.e0;
import b.d.b.a.d.k;
import b.d.b.a.d.l;
import b.d.b.a.d.m;
import b.d.b.a.d.x;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    private void d(boolean z, Object obj) throws IOException {
        boolean z2;
        if (obj == null) {
            return;
        }
        Class<?> cls = obj.getClass();
        if (b.d.b.a.d.i.c(obj)) {
            i();
            return;
        }
        if (obj instanceof String) {
            r((String) obj);
            return;
        }
        if (obj instanceof Number) {
            if (z) {
                r(obj.toString());
                return;
            }
            if (obj instanceof BigDecimal) {
                n((BigDecimal) obj);
                return;
            }
            if (obj instanceof BigInteger) {
                o((BigInteger) obj);
                return;
            }
            if (obj instanceof Long) {
                m(((Long) obj).longValue());
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Number) obj).floatValue();
                x.a((Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue)) ? false : true);
                k(fFloatValue);
                return;
            } else {
                if ((obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) {
                    l(((Number) obj).intValue());
                    return;
                }
                double dDoubleValue = ((Number) obj).doubleValue();
                x.a((Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? false : true);
                j(dDoubleValue);
                return;
            }
        }
        if (obj instanceof Boolean) {
            e(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof k) {
            r(((k) obj).c());
            return;
        }
        if ((obj instanceof Iterable) || cls.isArray()) {
            p();
            Iterator it = e0.l(obj).iterator();
            while (it.hasNext()) {
                d(z, it.next());
            }
            f();
            return;
        }
        if (cls.isEnum()) {
            String strE = l.j((Enum) obj).e();
            if (strE == null) {
                i();
                return;
            } else {
                r(strE);
                return;
            }
        }
        q();
        boolean z3 = (obj instanceof Map) && !(obj instanceof m);
        b.d.b.a.d.h hVarF = z3 ? null : b.d.b.a.d.h.f(cls);
        for (Map.Entry<String, Object> entry : b.d.b.a.d.i.f(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String key = entry.getKey();
                if (z3) {
                    z2 = z;
                } else {
                    Field fieldA = hVarF.a(key);
                    z2 = (fieldA == null || fieldA.getAnnotation(h.class) == null) ? false : true;
                }
                h(key);
                d(z2, value);
            }
        }
        g();
    }

    public abstract void a() throws IOException;

    public abstract void b() throws IOException;

    public final void c(Object obj) throws IOException {
        d(false, obj);
    }

    public abstract void e(boolean z) throws IOException;

    public abstract void f() throws IOException;

    public abstract void g() throws IOException;

    public abstract void h(String str) throws IOException;

    public abstract void i() throws IOException;

    public abstract void j(double d2) throws IOException;

    public abstract void k(float f2) throws IOException;

    public abstract void l(int i) throws IOException;

    public abstract void m(long j) throws IOException;

    public abstract void n(BigDecimal bigDecimal) throws IOException;

    public abstract void o(BigInteger bigInteger) throws IOException;

    public abstract void p() throws IOException;

    public abstract void q() throws IOException;

    public abstract void r(String str) throws IOException;
}
