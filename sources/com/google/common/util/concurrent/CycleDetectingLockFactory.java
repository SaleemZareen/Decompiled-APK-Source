package com.google.common.util.concurrent;

import com.google.common.collect.k;
import com.google.common.collect.m;
import com.google.common.collect.n;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
@CanIgnoreReturnValue
public class CycleDetectingLockFactory {

    public static final class PotentialDeadlockException extends b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f7882f;

        @Override // java.lang.Throwable
        public String getMessage() {
            StringBuilder sb = new StringBuilder(super.getMessage());
            for (Throwable cause = this.f7882f; cause != null; cause = cause.getCause()) {
                sb.append(", ");
                sb.append(cause.getMessage());
            }
            return sb.toString();
        }
    }

    static class a extends ThreadLocal<ArrayList<c>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ArrayList<c> initialValue() {
            return m.f(3);
        }
    }

    private static class b extends IllegalStateException {
        static {
            k.r(CycleDetectingLockFactory.class.getName(), b.class.getName(), c.class.getName());
        }
    }

    private static class c {
    }

    static {
        n nVar = new n();
        nVar.l();
        nVar.i();
        Logger.getLogger(CycleDetectingLockFactory.class.getName());
        new a();
    }
}
