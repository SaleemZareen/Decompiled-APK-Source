package com.bumptech.glide.load.l.o;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: ThumbnailStreamOpener.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f3369f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f3371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.z.b f3372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentResolver f3373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<ImageHeaderParser> f3374e;

    e(List<ImageHeaderParser> list, d dVar, com.bumptech.glide.load.engine.z.b bVar, ContentResolver contentResolver) {
        this(list, f3369f, dVar, bVar, contentResolver);
    }

    private String b(Uri uri) {
        Cursor cursorA = this.f3371b.a(uri);
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    return cursorA.getString(0);
                }
            } finally {
                if (cursorA != null) {
                    cursorA.close();
                }
            }
        }
        return null;
    }

    private boolean c(File file) {
        return this.f3370a.a(file) && 0 < this.f3370a.c(file);
    }

    int a(Uri uri) {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f3373d.openInputStream(uri);
                return com.bumptech.glide.load.e.a(this.f3374e, inputStreamOpenInputStream, this.f3372c);
            } finally {
                if (0 != 0) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
            }
        } catch (IOException | NullPointerException e2) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e2);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused2) {
                return -1;
            }
        }
    }

    public InputStream d(Uri uri) throws FileNotFoundException {
        String strB = b(uri);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        File fileB = this.f3370a.b(strB);
        if (!c(fileB)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileB);
        try {
            return this.f3373d.openInputStream(uriFromFile);
        } catch (NullPointerException e2) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e2));
        }
    }

    e(List<ImageHeaderParser> list, a aVar, d dVar, com.bumptech.glide.load.engine.z.b bVar, ContentResolver contentResolver) {
        this.f3370a = aVar;
        this.f3371b = dVar;
        this.f3372c = bVar;
        this.f3373d = contentResolver;
        this.f3374e = list;
    }
}
