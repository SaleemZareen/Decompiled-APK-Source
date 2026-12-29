package b.d.a.a.i.z;

import android.util.SparseArray;
import b.d.a.a.d;
import java.util.HashMap;

/* JADX INFO: compiled from: PriorityMapping.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<d> f2419a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<d, Integer> f2420b;

    static {
        HashMap<d, Integer> map = new HashMap<>();
        f2420b = map;
        map.put(d.DEFAULT, 0);
        f2420b.put(d.VERY_LOW, 1);
        f2420b.put(d.HIGHEST, 2);
        for (d dVar : f2420b.keySet()) {
            f2419a.append(f2420b.get(dVar).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = f2420b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i) {
        d dVar = f2419a.get(i);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }
}
