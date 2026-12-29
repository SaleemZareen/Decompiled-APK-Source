package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: PickerFragment.java */
/* JADX INFO: loaded from: classes.dex */
abstract class l<S> extends Fragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final LinkedHashSet<k<S>> f7415f = new LinkedHashSet<>();

    l() {
    }

    boolean A(k<S> kVar) {
        return this.f7415f.add(kVar);
    }

    void B() {
        this.f7415f.clear();
    }
}
