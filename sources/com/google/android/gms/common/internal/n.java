package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f5057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f5058b;

        /* synthetic */ a(Object obj, a1 a1Var) {
            p.k(obj);
            this.f5058b = obj;
            this.f5057a = new ArrayList();
        }

        @CanIgnoreReturnValue
        public a a(String str, Object obj) {
            List list = this.f5057a;
            p.k(str);
            list.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f5058b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f5057a.size();
            for (int i = 0; i < size; i++) {
                sb.append((String) this.f5057a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == bundle2;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        if (!setKeySet.containsAll(bundle2.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!b(bundle.get(str), bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int c(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a d(Object obj) {
        return new a(obj, null);
    }
}
