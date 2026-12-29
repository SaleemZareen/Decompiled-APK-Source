package com.google.firebase.perf.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: StorageUnit.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final f g;
    public static final f h;
    public static final f i;
    public static final f j;
    public static final f k;
    private static final /* synthetic */ f[] l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f9495f;

    /* JADX INFO: compiled from: StorageUnit.java */
    final enum a extends f {
        a(String str, int i, long j) {
            super(str, i, j, null);
        }
    }

    static {
        a aVar = new a("TERABYTES", 0, 1099511627776L);
        g = aVar;
        f fVar = new f("GIGABYTES", 1, 1073741824L) { // from class: com.google.firebase.perf.util.f.b
            {
                a aVar2 = null;
            }
        };
        h = fVar;
        f fVar2 = new f("MEGABYTES", 2, 1048576L) { // from class: com.google.firebase.perf.util.f.c
            {
                a aVar2 = null;
            }
        };
        i = fVar2;
        f fVar3 = new f("KILOBYTES", 3, 1024L) { // from class: com.google.firebase.perf.util.f.d
            {
                a aVar2 = null;
            }
        };
        j = fVar3;
        f fVar4 = new f("BYTES", 4, 1L) { // from class: com.google.firebase.perf.util.f.e
            {
                a aVar2 = null;
            }
        };
        k = fVar4;
        l = new f[]{aVar, fVar, fVar2, fVar3, fVar4};
    }

    /* synthetic */ f(String str, int i2, long j2, a aVar) {
        this(str, i2, j2);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) l.clone();
    }

    public long a(long j2) {
        return (j2 * this.f9495f) / j.f9495f;
    }

    private f(String str, int i2, long j2) {
        super(str, i2);
        this.f9495f = j2;
    }
}
