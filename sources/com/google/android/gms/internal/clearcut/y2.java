package com.google.android.gms.internal.clearcut;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class y2 {
    private int A;
    private int B;
    private Field C;
    private Object D;
    private Object E;
    private Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z2 f5532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f5533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<?> f5534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5537f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private final int[] n;
    private int o;
    private int p;
    private int q = Integer.MAX_VALUE;
    private int r = Integer.MIN_VALUE;
    private int s = 0;
    private int t = 0;
    private int u = 0;
    private int v = 0;
    private int w = 0;
    private int x;
    private int y;
    private int z;

    y2(Class<?> cls, String str, Object[] objArr) {
        this.f5534c = cls;
        z2 z2Var = new z2(str);
        this.f5532a = z2Var;
        this.f5533b = objArr;
        this.f5535d = z2Var.b();
        int iB = z2Var.b();
        this.f5536e = iB;
        if (iB == 0) {
            this.f5537f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.l = 0;
            this.k = 0;
            this.m = 0;
            this.n = null;
            return;
        }
        int iB2 = z2Var.b();
        this.f5537f = iB2;
        int iB3 = z2Var.b();
        this.g = iB3;
        this.h = z2Var.b();
        this.i = z2Var.b();
        this.l = z2Var.b();
        this.k = z2Var.b();
        this.j = z2Var.b();
        this.m = z2Var.b();
        int iB4 = z2Var.b();
        this.n = iB4 != 0 ? new int[iB4] : null;
        this.o = (iB2 << 1) + iB3;
    }

    private static Field c(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    private final Object f() {
        Object[] objArr = this.f5533b;
        int i = this.o;
        this.o = i + 1;
        return objArr[i];
    }

    private final boolean i() {
        return (this.f5535d & 1) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    final boolean a() {
        int i;
        Object type;
        if (!this.f5532a.a()) {
            return false;
        }
        this.x = this.f5532a.b();
        int iB = this.f5532a.b();
        this.y = iB;
        int i2 = iB & 255;
        this.z = i2;
        int i3 = this.x;
        if (i3 < this.q) {
            this.q = i3;
        }
        if (i3 > this.r) {
            this.r = i3;
        }
        z0 z0Var = z0.e0;
        if (i2 == z0Var.a()) {
            this.s++;
        } else if (this.z >= z0.y.a() && this.z <= z0.d0.a()) {
            this.t++;
        }
        int i4 = this.w + 1;
        this.w = i4;
        if (c3.s(this.q, this.x, i4)) {
            int i5 = this.x + 1;
            this.v = i5;
            i = i5 - this.q;
        } else {
            i = this.u + 1;
        }
        this.u = i;
        if ((this.y & 1024) != 0) {
            int[] iArr = this.n;
            int i6 = this.p;
            this.p = i6 + 1;
            iArr[i6] = this.x;
        }
        this.D = null;
        this.E = null;
        this.F = null;
        if (k()) {
            this.A = this.f5532a.b();
            if (this.z == z0.p.a() + 51 || this.z == z0.x.a() + 51) {
                type = f();
                this.D = type;
            } else if (this.z == z0.s.a() + 51 && i()) {
                this.E = f();
            }
        } else {
            this.C = c(this.f5534c, (String) f());
            if (o()) {
                this.B = this.f5532a.b();
            }
            if (this.z == z0.p.a() || this.z == z0.x.a()) {
                type = this.C.getType();
                this.D = type;
            } else if (this.z == z0.H.a() || this.z == z0.d0.a()) {
                type = f();
                this.D = type;
            } else if (this.z == z0.s.a() || this.z == z0.K.a() || this.z == z0.Y.a()) {
                if (i()) {
                    this.E = f();
                }
            } else if (this.z == z0Var.a()) {
                this.F = f();
                if ((this.y & RecyclerView.l.FLAG_MOVED) != 0) {
                    this.E = f();
                }
            }
        }
        return true;
    }

    final int g() {
        return this.x;
    }

    final int h() {
        return this.z;
    }

    final boolean k() {
        return this.z > z0.e0.a();
    }

    final Field l() {
        int i = this.A << 1;
        Object obj = this.f5533b[i];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldC = c(this.f5534c, (String) obj);
        this.f5533b[i] = fieldC;
        return fieldC;
    }

    final Field m() {
        int i = (this.A << 1) + 1;
        Object obj = this.f5533b[i];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldC = c(this.f5534c, (String) obj);
        this.f5533b[i] = fieldC;
        return fieldC;
    }

    final Field n() {
        return this.C;
    }

    final boolean o() {
        return i() && this.z <= z0.x.a();
    }

    final Field p() {
        int i = (this.f5537f << 1) + (this.B / 32);
        Object obj = this.f5533b[i];
        if (obj instanceof Field) {
            return (Field) obj;
        }
        Field fieldC = c(this.f5534c, (String) obj);
        this.f5533b[i] = fieldC;
        return fieldC;
    }

    final int q() {
        return this.B % 32;
    }

    final boolean r() {
        return (this.y & 256) != 0;
    }

    final boolean s() {
        return (this.y & 512) != 0;
    }

    final Object t() {
        return this.D;
    }

    final Object u() {
        return this.E;
    }

    final Object v() {
        return this.F;
    }
}
