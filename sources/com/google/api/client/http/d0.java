package com.google.api.client.http;

import b.d.b.a.d.e0;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: UrlEncodedParser.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 implements b.d.b.a.d.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7741a;

    static {
        o oVar = new o("application/x-www-form-urlencoded");
        oVar.l(b.d.b.a.d.g.f2757a);
        f7741a = oVar.a();
    }

    public static void b(Reader reader, Object obj) throws IOException {
        int i;
        Class<?> cls = obj.getClass();
        b.d.b.a.d.h hVarF = b.d.b.a.d.h.f(cls);
        List listAsList = Arrays.asList(cls);
        b.d.b.a.d.m mVar = b.d.b.a.d.m.class.isAssignableFrom(cls) ? (b.d.b.a.d.m) obj : null;
        Map map = Map.class.isAssignableFrom(cls) ? (Map) obj : null;
        b.d.b.a.d.b bVar = new b.d.b.a.d.b(obj);
        StringWriter stringWriter = new StringWriter();
        StringWriter stringWriter2 = new StringWriter();
        do {
            boolean z = true;
            while (true) {
                i = reader.read();
                if (i == -1 || i == 38) {
                    break;
                }
                if (i != 61) {
                    if (z) {
                        stringWriter.write(i);
                    } else {
                        stringWriter2.write(i);
                    }
                } else if (z) {
                    z = false;
                } else {
                    stringWriter2.write(i);
                }
            }
            String strA = b.d.b.a.d.g0.a.a(stringWriter.toString());
            if (strA.length() != 0) {
                String strA2 = b.d.b.a.d.g0.a.a(stringWriter2.toString());
                b.d.b.a.d.l lVarB = hVarF.b(strA);
                if (lVarB != null) {
                    Type typeK = b.d.b.a.d.i.k(listAsList, lVarB.d());
                    if (e0.j(typeK)) {
                        Class<?> clsF = e0.f(listAsList, e0.b(typeK));
                        bVar.a(lVarB.b(), clsF, d(clsF, listAsList, strA2));
                    } else if (e0.k(e0.f(listAsList, typeK), Iterable.class)) {
                        Collection<Object> collectionG = (Collection) lVarB.g(obj);
                        if (collectionG == null) {
                            collectionG = b.d.b.a.d.i.g(typeK);
                            lVarB.m(obj, collectionG);
                        }
                        collectionG.add(d(typeK == Object.class ? null : e0.d(typeK), listAsList, strA2));
                    } else {
                        lVarB.m(obj, d(typeK, listAsList, strA2));
                    }
                } else if (map != null) {
                    ArrayList arrayList = (ArrayList) map.get(strA);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        if (mVar != null) {
                            mVar.e(strA, arrayList);
                        } else {
                            map.put(strA, arrayList);
                        }
                    }
                    arrayList.add(strA2);
                }
            }
            stringWriter = new StringWriter();
            stringWriter2 = new StringWriter();
        } while (i != -1);
        bVar.b();
    }

    public static void c(String str, Object obj) {
        if (str == null) {
            return;
        }
        try {
            b(new StringReader(str), obj);
        } catch (IOException e2) {
            b.d.b.a.d.d0.a(e2);
            throw null;
        }
    }

    private static Object d(Type type, List<Type> list, String str) {
        return b.d.b.a.d.i.j(b.d.b.a.d.i.k(list, type), str);
    }
}
