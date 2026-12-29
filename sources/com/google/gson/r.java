package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LongSerializationPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f9626f;
    public static final r g;
    private static final /* synthetic */ r[] h;

    /* JADX INFO: compiled from: LongSerializationPolicy.java */
    static enum a extends r {
        a(String str, int i) {
            super(str, i, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f9626f = aVar;
        r rVar = new r("STRING", 1) { // from class: com.google.gson.r.b
            {
                a aVar2 = null;
            }
        };
        g = rVar;
        h = new r[]{aVar, rVar};
    }

    private r(String str, int i) {
        super(str, i);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) h.clone();
    }

    /* synthetic */ r(String str, int i, a aVar) {
        this(str, i);
    }
}
