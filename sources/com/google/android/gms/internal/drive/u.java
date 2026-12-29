package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveContents;
import com.google.android.gms.drive.DriveId;
import java.io.InputStream;
import java.io.OutputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final class u implements DriveContents {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.h f5670e = new com.google.android.gms.common.internal.h("DriveContentsImpl", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Contents f5671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5672b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5673c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5674d = false;

    public u(Contents contents) {
        com.google.android.gms.common.internal.p.k(contents);
        this.f5671a = contents;
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final Contents a() {
        return this.f5671a;
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final void b() {
        com.google.android.gms.common.util.l.a(this.f5671a.Z1());
        this.f5672b = true;
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final boolean c() {
        return this.f5672b;
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final DriveId d() {
        return this.f5671a.d();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final OutputStream e() {
        if (this.f5672b) {
            throw new IllegalStateException("Contents have been closed, cannot access the output stream.");
        }
        if (this.f5671a.X1() != 536870912) {
            throw new IllegalStateException("getOutputStream() can only be used with contents opened with MODE_WRITE_ONLY.");
        }
        if (this.f5674d) {
            throw new IllegalStateException("getOutputStream() can only be called once per Contents instance.");
        }
        this.f5674d = true;
        return this.f5671a.Y1();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final InputStream f() {
        if (this.f5672b) {
            throw new IllegalStateException("Contents have been closed, cannot access the input stream.");
        }
        if (this.f5671a.X1() != 268435456) {
            throw new IllegalStateException("getInputStream() can only be used with contents opened with MODE_READ_ONLY.");
        }
        if (this.f5673c) {
            throw new IllegalStateException("getInputStream() can only be called once per Contents instance.");
        }
        this.f5673c = true;
        return this.f5671a.W1();
    }

    @Override // com.google.android.gms.drive.DriveContents
    public final void g(com.google.android.gms.common.api.d dVar) {
        if (this.f5672b) {
            throw new IllegalStateException("DriveContents already closed.");
        }
        b();
        ((w) dVar.h(new w(this, dVar))).d(new v(this));
    }
}
