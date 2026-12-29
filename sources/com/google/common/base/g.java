package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: MoreObjects.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: compiled from: MoreObjects.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f7828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f7829c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7830d;

        /* JADX INFO: compiled from: MoreObjects.java */
        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f7831a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f7832b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f7833c;

            private a() {
            }
        }

        private a c() {
            a aVar = new a();
            this.f7829c.f7833c = aVar;
            this.f7829c = aVar;
            return aVar;
        }

        private b d(Object obj) {
            c().f7832b = obj;
            return this;
        }

        private b e(String str, Object obj) {
            a aVarC = c();
            aVarC.f7832b = obj;
            k.i(str);
            aVarC.f7831a = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b a(String str, int i) {
            e(str, String.valueOf(i));
            return this;
        }

        @CanIgnoreReturnValue
        public b b(String str, Object obj) {
            e(str, obj);
            return this;
        }

        @CanIgnoreReturnValue
        public b f(Object obj) {
            d(obj);
            return this;
        }

        public String toString() {
            boolean z = this.f7830d;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f7827a);
            sb.append('{');
            String str = BuildConfig.FLAVOR;
            for (a aVar = this.f7828b.f7833c; aVar != null; aVar = aVar.f7833c) {
                Object obj = aVar.f7832b;
                if (!z || obj != null) {
                    sb.append(str);
                    String str2 = aVar.f7831a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String str) {
            a aVar = new a();
            this.f7828b = aVar;
            this.f7829c = aVar;
            this.f7830d = false;
            k.i(str);
            this.f7827a = str;
        }
    }

    public static <T> T a(T t, T t2) {
        if (t != null) {
            return t;
        }
        k.i(t2);
        return t2;
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
