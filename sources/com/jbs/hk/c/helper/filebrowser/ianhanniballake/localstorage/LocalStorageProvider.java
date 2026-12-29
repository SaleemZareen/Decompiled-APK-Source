package com.jbs.hk.c.helper.filebrowser.ianhanniballake.localstorage;

import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.os.CancellationSignal;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsProvider;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: loaded from: classes2.dex */
public class LocalStorageProvider extends DocumentsProvider {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f11036f = {"root_id", "flags", "title", "document_id", "icon", "available_bytes"};
    private static final String[] g = {"document_id", "_display_name", "flags", "mime_type", "_size", "last_modified"};

    private void a(MatrixCursor matrixCursor, File file) throws FileNotFoundException {
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add("document_id", file.getAbsolutePath());
        rowBuilderNewRow.add("_display_name", file.getName());
        String documentType = getDocumentType(file.getAbsolutePath());
        rowBuilderNewRow.add("mime_type", documentType);
        int i = file.canWrite() ? 6 : 0;
        if (documentType.startsWith("image/")) {
            i |= 1;
        }
        rowBuilderNewRow.add("flags", Integer.valueOf(i));
        rowBuilderNewRow.add("_size", Long.valueOf(file.length()));
        rowBuilderNewRow.add("last_modified", Long.valueOf(file.lastModified()));
    }

    @Override // android.provider.DocumentsProvider
    public String createDocument(String str, String str2, String str3) throws FileNotFoundException {
        File file = new File(str, str3);
        try {
            file.createNewFile();
            return file.getAbsolutePath();
        } catch (IOException unused) {
            Log.e(LocalStorageProvider.class.getSimpleName(), "Error creating new file " + file);
            return null;
        }
    }

    @Override // android.provider.DocumentsProvider
    public void deleteDocument(String str) throws FileNotFoundException {
        new File(str).delete();
    }

    @Override // android.provider.DocumentsProvider
    public String getDocumentType(String str) throws FileNotFoundException {
        File file = new File(str);
        if (file.isDirectory()) {
            return "vnd.android.document/directory";
        }
        int iLastIndexOf = file.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(file.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.provider.DocumentsProvider
    public ParcelFileDescriptor openDocument(String str, String str2, CancellationSignal cancellationSignal) throws FileNotFoundException {
        File file = new File(str);
        return str2.indexOf(R.styleable.AppCompatTheme_windowFixedHeightMinor) != -1 ? ParcelFileDescriptor.open(file, 805306368) : ParcelFileDescriptor.open(file, 268435456);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v7 */
    @Override // android.provider.DocumentsProvider
    public AssetFileDescriptor openDocumentThumbnail(String str, Point point, CancellationSignal cancellationSignal) throws Throwable {
        FileOutputStream fileOutputStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        ?? r1 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i = point.y * 2;
        int i2 = point.x * 2;
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        options.inSampleSize = 1;
        if (i3 > i || i4 > i2) {
            int i5 = i3 / 2;
            int i6 = i4 / 2;
            while (true) {
                r1 = options.inSampleSize;
                if (i5 / r1 <= i && i6 / r1 <= i2) {
                    break;
                }
                options.inSampleSize = r1 * 2;
            }
        }
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        ?? r9 = 0;
        try {
            try {
                File fileCreateTempFile = File.createTempFile("thumbnail", null, getContext().getCacheDir());
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        Log.e(LocalStorageProvider.class.getSimpleName(), "Error closing thumbnail", e2);
                    }
                    return new AssetFileDescriptor(ParcelFileDescriptor.open(fileCreateTempFile, 268435456), 0L, -1L);
                } catch (IOException e3) {
                    e = e3;
                    Log.e(LocalStorageProvider.class.getSimpleName(), "Error writing thumbnail", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            Log.e(LocalStorageProvider.class.getSimpleName(), "Error closing thumbnail", e4);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r9 = r1;
                if (r9 != 0) {
                    try {
                        r9.close();
                    } catch (IOException e5) {
                        Log.e(LocalStorageProvider.class.getSimpleName(), "Error closing thumbnail", e5);
                    }
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (r9 != 0) {
                r9.close();
            }
            throw th;
        }
    }

    @Override // android.provider.DocumentsProvider
    public Cursor queryChildDocuments(String str, String[] strArr, String str2) throws FileNotFoundException {
        if (strArr == null) {
            strArr = g;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        for (File file : new File(str).listFiles()) {
            if (!file.getName().startsWith(".")) {
                a(matrixCursor, file);
            }
        }
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public Cursor queryDocument(String str, String[] strArr) throws FileNotFoundException {
        if (strArr == null) {
            strArr = g;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        a(matrixCursor, new File(str));
        return matrixCursor;
    }

    @Override // android.provider.DocumentsProvider
    public Cursor queryRoots(String[] strArr) throws FileNotFoundException {
        if (strArr == null) {
            strArr = f11036f;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
        rowBuilderNewRow.add("root_id", externalStorageDirectory.getAbsolutePath());
        rowBuilderNewRow.add("document_id", externalStorageDirectory.getAbsolutePath());
        rowBuilderNewRow.add("title", getContext().getString(com.jbs.hk.c.R.string.internal_storage));
        rowBuilderNewRow.add("flags", 3);
        rowBuilderNewRow.add("icon", Integer.valueOf(com.jbs.hk.c.R.drawable.ic_sd_card_black_24dp));
        rowBuilderNewRow.add("available_bytes", Long.valueOf(externalStorageDirectory.getFreeSpace()));
        return matrixCursor;
    }
}
