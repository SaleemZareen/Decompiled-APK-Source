package com.google.android.gms.dynamic;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FrameLayout f5208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ LayoutInflater f5209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ViewGroup f5210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f5211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ a f5212e;

    i(a aVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f5212e = aVar;
        this.f5208a = frameLayout;
        this.f5209b = layoutInflater;
        this.f5210c = viewGroup;
        this.f5211d = bundle;
    }

    @Override // com.google.android.gms.dynamic.m
    public final int b() {
        return 2;
    }

    @Override // com.google.android.gms.dynamic.m
    public final void c(c cVar) {
        this.f5208a.removeAllViews();
        this.f5208a.addView(this.f5212e.f5196a.y(this.f5209b, this.f5210c, this.f5211d));
    }
}
