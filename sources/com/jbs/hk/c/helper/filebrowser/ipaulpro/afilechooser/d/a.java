package com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.d;

import java.io.File;
import java.io.FileFilter;
import java.util.Comparator;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Comparator<File> f11041a = new C0342a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static FileFilter f11042b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static FileFilter f11043c = new c();

    /* JADX INFO: renamed from: com.jbs.hk.c.helper.filebrowser.ipaulpro.afilechooser.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileUtils.java */
    class C0342a implements Comparator<File> {
        C0342a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(File file, File file2) {
            return file.getName().toLowerCase().compareTo(file2.getName().toLowerCase());
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    class b implements FileFilter {
        b() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isFile() && !file.getName().startsWith(".");
        }
    }

    /* JADX INFO: compiled from: FileUtils.java */
    class c implements FileFilter {
        c() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.isDirectory() && !file.getName().startsWith(".");
        }
    }
}
