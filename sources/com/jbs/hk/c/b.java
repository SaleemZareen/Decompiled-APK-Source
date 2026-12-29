package com.jbs.hk.c;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: FileUtilNew.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    public static File b(Context context, Uri uri) throws IOException {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        String strC = c(context, uri);
        String[] strArrE = e(strC);
        File fileD = d(File.createTempFile(strArrE[0], strArrE[1]), strC);
        fileD.deleteOnExit();
        try {
            fileOutputStream = new FileOutputStream(fileD);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            fileOutputStream = null;
        }
        if (inputStreamOpenInputStream != null) {
            a(inputStreamOpenInputStream, fileOutputStream);
            inputStreamOpenInputStream.close();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        return fileD;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f A[PHI: r1
      0x003f: PHI (r1v6 java.lang.String) = (r1v1 java.lang.String), (r1v7 java.lang.String) binds: [B:14:0x0034, B:19:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    private static String c(Context context, Uri uri) {
        String path;
        int iLastIndexOf;
        String string = null;
        if (uri.getScheme().equals("content")) {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        if (string == null) {
                            return string;
                        }
                        path = uri.getPath();
                        iLastIndexOf = path.lastIndexOf(File.separator);
                        if (iLastIndexOf != -1) {
                            return path.substring(iLastIndexOf + 1);
                        }
                        return path;
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } else if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        if (string == null) {
            return string;
        }
        path = uri.getPath();
        iLastIndexOf = path.lastIndexOf(File.separator);
        if (iLastIndexOf != -1) {
            return path.substring(iLastIndexOf + 1);
        }
        return path;
    }

    private static File d(File file, String str) {
        File file2 = new File(file.getParent(), str);
        if (!file2.equals(file)) {
            if (file2.exists() && file2.delete()) {
                Log.d("FileUtil", "Delete old " + str + " file");
            }
            if (file.renameTo(file2)) {
                Log.d("FileUtil", "Rename file to " + str);
            }
        }
        return file2;
    }

    private static String[] e(String str) {
        String strSubstring;
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf != -1) {
            String strSubstring2 = str.substring(0, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf);
            str = strSubstring2;
        } else {
            strSubstring = BuildConfig.FLAVOR;
        }
        return new String[]{str, strSubstring};
    }
}
