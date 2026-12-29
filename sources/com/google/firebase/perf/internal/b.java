package com.google.firebase.perf.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: AppStateUpdateHandler.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements a.InterfaceC0284a {
    private a mAppStateMonitor;
    private boolean mIsRegisteredForAppState;
    private com.google.firebase.perf.i.d mState;
    private WeakReference<a.InterfaceC0284a> mWeakRef;

    protected b() {
        this(a.b());
    }

    public com.google.firebase.perf.i.d getAppState() {
        return this.mState;
    }

    protected void incrementTsnsCount(int i) {
        this.mAppStateMonitor.f(i);
    }

    @Override // com.google.firebase.perf.internal.a.InterfaceC0284a
    public void onUpdateAppState(com.google.firebase.perf.i.d dVar) {
        com.google.firebase.perf.i.d dVar2 = this.mState;
        com.google.firebase.perf.i.d dVar3 = com.google.firebase.perf.i.d.APPLICATION_PROCESS_STATE_UNKNOWN;
        if (dVar2 == dVar3) {
            this.mState = dVar;
        } else {
            if (dVar2 == dVar || dVar == dVar3) {
                return;
            }
            this.mState = com.google.firebase.perf.i.d.FOREGROUND_BACKGROUND;
        }
    }

    protected void registerForAppState() {
        if (this.mIsRegisteredForAppState) {
            return;
        }
        this.mState = this.mAppStateMonitor.a();
        this.mAppStateMonitor.j(this.mWeakRef);
        this.mIsRegisteredForAppState = true;
    }

    protected void unregisterForAppState() {
        if (this.mIsRegisteredForAppState) {
            this.mAppStateMonitor.m(this.mWeakRef);
            this.mIsRegisteredForAppState = false;
        }
    }

    protected b(a aVar) {
        this.mState = com.google.firebase.perf.i.d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.mIsRegisteredForAppState = false;
        this.mAppStateMonitor = aVar;
        this.mWeakRef = new WeakReference<>(this);
    }
}
