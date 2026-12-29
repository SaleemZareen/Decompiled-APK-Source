package com.skydoves.balloon;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.PopupWindow;
import androidx.lifecycle.j;
import androidx.lifecycle.r;
import kotlin.l;
import kotlin.n.c.f;
import kotlin.n.c.g;

/* JADX INFO: compiled from: Balloon.kt */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InflateParams"})
public final class Balloon implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PopupWindow f11341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f11343c;

    /* JADX INFO: compiled from: Balloon.kt */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.skydoves.balloon.a f11344a;
    }

    /* JADX INFO: compiled from: Balloon.kt */
    /* JADX INFO: loaded from: classes2.dex */
    static final class b extends g implements kotlin.n.b.a<l> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlin.n.b.a f11345f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.n.b.a aVar) {
            super(0);
            this.f11345f = aVar;
        }

        @Override // kotlin.n.b.a
        public /* bridge */ /* synthetic */ l a() {
            b();
            return l.f12215a;
        }

        public final void b() {
            this.f11345f.a();
        }
    }

    /* JADX INFO: compiled from: Balloon.kt */
    /* JADX INFO: loaded from: classes2.dex */
    static final class c extends g implements kotlin.n.b.a<l> {
        c() {
            super(0);
        }

        @Override // kotlin.n.b.a
        public /* bridge */ /* synthetic */ l a() {
            b();
            return l.f12215a;
        }

        public final void b() {
            Balloon.this.f11341a.dismiss();
        }
    }

    public final void i() {
        if (this.f11342b) {
            this.f11342b = false;
            c cVar = new c();
            if (this.f11343c.f11344a != com.skydoves.balloon.a.CIRCULAR) {
                cVar.a();
                return;
            }
            View contentView = this.f11341a.getContentView();
            f.b(contentView, "this.bodyWindow.contentView");
            com.skydoves.balloon.b.a(contentView, new b(cVar));
        }
    }

    @r(androidx.lifecycle.g.a.ON_DESTROY)
    public final void onDestroy() {
        i();
    }
}
