package com.google.firebase.components;

import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: AbstractComponentContainer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements e {
    a() {
    }

    @Override // com.google.firebase.components.e
    public <T> T a(Class<T> cls) {
        com.google.firebase.o.b<T> bVarC = c(cls);
        if (bVarC == null) {
            return null;
        }
        return bVarC.get();
    }

    @Override // com.google.firebase.components.e
    public <T> Set<T> b(Class<T> cls) {
        return d(cls).get();
    }
}
