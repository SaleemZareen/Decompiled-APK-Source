package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DependencyCycleException extends DependencyException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<d<?>> f8044f;

    public DependencyCycleException(List<d<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f8044f = list;
    }
}
