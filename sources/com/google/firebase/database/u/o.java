package com.google.firebase.database.u;

import com.google.firebase.database.DatabaseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: NodeUtilities.java */
/* JADX INFO: loaded from: classes.dex */
public class o {
    public static n a(Object obj) throws DatabaseException {
        return b(obj, r.a());
    }

    public static n b(Object obj, n nVar) throws DatabaseException {
        HashMap map;
        try {
            if (obj instanceof Map) {
                Map map2 = (Map) obj;
                if (map2.containsKey(".priority")) {
                    nVar = r.d(map2.get(".priority"));
                }
                if (map2.containsKey(".value")) {
                    obj = map2.get(".value");
                }
            }
            if (obj == null) {
                return g.Q();
            }
            if (obj instanceof String) {
                return new t((String) obj, nVar);
            }
            if (obj instanceof Long) {
                return new l((Long) obj, nVar);
            }
            if (obj instanceof Integer) {
                return new l(Long.valueOf(((Integer) obj).intValue()), nVar);
            }
            if (obj instanceof Double) {
                return new f((Double) obj, nVar);
            }
            if (obj instanceof Boolean) {
                return new a((Boolean) obj, nVar);
            }
            if (!(obj instanceof Map) && !(obj instanceof List)) {
                throw new DatabaseException("Failed to parse node with class " + obj.getClass().toString());
            }
            if (obj instanceof Map) {
                Map map3 = (Map) obj;
                if (map3.containsKey(".sv")) {
                    return new e(map3, nVar);
                }
                map = new HashMap(map3.size());
                for (String str : map3.keySet()) {
                    if (!str.startsWith(".")) {
                        n nVarA = a(map3.get(str));
                        if (!nVarA.isEmpty()) {
                            map.put(b.i(str), nVarA);
                        }
                    }
                }
            } else {
                List list = (List) obj;
                map = new HashMap(list.size());
                for (int i = 0; i < list.size(); i++) {
                    String str2 = BuildConfig.FLAVOR + i;
                    n nVarA2 = a(list.get(i));
                    if (!nVarA2.isEmpty()) {
                        map.put(b.i(str2), nVarA2);
                    }
                }
            }
            return map.isEmpty() ? g.Q() : new c(com.google.firebase.database.q.c.a.c(map, c.i), nVar);
        } catch (ClassCastException e2) {
            throw new DatabaseException("Failed to parse node", e2);
        }
    }

    public static int c(b bVar, n nVar, b bVar2, n nVar2) {
        int iCompareTo = nVar.compareTo(nVar2);
        return iCompareTo != 0 ? iCompareTo : bVar.compareTo(bVar2);
    }
}
