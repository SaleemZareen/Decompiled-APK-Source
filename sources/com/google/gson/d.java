package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldNamingPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements com.google.gson.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f9605f;
    public static final d g;
    public static final d h;
    public static final d i;
    public static final d j;
    public static final d k;
    private static final /* synthetic */ d[] l;

    /* JADX INFO: compiled from: FieldNamingPolicy.java */
    static enum a extends d {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.e
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f9605f = aVar;
        d dVar = new d("UPPER_CAMEL_CASE", 1) { // from class: com.google.gson.d.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.e
            public String a(Field field) {
                return d.i(field.getName());
            }
        };
        g = dVar;
        d dVar2 = new d("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: com.google.gson.d.c
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.e
            public String a(Field field) {
                return d.i(d.h(field.getName(), " "));
            }
        };
        h = dVar2;
        d dVar3 = new d("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: com.google.gson.d.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.e
            public String a(Field field) {
                return d.h(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        i = dVar3;
        d dVar4 = new d("LOWER_CASE_WITH_DASHES", 4) { // from class: com.google.gson.d.e
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.e
            public String a(Field field) {
                return d.h(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        j = dVar4;
        d dVar5 = new d("LOWER_CASE_WITH_DOTS", 5) { // from class: com.google.gson.d.f
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.e
            public String a(Field field) {
                return d.h(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        k = dVar5;
        l = new d[]{aVar, dVar, dVar2, dVar3, dVar4, dVar5};
    }

    private d(String str, int i2) {
        super(str, i2);
    }

    private static String g(char c2, String str, int i2) {
        if (i2 >= str.length()) {
            return String.valueOf(c2);
        }
        return c2 + str.substring(i2);
    }

    static String h(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    static String i(String str) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        char cCharAt = str.charAt(0);
        int length = str.length();
        while (i2 < length - 1 && !Character.isLetter(cCharAt)) {
            sb.append(cCharAt);
            i2++;
            cCharAt = str.charAt(i2);
        }
        if (Character.isUpperCase(cCharAt)) {
            return str;
        }
        sb.append(g(Character.toUpperCase(cCharAt), str, i2 + 1));
        return sb.toString();
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) l.clone();
    }

    /* synthetic */ d(String str, int i2, a aVar) {
        this(str, i2);
    }
}
