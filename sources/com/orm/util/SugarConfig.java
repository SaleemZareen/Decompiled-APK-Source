package com.orm.util;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SugarConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Map<Class<?>, List<Field>> f11292a = new HashMap();

    public static List<Field> a(Class<?> cls) {
        if (f11292a.containsKey(cls)) {
            return Collections.synchronizedList(f11292a.get(cls));
        }
        return null;
    }

    public static void b(Class<?> cls, List<Field> list) {
        f11292a.put(cls, list);
    }
}
