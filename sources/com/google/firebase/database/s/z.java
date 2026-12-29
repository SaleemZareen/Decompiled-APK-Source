package com.google.firebase.database.s;

import com.google.firebase.database.DatabaseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ValidationPath.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f8976a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8977b;

    private z(l lVar) throws DatabaseException {
        this.f8977b = 0;
        Iterator<com.google.firebase.database.u.b> it = lVar.iterator();
        while (it.hasNext()) {
            this.f8976a.add(it.next().g());
        }
        this.f8977b = Math.max(1, this.f8976a.size());
        for (int i = 0; i < this.f8976a.size(); i++) {
            this.f8977b += f(this.f8976a.get(i));
        }
        a();
    }

    private void a() throws DatabaseException {
        if (this.f8977b > 768) {
            throw new DatabaseException("Data has a key path longer than 768 bytes (" + this.f8977b + ").");
        }
        if (this.f8976a.size() <= 32) {
            return;
        }
        throw new DatabaseException("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle " + e());
    }

    private static String b(String str, List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(str);
            }
            sb.append(list.get(i));
        }
        return sb.toString();
    }

    private String c() {
        List<String> list = this.f8976a;
        String strRemove = list.remove(list.size() - 1);
        this.f8977b -= f(strRemove);
        if (this.f8976a.size() > 0) {
            this.f8977b--;
        }
        return strRemove;
    }

    private void d(String str) throws DatabaseException {
        if (this.f8976a.size() > 0) {
            this.f8977b++;
        }
        this.f8976a.add(str);
        this.f8977b += f(str);
        a();
    }

    private String e() {
        if (this.f8976a.size() == 0) {
            return BuildConfig.FLAVOR;
        }
        return "in path '" + b("/", this.f8976a) + "'";
    }

    private static int f(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt <= 127) {
                i2++;
            } else if (cCharAt <= 2047) {
                i2 += 2;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i2 += 4;
                i++;
            } else {
                i2 += 3;
            }
            i++;
        }
        return i2;
    }

    public static void g(l lVar, Object obj) throws DatabaseException {
        new z(lVar).h(obj);
    }

    private void h(Object obj) throws DatabaseException {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            for (String str : map.keySet()) {
                if (!str.startsWith(".")) {
                    d(str);
                    h(map.get(str));
                    c();
                }
            }
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                d(Integer.toString(i));
                h(list.get(i));
                c();
            }
        }
    }
}
