package com.google.android.gms.drive;

import com.google.android.gms.common.internal.n;
import com.google.android.gms.internal.drive.s;

/* JADX INFO: loaded from: classes.dex */
public class ExecutionOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5141c;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected String f5142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f5143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f5144c = 0;

        public ExecutionOptions a() {
            b();
            return new ExecutionOptions(this.f5142a, this.f5143b, this.f5144c);
        }

        protected final void b() {
            if (this.f5144c == 1 && !this.f5143b) {
                throw new IllegalStateException("Cannot use CONFLICT_STRATEGY_KEEP_REMOTE without requesting completion notifications");
            }
        }
    }

    public ExecutionOptions(String str, boolean z, int i) {
        this.f5139a = str;
        this.f5140b = z;
        this.f5141c = i;
    }

    @Deprecated
    public final void a(com.google.android.gms.common.api.d dVar) {
        b((s) dVar.j(Drive.f5130a));
    }

    public final void b(s sVar) {
        if (this.f5140b && !sVar.u0()) {
            throw new IllegalStateException("Application must define an exported DriveEventService subclass in AndroidManifest.xml to be notified on completion");
        }
    }

    public final String c() {
        return this.f5139a;
    }

    public final boolean d() {
        return this.f5140b;
    }

    public final int e() {
        return this.f5141c;
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == getClass()) {
            if (obj == this) {
                return true;
            }
            ExecutionOptions executionOptions = (ExecutionOptions) obj;
            if (n.b(this.f5139a, executionOptions.f5139a) && this.f5141c == executionOptions.f5141c && this.f5140b == executionOptions.f5140b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return n.c(this.f5139a, Integer.valueOf(this.f5141c), Boolean.valueOf(this.f5140b));
    }
}
