package com.google.api.client.http;

import b.d.b.a.d.e0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: UriTemplate.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Map<Character, a> f7735a = new HashMap();

    /* JADX INFO: compiled from: UriTemplate.java */
    private enum a {
        PLUS('+', BuildConfig.FLAVOR, ",", false, true),
        HASH('#', "#", ",", false, true),
        DOT('.', ".", ".", false, false),
        FORWARD_SLASH('/', "/", "/", false, false),
        SEMI_COLON(';', ";", ";", true, false),
        QUERY('?', "?", "&", true, false),
        AMP('&', "&", "&", true, false),
        SIMPLE(null, BuildConfig.FLAVOR, ",", false, false);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Character f7736f;
        private final String g;
        private final String h;
        private final boolean i;
        private final boolean j;

        a(Character ch, String str, String str2, boolean z, boolean z2) {
            this.f7736f = ch;
            b.d.b.a.d.x.d(str);
            this.g = str;
            b.d.b.a.d.x.d(str2);
            this.h = str2;
            this.i = z;
            this.j = z2;
            if (ch != null) {
                b0.f7735a.put(ch, this);
            }
        }

        String a(String str) {
            return this.j ? b.d.b.a.d.g0.a.c(str) : b.d.b.a.d.g0.a.b(str);
        }

        String g() {
            return this.h;
        }

        String h() {
            return this.g;
        }

        boolean i() {
            return this.j;
        }

        int k() {
            return this.f7736f == null ? 0 : 1;
        }

        boolean m() {
            return this.i;
        }
    }

    static {
        a.values();
    }

    public static String a(String str, Object obj, boolean z) {
        Object objD;
        Map<String, Object> mapE = e(obj);
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        while (i < length) {
            int iIndexOf = str.indexOf(R.styleable.AppCompatTheme_windowMinWidthMinor, i);
            if (iIndexOf == -1) {
                if (i == 0 && !z) {
                    return str;
                }
                sb.append(str.substring(i));
                break;
            }
            sb.append(str.substring(i, iIndexOf));
            int iIndexOf2 = str.indexOf(125, iIndexOf + 2);
            int i2 = iIndexOf2 + 1;
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            a aVarC = c(strSubstring);
            ListIterator<String> listIterator = com.google.common.base.l.d(',').f(strSubstring).listIterator();
            boolean z2 = true;
            while (listIterator.hasNext()) {
                String next = listIterator.next();
                boolean zEndsWith = next.endsWith("*");
                int iK = listIterator.nextIndex() == 1 ? aVarC.k() : 0;
                int length2 = next.length();
                if (zEndsWith) {
                    length2--;
                }
                String strSubstring2 = next.substring(iK, length2);
                Object objRemove = mapE.remove(strSubstring2);
                if (objRemove != null) {
                    if (z2) {
                        sb.append(aVarC.h());
                        z2 = false;
                    } else {
                        sb.append(aVarC.g());
                    }
                    if (objRemove instanceof Iterator) {
                        objD = d(strSubstring2, (Iterator) objRemove, zEndsWith, aVarC);
                    } else if ((objRemove instanceof Iterable) || objRemove.getClass().isArray()) {
                        objD = d(strSubstring2, e0.l(objRemove).iterator(), zEndsWith, aVarC);
                    } else if (objRemove.getClass().isEnum()) {
                        if (b.d.b.a.d.l.j((Enum) objRemove).e() != null) {
                            if (aVarC.m()) {
                                objRemove = String.format("%s=%s", strSubstring2, objRemove);
                            }
                            objRemove = b.d.b.a.d.g0.a.c(objRemove.toString());
                        }
                        objD = objRemove;
                    } else if (b.d.b.a.d.i.e(objRemove)) {
                        if (aVarC.m()) {
                            objRemove = String.format("%s=%s", strSubstring2, objRemove);
                        }
                        objD = aVarC.i() ? b.d.b.a.d.g0.a.d(objRemove.toString()) : b.d.b.a.d.g0.a.c(objRemove.toString());
                    } else {
                        objD = f(strSubstring2, e(objRemove), zEndsWith, aVarC);
                    }
                    sb.append(objD);
                }
            }
            i = i2;
        }
        if (z) {
            h.g(mapE.entrySet(), sb);
        }
        return sb.toString();
    }

    public static String b(String str, String str2, Object obj, boolean z) {
        if (str2.startsWith("/")) {
            h hVar = new h(str);
            hVar.s(null);
            str2 = hVar.k() + str2;
        } else if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
            str2 = str + str2;
        }
        return a(str2, obj, z);
    }

    static a c(String str) {
        a aVar = f7735a.get(Character.valueOf(str.charAt(0)));
        return aVar == null ? a.SIMPLE : aVar;
    }

    private static String d(String str, Iterator<?> it, boolean z, a aVar) {
        String strG;
        if (!it.hasNext()) {
            return BuildConfig.FLAVOR;
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            strG = aVar.g();
        } else {
            if (aVar.m()) {
                sb.append(b.d.b.a.d.g0.a.c(str));
                sb.append("=");
            }
            strG = ",";
        }
        while (it.hasNext()) {
            if (z && aVar.m()) {
                sb.append(b.d.b.a.d.g0.a.c(str));
                sb.append("=");
            }
            sb.append(aVar.a(it.next().toString()));
            if (it.hasNext()) {
                sb.append(strG);
            }
        }
        return sb.toString();
    }

    private static Map<String, Object> e(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : b.d.b.a.d.i.f(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null && !b.d.b.a.d.i.c(value)) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        return linkedHashMap;
    }

    private static String f(String str, Map<String, Object> map, boolean z, a aVar) {
        if (map.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        StringBuilder sb = new StringBuilder();
        String str2 = "=";
        String strG = ",";
        if (z) {
            strG = aVar.g();
        } else {
            if (aVar.m()) {
                sb.append(b.d.b.a.d.g0.a.c(str));
                sb.append("=");
            }
            str2 = ",";
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> next = it.next();
            String strA = aVar.a(next.getKey());
            String strA2 = aVar.a(next.getValue().toString());
            sb.append(strA);
            sb.append(str2);
            sb.append(strA2);
            if (it.hasNext()) {
                sb.append(strG);
            }
        }
        return sb.toString();
    }
}
