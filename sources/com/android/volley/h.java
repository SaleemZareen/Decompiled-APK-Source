package com.android.volley;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: NetworkResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f3045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<e> f3046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3047e;

    @Deprecated
    public h(int i, byte[] bArr, Map<String, String> map, boolean z, long j) {
        this(i, bArr, map, a(map), z, j);
    }

    private static List<e> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new e(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private static Map<String, String> b(List<e> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (e eVar : list) {
            treeMap.put(eVar.a(), eVar.b());
        }
        return treeMap;
    }

    public h(int i, byte[] bArr, boolean z, long j, List<e> list) {
        this(i, bArr, b(list), list, z, j);
    }

    @Deprecated
    public h(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    private h(int i, byte[] bArr, Map<String, String> map, List<e> list, boolean z, long j) {
        this.f3043a = i;
        this.f3044b = bArr;
        this.f3045c = map;
        if (list == null) {
            this.f3046d = null;
        } else {
            this.f3046d = Collections.unmodifiableList(list);
        }
        this.f3047e = z;
    }
}
