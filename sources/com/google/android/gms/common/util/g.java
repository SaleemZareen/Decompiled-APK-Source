package com.google.android.gms.common.util;

import com.google.errorprone.annotations.InlineMe;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    @InlineMe(imports = {"java.util.Collections"}, replacement = "Collections.singletonList(item)")
    @Deprecated
    public static <T> List<T> a(T t) {
        return Collections.singletonList(t);
    }

    @Deprecated
    public static <T> List<T> b(T... tArr) {
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? Collections.unmodifiableList(Arrays.asList(tArr)) : Collections.singletonList(tArr[0]);
        }
        return Collections.emptyList();
    }

    @Deprecated
    public static <T> Set<T> c(T t, T t2, T t3) {
        Set setD = d(3, false);
        setD.add(t);
        setD.add(t2);
        setD.add(t3);
        return Collections.unmodifiableSet(setD);
    }

    private static Set d(int i, boolean z) {
        if (i <= (true != z ? 256 : 128)) {
            return new a.e.b(i);
        }
        return new HashSet(i, true != z ? 1.0f : 0.75f);
    }
}
